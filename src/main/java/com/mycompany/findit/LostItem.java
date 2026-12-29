package com.mycompany.findit;

import java.io.Serializable;

public class LostItem implements Serializable{

    private int id;
    private String itemname;
    private String username;
   private String itemtype;
   private String description;
   private String lostloc;
    private String lostdate;
    private String number;
    private String file;
    private int item_id;

    public LostItem() {
    }

    // User ID
    public void setid(int id) {
        this.id = id;
    }

    public int getid() {
        return id;
    }

// Item ID
    public void setitem_id(int item_id) {
        this.item_id = item_id;
    }

    public int getitem_id() {
        return item_id;
    }
    
    // username
    public void setusername(String username) {
        this.username = username;
    }

    public String getusername() {
        return username;
    }

    // Item name
    public void setitemname(String itemname) {
        this.itemname = itemname;
    }

    public String getitemname() {
        return itemname;
    }

    // Item type
    public void setitemtype(String itemtype) {
        this.itemtype = itemtype;
    }

    public String getitemtype() {
        return itemtype;
    }
//
//    // Description
    public void setdescription(String description) {
        this.description = description;
    }

    public String getdescription() {
        return description;
    }
//
//    // Lost location
    public void setlostloc(String lostloc) {
        this.lostloc = lostloc;
    }

    public String getlostloc() {
        return lostloc;
    }
//
//    // Lost date
    public void setlostdate(String lostdate) {
        this.lostdate = lostdate;
    }

    public String getlostdate() {
        return lostdate;
    }
//
//    // Contact number
    public void setnumber(String number) {
        this.number = number;
    }

    public String getnumber() {
        return number;
    }

//    // File
    public void setfile(String file) {
        this.file = file;
    }

    public String getfile() {
        return file;
    }
}
