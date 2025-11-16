package com.example.tieuluanmixue;

public class CartItem {
    private int id;
    private String ten;
    private int gia;
    private String duong;
    private String da;
    private String topping;
    private int soLuong;
    private int tongTien;

    public CartItem(int id, String ten, int gia, String duong, String da, String topping, int soLuong, int tongTien) {
        this.id = id;
        this.ten = ten;
        this.gia = gia;
        this.duong = duong;
        this.da = da;
        this.topping = topping;
        this.soLuong = soLuong;
        this.tongTien = tongTien;
    }

    public int getId() { return id; }
    public String getTen() { return ten; }
    public int getGia() { return gia; }
    public String getDuong() { return duong; }
    public String getDa() { return da; }
    public String getTopping() { return topping; }
    public int getSoLuong() { return soLuong; }
    public int getTongTien() { return tongTien; }
}
