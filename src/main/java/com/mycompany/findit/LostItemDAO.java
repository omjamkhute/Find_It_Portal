/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.findit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Asus
 */
public class LostItemDAO {

    public boolean saveLostItem(LostItem l) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO lostitem(id, itemname,itemtype, description, lostloc, lostdate, number, file, username ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

//            "INSERT INTO lostitem(id, itemname, itemtype, description, lostloc, lostdate, contactnumber, file) VALUES (?, ?, ?, ?, ?, ?, ?, ?)"
//            );
//            
            ps.setInt(1, l.getid());
            ps.setString(2, l.getitemname());
            ps.setString(3, l.getitemtype());
            ps.setString(4, l.getdescription());
            ps.setString(5, l.getlostloc());
            ps.setString(6, l.getlostdate());
            ps.setString(7, l.getnumber());
            ps.setString(8, l.getfile());
             ps.setString(9, l.getusername());
            int i = ps.executeUpdate();

            if (i > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // get by id
    public List<LostItem> getItemByUserId(int id) {
        List<LostItem> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from lostitem where id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                LostItem lostitem = new LostItem();

                lostitem.setitem_id(rs.getInt("item_id"));
                lostitem.setid(rs.getInt("id"));
                lostitem.setitemname(rs.getString("itemname"));
                lostitem.setitemtype(rs.getString("itemtype"));
                lostitem.setdescription(rs.getString("description"));
                lostitem.setlostloc(rs.getString("lostloc"));
                lostitem.setlostdate(rs.getString("lostdate"));
                lostitem.setnumber(rs.getString("number"));
                lostitem.setfile(rs.getString("file"));
                list.add(lostitem);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
// get all 

    public List<LostItem> getItemAll() {
        List<LostItem> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from lostitem");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                LostItem lostitem = new LostItem();

                lostitem.setitem_id(rs.getInt("item_id"));
                lostitem.setid(rs.getInt("id"));
                lostitem.setitemname(rs.getString("itemname"));
                lostitem.setitemtype(rs.getString("itemtype"));
                lostitem.setdescription(rs.getString("description"));
                lostitem.setlostloc(rs.getString("lostloc"));
                lostitem.setlostdate(rs.getString("lostdate"));
                lostitem.setnumber(rs.getString("number"));
                lostitem.setfile(rs.getString("file"));
                lostitem.setfile(rs.getString("username"));

                list.add(lostitem);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    // delete

    public boolean deleteOwnItem(int item_id, int id) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM lostitem WHERE item_id=? AND id=?"
            );

            ps.setInt(1, item_id);
            ps.setInt(2, id);

            int i = ps.executeUpdate();

            if (i > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;

    }

    // get lost item data from item id from lostitem table 
    // get item id first 
    public LostItem getLostItemId(int item_id) {
        LostItem lostitem = null;
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT * FROM lostitem WHERE item_id = ?")) {

            ps.setInt(1, item_id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                lostitem = new LostItem();
                lostitem.setitem_id(rs.getInt("item_id"));
                lostitem.setid(rs.getInt("id"));
                lostitem.setitemname(rs.getString("itemname"));
                lostitem.setitemtype(rs.getString("itemtype"));
                lostitem.setdescription(rs.getString("description"));
                lostitem.setlostloc(rs.getString("lostloc"));
                lostitem.setlostdate(rs.getString("lostdate"));
                lostitem.setnumber(rs.getString("number"));
                lostitem.setfile(rs.getString("file"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lostitem;
    }
// update
    // update profile user

    public boolean updateLostItem(LostItem lostitem) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("update lostitem set itemname=?, itemtype=?, description=?, lostloc=?, lostdate=?, number=?  where item_id=?");

            ps.setString(1, lostitem.getitemname());
            ps.setString(2, lostitem.getitemtype());
            ps.setString(3, lostitem.getdescription());
            ps.setString(4, lostitem.getlostloc());
            ps.setString(5, lostitem.getlostdate());
            ps.setString(6, lostitem.getnumber());
            //  ps.setString(7,lostitem.getfile());
// 
            ps.setInt(7, lostitem.getitem_id());

            int i = ps.executeUpdate();
            if (i > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

//    LostItem updateLostItem(int item_id) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }
}
