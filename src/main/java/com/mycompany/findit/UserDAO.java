/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.findit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Asus
 */
public class UserDAO {

    public boolean saveUser(User r) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "insert into users(username,email,password,confirmpassword,mobileno,address)values(?,?,?,?,?,?)");
//                    "insert into product(pname,ptype,pprice,pqty,pexp,file)values(?,?,?,?,?,?)");  
            ps.setString(1, r.getusername());
            ps.setString(2, r.getemail());
            ps.setString(3, r.getpassword());
            ps.setString(4, r.getconfirmpassword());
            ps.setString(5, r.getmobileno());
            ps.setString(6, r.getaddress());

            int i = ps.executeUpdate();
            if (i > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;

    }
// save user query / contact us page

    public boolean saveContact(Contact c) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "insert into contact(username,email,mobileno,query)values(?,?,?,?)");
//                    "insert into product(pname,ptype,pprice,pqty,pexp,file)values(?,?,?,?,?,?)");  
            ps.setString(1, c.getusername());
            ps.setString(2, c.getemail());
            ps.setString(3, c.getmobileno());
            ps.setString(4, c.getquery());

            int i = ps.executeUpdate();
            if (i > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;

    }
// send msg save in db
    
// user login
    public User Login(String email, String password) {
        User user = null;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from users where email=? and password=?");
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setid(rs.getInt("id"));
                user.setusername(rs.getString("username"));
                user.setemail(rs.getString("email"));
                user.setpassword(rs.getString("password"));
                user.setconfirmpassword(rs.getString("password"));
                user.setmobileno(rs.getString("mobileno"));
                user.setaddress(rs.getString("address"));

            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
     // gert by id
    public User getUserById(int id) {
        User user = null;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from users where id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User();

                user.setid(rs.getInt("id"));
                user.setusername(rs.getString("username"));
                user.setemail(rs.getString("email"));
                user.setpassword(rs.getString("password"));
                user.setconfirmpassword(rs.getString("confirmpassword"));
                user.setmobileno(rs.getString("mobileno"));
                user.setaddress(rs.getString("address"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
 // update profile user
    
     public boolean updateUser(User u) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("update users set username=?, email=?, password=?, confirmpassword=?, mobileno=?, address=?  where id=?");

            ps.setString(1, u.getusername());
            ps.setString(2, u.getemail());
            ps.setString(3, u.getpassword());
            ps.setString(4, u.getconfirmpassword());
            ps.setString(5, u.getmobileno());
            ps.setString(6, u.getaddress());
// 
            ps.setInt(7, u.getid());
            int i = ps.executeUpdate();
            if (i > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
