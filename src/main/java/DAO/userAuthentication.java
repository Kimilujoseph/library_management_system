
package DAO;

import utils.database;
import model.User;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;
public class userAuthentication {
    
    public Boolean registerUser(User user){
        try(Connection conn = database.getConnection()){
            String hashedPassword = BCrypt.hashpw(user.getpassword(),BCrypt.gensalt());
            String sql = "INSERT INTO users (username,email,password,role) VALUES (?,?,?,?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,user.getusername());
            stmt.setString(2,user.getemail());
            stmt.setString(3,hashedPassword);
            stmt.setString(4,user.getrole());
            
           return stmt.executeUpdate() > 0;
            
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return false;
    }
    
    public User Authentication(String name,String password){
       User user = null;
       try(Connection conn = database.getConnection()){
           String sql = "SELECT * FROM users WHERE username=? AND password = ?";
           PreparedStatement stmt = conn.prepareStatement(sql);
           stmt.setString(1,name);
           stmt.setString(2,password);
           ResultSet rs = stmt.executeQuery();
           if(rs.next()){
               String hashedPassword = rs.getString("password");
               if(BCrypt.checkpw(password, hashedPassword)){
                   user = new User(rs.getInt("idUsers"),rs.getString("password"),rs.getString("username"),rs.getString("email"),rs.getDate("createdAt"),rs.getString("role"));
               }
               
           }
           
       }
       catch(Exception e){
           e.printStackTrace();
       }
       return user;
    }
  }
