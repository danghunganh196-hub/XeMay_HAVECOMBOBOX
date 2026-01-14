package com.example.XeMay_TL00002.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class XeMay {
    private int id;
    private String bienso;
    private String hangxe;
    private BigDecimal giatien;
    private boolean tinhtrang;
    private LocalDate ngaynhap;


    public XeMay() {
    }

    public XeMay(String bienso, String hangxe, BigDecimal giatien, boolean tinhtrang, LocalDate ngaynhap) {
        this.bienso = bienso;
        this.hangxe = hangxe;
        this.giatien = giatien;
        this.tinhtrang = tinhtrang;
        this.ngaynhap = ngaynhap;
    }

    public XeMay(int id, String bienso, String hangxe, BigDecimal giatien, boolean tinhtrang, LocalDate ngaynhap) {
        this.id = id;
        this.bienso = bienso;
        this.hangxe = hangxe;
        this.giatien = giatien;
        this.tinhtrang = tinhtrang;
        this.ngaynhap = ngaynhap;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBienso() {
        return bienso;
    }

    public void setBienso(String bienso) {
        this.bienso = bienso;
    }

    public String getHangxe() {
        return hangxe;
    }

    public void setHangxe(String hangxe) {
        this.hangxe = hangxe;
    }

    public BigDecimal getGiatien() {
        return giatien;
    }

    public void setGiatien(BigDecimal giatien) {
        this.giatien = giatien;
    }

    public boolean isTinhtrang() {
        return tinhtrang;
    }

    public void setTinhtrang(boolean tinhtrang) {
        this.tinhtrang = tinhtrang;
    }

    public LocalDate getNgaynhap() {
        return ngaynhap;
    }

    public void setNgaynhap(LocalDate ngaynhap) {
        this.ngaynhap = ngaynhap;
    }
}
