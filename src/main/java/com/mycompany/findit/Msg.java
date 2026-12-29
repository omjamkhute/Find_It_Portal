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
public class Msg implements Serializable{
    public int id;
    public int item_id;
    public int msg_id;
    
    public String itemname;
    public String mobile;
    public String msg;
    public String username;
    
   public Msg(){
        
    }
   
   
   
  public void setid(int id) {
        this.id = id;
    }

    public int getid() {
        return id;
    }
  
    public void setitem_id(int item_id) {
        this.item_id = item_id;
    }

    public int getitem_id() {
        return item_id;
    }
  
    public void setmsg_id(int msg_id) {
        this.msg_id = msg_id;
    }

    public int getmsg_id() {
        return msg_id;
    }
    public void setitemname(String itemname) {
        this.itemname = itemname;
    }

    public String getitemname() {
        return itemname;
    }
     public void setmobile(String mobile) {
        this.mobile = mobile;
    }

    public String getmobile() {
        return mobile;
    }
    
    public void setmsg(String msg) {
        this.msg = msg;
    }

    public String getmsg() {
        return msg;
    }
    
    public void setusername(String username) {
        this.username = username;
    }

    public String getusername() {
        return username;
    }
}
