package com.eventmanager.dao;

import com.eventmanager.config.Database;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;

public class AdminDao {
    public boolean authenticate(String email,String password)throws SQLException {
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("SELECT password_hash FROM admins WHERE email=?")){p.setString(1,email);try(ResultSet r=p.executeQuery()){return r.next() && BCrypt.checkpw(password,r.getString(1));}}
    }
    public void ensureDefaultAdmin(String email,String password)throws SQLException {
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("INSERT IGNORE INTO admins(email,password_hash) VALUES(?,?)")){p.setString(1,email);p.setString(2,BCrypt.hashpw(password,BCrypt.gensalt(12)));p.executeUpdate();}
    }
}
