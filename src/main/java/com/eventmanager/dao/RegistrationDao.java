package com.eventmanager.dao;

import com.eventmanager.config.Database;
import java.sql.*;
import java.util.*;

public class RegistrationDao {
    public String register(long attendeeId,long eventId)throws SQLException {
        try(Connection c=Database.getConnection()) {
            c.setAutoCommit(false);
            try {
                int capacity; String eventStatus;
                try(PreparedStatement p=c.prepareStatement("SELECT capacity,status FROM events WHERE id=? FOR UPDATE")) {
                    p.setLong(1,eventId);
                    try(ResultSet r=p.executeQuery()) {
                        if(!r.next()){c.rollback();return "missing";}
                        capacity=r.getInt("capacity"); eventStatus=r.getString("status");
                    }
                }
                if(!"Upcoming".equals(eventStatus)){c.rollback();return "unavailable";}
                long existingId=0; String existingStatus=null;
                try(PreparedStatement p=c.prepareStatement("SELECT id,status FROM registrations WHERE attendee_id=? AND event_id=?")) {
                    p.setLong(1,attendeeId);p.setLong(2,eventId);
                    try(ResultSet r=p.executeQuery()){if(r.next()){existingId=r.getLong("id");existingStatus=r.getString("status");}}
                }
                if("Registered".equals(existingStatus)){c.rollback();return "duplicate";}
                if(capacity>0) {
                    try(PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM registrations WHERE event_id=? AND status='Registered'")) {
                        p.setLong(1,eventId);
                        try(ResultSet r=p.executeQuery()){r.next();if(r.getInt(1)>=capacity){c.rollback();return "full";}}
                    }
                }
                if(existingId>0) {
                    try(PreparedStatement p=c.prepareStatement("UPDATE registrations SET status='Registered',registered_at=CURRENT_TIMESTAMP WHERE id=?")){p.setLong(1,existingId);p.executeUpdate();}
                } else {
                    try(PreparedStatement p=c.prepareStatement("INSERT INTO registrations(attendee_id,event_id) VALUES(?,?)")){p.setLong(1,attendeeId);p.setLong(2,eventId);p.executeUpdate();}
                }
                c.commit();return "success";
            } catch(SQLException ex) {c.rollback();throw ex;}
        }
    }

    public void cancel(long attendeeId,long registrationId)throws SQLException {
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("UPDATE registrations SET status='Cancelled' WHERE id=? AND attendee_id=? AND status='Registered'")) {
            p.setLong(1,registrationId);p.setLong(2,attendeeId);p.executeUpdate();
        }
    }

    public List<Map<String,Object>> forAdmin()throws SQLException {
        String sql="SELECT r.id,r.status,r.registered_at,a.full_name,a.email,e.title,e.start_at,e.venue FROM registrations r JOIN attendees a ON a.id=r.attendee_id JOIN events e ON e.id=r.event_id ORDER BY r.registered_at DESC";
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()) {
            List<Map<String,Object>> rows=new ArrayList<>();
            while(r.next()){Map<String,Object> m=new HashMap<>();m.put("id",r.getLong("id"));m.put("status",r.getString("status"));m.put("registeredAt",r.getTimestamp("registered_at"));m.put("name",r.getString("full_name"));m.put("email",r.getString("email"));m.put("event",r.getString("title"));m.put("startAt",r.getTimestamp("start_at"));m.put("venue",r.getString("venue"));rows.add(m);}
            return rows;
        }
    }

    public List<Map<String,Object>> forAttendee(long attendeeId)throws SQLException {
        String sql="SELECT r.id,r.status,r.registered_at,e.title,e.start_at,e.end_at,e.venue,e.category FROM registrations r JOIN events e ON e.id=r.event_id WHERE r.attendee_id=? ORDER BY e.start_at DESC";
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setLong(1,attendeeId);try(ResultSet r=p.executeQuery()){List<Map<String,Object>> rows=new ArrayList<>();while(r.next()){Map<String,Object> m=new HashMap<>();m.put("id",r.getLong("id"));m.put("status",r.getString("status"));m.put("registeredAt",r.getTimestamp("registered_at"));m.put("event",r.getString("title"));m.put("startAt",r.getTimestamp("start_at"));m.put("venue",r.getString("venue"));m.put("category",r.getString("category"));rows.add(m);}return rows;}}
    }
}
