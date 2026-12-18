package com.eventmanager.dao;

import com.eventmanager.config.Database;
import com.eventmanager.model.Event;
import java.sql.*;
import java.util.*;

public class EventDao {
    private static final String FIELDS = "title,category,description,venue,start_at,end_at,capacity,status";
    private Event map(ResultSet r) throws SQLException {
        Event e=new Event(); e.setId(r.getLong("id")); e.setTitle(r.getString("title")); e.setCategory(r.getString("category")); e.setDescription(r.getString("description")); e.setVenue(r.getString("venue")); e.setStartAt(r.getTimestamp("start_at").toLocalDateTime()); e.setEndAt(r.getTimestamp("end_at").toLocalDateTime()); e.setCapacity(r.getInt("capacity")); e.setStatus(r.getString("status")); return e;
    }
    public List<Event> findAll(String q, String status) throws SQLException {
        String sql="SELECT * FROM events WHERE (?='' OR title LIKE ? OR venue LIKE ? OR category LIKE ?) AND (?='All' OR status=?) ORDER BY start_at DESC";
        try(Connection c=Database.getConnection(); PreparedStatement p=c.prepareStatement(sql)){String term=q==null?"":q.trim(); p.setString(1,term); p.setString(2,"%"+term+"%"); p.setString(3,"%"+term+"%"); p.setString(4,"%"+term+"%"); String s=status==null?"All":status; p.setString(5,s); p.setString(6,s); try(ResultSet r=p.executeQuery()){List<Event> out=new ArrayList<>();while(r.next())out.add(map(r));return out;}}
    }
    public Event findById(long id) throws SQLException {try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM events WHERE id=?")){p.setLong(1,id);try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}}}
    public void save(Event e) throws SQLException {
        String sql="INSERT INTO events ("+FIELDS+") VALUES (?,?,?,?,?,?,?,?)";
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(sql)){bind(p,e);p.executeUpdate();}
    }
    public void update(Event e) throws SQLException {
        String sql="UPDATE events SET title=?,category=?,description=?,venue=?,start_at=?,end_at=?,capacity=?,status=? WHERE id=?";
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(sql)){bind(p,e);p.setLong(9,e.getId());p.executeUpdate();}
    }
    public void delete(long id) throws SQLException {try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM events WHERE id=?")){p.setLong(1,id);p.executeUpdate();}}
    public Map<String,Integer> counts() throws SQLException {Map<String,Integer> m=new LinkedHashMap<>(); int total=0; try(Connection c=Database.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT status,COUNT(*) total FROM events GROUP BY status")){while(r.next()){int n=r.getInt("total");m.put(r.getString("status"),n);total+=n;}}m.put("Total",total);return m;}
    private void bind(PreparedStatement p,Event e)throws SQLException{p.setString(1,e.getTitle());p.setString(2,e.getCategory());p.setString(3,e.getDescription());p.setString(4,e.getVenue());p.setTimestamp(5,Timestamp.valueOf(e.getStartAt()));p.setTimestamp(6,Timestamp.valueOf(e.getEndAt()));p.setInt(7,e.getCapacity());p.setString(8,e.getStatus());}
}

