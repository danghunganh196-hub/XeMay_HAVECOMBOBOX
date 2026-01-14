package com.example.XeMay_TL00002.Repository;

import com.example.XeMay_TL00002.Entity.XeMay;
import com.example.XeMay_TL00002.Utility.DBConnect;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;

public class repoXemay {
    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    private String sql = null;

    public repoXemay() {
        con = DBConnect.getConnection();
    }

    public ArrayList<XeMay> getAll(){
        sql = "select id,bienso,hangxe,giatien,tinhtrang,ngaynhap from xemay";
        ArrayList<XeMay> listXe = new ArrayList<>();
        try{
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while(rs.next()){
                int id;
                String bienso, hangxe;
                BigDecimal giatien;
                boolean tinhtrang;
                LocalDate ngaynhap;

                id = rs.getInt(1);
                bienso = rs.getString(2);
                hangxe = rs.getString(3);
                giatien = rs.getBigDecimal(4);
                tinhtrang = rs.getBoolean(5);
                ngaynhap = LocalDate.parse(rs.getString(6));
                listXe.add(new XeMay(id,bienso,hangxe,giatien,tinhtrang,ngaynhap));

            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return listXe;
    }

    public XeMay findByID(int id){
        sql = "select id,bienso,hangxe,giatien,tinhtrang,ngaynhap from xemay where id = ?";
        XeMay xm;
        try{
            ps = con.prepareStatement(sql);
            ps.setObject(1, id);
            rs = ps.executeQuery();
            if(rs.next()){
                int idd;
                String bienso, hangxe;
                BigDecimal giatien;
                boolean tinhtrang;
                LocalDate ngaynhap;

                idd = rs.getInt(1);
                bienso = rs.getString(2);
                hangxe = rs.getString(3);
                giatien = rs.getBigDecimal(4);
                tinhtrang = rs.getBoolean(5);
                ngaynhap = LocalDate.parse(rs.getString(6));
                xm = new XeMay(idd,bienso,hangxe,giatien,tinhtrang,ngaynhap);
                return xm;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
    public int delet(int id){
        sql = "delete from xemay where id = ?";
        try{
            ps = con.prepareStatement(sql);
            ps.setObject(1, id);
            return ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
            return 0;
        }
    }
    public int upd(String bienso, String hangxe, BigDecimal giatien, boolean tinhtrang, LocalDate ngaynhap){
        sql = "update xemay set bienso=?,hangxe=?,giatien=?,tinhtrang=?,ngaynhap=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setObject(1, bienso);
            ps.setObject(2, hangxe);
            ps.setObject(3, giatien);
            ps.setObject(4, tinhtrang);
            ps.setObject(5, ngaynhap);
            return ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
            return 0;
        }
    }
}
