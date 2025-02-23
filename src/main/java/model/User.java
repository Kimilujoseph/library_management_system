/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author timothy
 */
import java.sql.Date;


public class User {
    private int idusers;
    private String username;
    private String email;
    private String password;
    private Date createdAt;
    private String role;
    public User(){};
    
    public User(int idusers,String username,String email,String password,Date createdAt,String role){
        this.idusers = idusers;
        this.email=email;
        this.password=password;
        this.createdAt= createdAt;
        this.role=role;
    }
    //apply getter and setter to access the variables
    
    public int getidusers(){return idusers;};
    public void setidusers(int idusers){this.idusers = idusers;};
    
    public String getusername(){return username;};
    public void  setusername(String username){this.username =username;};
    
    
    public String getpassword(){return password;};
    public void setpassword(String password){this.password = password;};
    
    public Date getcreatedAt(){return createdAt;};
    public void setcreatedAt(Date createdAt){this.createdAt = createdAt;};
    
    public String getrole(){return role;};
    public void setrole(String role){this.role = role;};
    
    
    public String getemail(){return email;};
    public void setemail(String email){this.email = email;};
    
    @Override
    public String toString() {
        return "User{" + "userID=" + idusers + ", username='" + username + '\'' + ", email='" + email + '\'' + ", role='" + role + '\'' + '}';
    }
    
}
