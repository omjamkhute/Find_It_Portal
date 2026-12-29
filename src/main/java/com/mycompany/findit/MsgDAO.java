/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.findit;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author Asus
 */
public class MsgDAO {

    public boolean saveMsg(Msg m) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO msg(item_id, id, itemname, mobile, msg, uername) VALUES (?, ?, ?, ?, ?, ?)"
            );

//            
            ps.setInt(1, m.getitem_id());
            ps.setInt(2, m.getid());
            ps.setString(3, m.getitemname());
            ps.setString(4, m.getmobile());
            ps.setString(5, m.getmsg());
            ps.setString(5, m.getusername());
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
}
