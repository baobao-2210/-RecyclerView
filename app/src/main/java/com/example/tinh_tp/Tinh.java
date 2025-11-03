package com.example.tinh_tp;

public class Tinh {
    private String ten;
    private String danSo;
    private String dienTich;
    private int icon;

    public Tinh(String ten, String danSo, String dienTich, int icon) {
        this.ten = ten;
        this.danSo = danSo;
        this.dienTich = dienTich;
        this.icon = icon;
    }

    public String getTen() { return ten; }
    public String getDanSo() { return danSo; }
    public String getDienTich() { return dienTich; }
    public int getIcon() { return icon; }
}
