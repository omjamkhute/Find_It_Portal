/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.findit;

import java.io.Serializable;

/**
 *
 * @author Asus
 */
public class User implements Serializable {

    private String username;
    private String email;
    private String password;
    private String confirmpassword;
    private String mobileno;
    private String address;
    private int id;

    public User() {

    }
    // name

    public void setusername(String username) {
        this.username = username;
    }

    public String getusername() {
        return username;
    }
    //email

    public void setemail(String email) {
        this.email = email;
    }

    public String getemail() {
        return email;
    }

    //    password
    public void setpassword(String password) {
        this.password = password;
    }

    public String getpassword() {
        return password;
    }
//
//    // confim pass
    public void setconfirmpassword(String confirmpassword) {
        this.confirmpassword = confirmpassword;
    }

    public String getconfirmpassword() {
        return confirmpassword;
    }
//    // mob
//
    public void setmobileno(String mobileno) {
        this.mobileno = mobileno;
    }

    public String getmobileno() {
        return mobileno;
    }
//
//    // address
    public void setaddress(String address) {
        this.address = address;
    }

    public String getaddress() {
        return address;
    }
//
//    // id

    //}
    
    
    public void setid(int id) {
        this.id = id;
    }

    public int getid() {
        return id;

    }
}
