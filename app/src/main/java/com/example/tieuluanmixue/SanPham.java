package com.example.tieuluanmixue;

public class SanPham {
    private int id;
    private String name;
    private int price;
    private int image;
    private String loai;

    public SanPham(int id, String name, int price, int image, String loai) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.image = image;
        this.loai = loai;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getImage() { return image; }
    public String getLoai() { return loai; }

    // nếu cần setters thì thêm sau
}
