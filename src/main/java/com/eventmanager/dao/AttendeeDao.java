package com.eventmanager.dao;
import com.eventmanager.config.Database;import org.mindrot.jbcrypt.BCrypt;import java.sql.*;
public class AttendeeDao {
 public long register(String name,String email,String password)throws SQLException{try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO attendees(full_name,email,password_hash) VALUES(?,?,?)",Statement.RETURN_GENERATED_KEYS)){p.setString(1,name);p.setString(2,email);p.setString(3,BCrypt.hashpw(password,BCrypt.gensalt(12)));p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){if(!r.next())throw new SQLException("Account could not be created");return r.getLong(1);}}}
 public Attendee authenticate(String email,String password)throws SQLException{try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("SELECT id,full_name,email,password_hash FROM attendees WHERE email=?")){p.setString(1,email);try(ResultSet r=p.executeQuery()){if(!r.next()||!BCrypt.checkpw(password,r.getString("password_hash")))return null;return new Attendee(r.getLong("id"),r.getString("full_name"),r.getString("email"));}}}
 public record Attendee(long id,String name,String email){}
}
