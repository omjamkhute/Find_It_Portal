/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.findit;

/**
 *
 * @author Asus
 */
public class Contact {
    private String username;
    private String email;
    private String mobileno;
    private String query;
    
    
    public Contact()
    {}
    
     public void setusername(String username){
        this.username = username;
    }
    public String getusername(){
        return username;
    }
    // email
     public void setemail(String email){
        this.email = email;
    }
    public String getemail(){
        return email;
    }
   // mob
    public void setmobileno(String mobileno){
        this.mobileno = mobileno;
    }
    public String getmobileno(){
        return mobileno;
    }
    // query
     public void setquery(String query){
        this.query = query;
    }
    public String getquery(){
        return query;
    }
}
