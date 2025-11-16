package com.example.tieuluanmixue;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "mixue_db";
    private static final int DB_VERSION = 1;

    public static final String TABLE_CART = "cart";
    // cột
    public static final String COL_ID = "id";
    public static final String COL_TEN = "ten";
    public static final String COL_GIA = "gia";
    public static final String COL_DUONG = "duong";
    public static final String COL_DA = "da";
    public static final String COL_TOPPING = "topping";
    public static final String COL_SOLUONG = "soLuong";
    public static final String COL_TONGTIEN = "tongTien";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_CART + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TEN + " TEXT, " +
                COL_GIA + " INTEGER, " +
                COL_DUONG + " TEXT, " +
                COL_DA + " TEXT, " +
                COL_TOPPING + " TEXT, " +
                COL_SOLUONG + " INTEGER, " +
                COL_TONGTIEN + " INTEGER" +
                ")";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CART);
        onCreate(db);
    }

    // Thêm vào giỏ
    public long addToCart(String ten, int gia, String duong, String da, String topping, int soLuong, int tongTien) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TEN, ten);
        cv.put(COL_GIA, gia);
        cv.put(COL_DUONG, duong);
        cv.put(COL_DA, da);
        cv.put(COL_TOPPING, topping);
        cv.put(COL_SOLUONG, soLuong);
        cv.put(COL_TONGTIEN, tongTien);
        long id = db.insert(TABLE_CART, null, cv);
        db.close();
        return id;
    }

    // Lấy toàn bộ giỏ
    public ArrayList<CartItem> getAllCartItems() {
        ArrayList<CartItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_CART + " ORDER BY " + COL_ID + " DESC", null);
        if (c.moveToFirst()) {
            do {
                int id = c.getInt(c.getColumnIndexOrThrow(COL_ID));
                String ten = c.getString(c.getColumnIndexOrThrow(COL_TEN));
                int gia = c.getInt(c.getColumnIndexOrThrow(COL_GIA));
                String duong = c.getString(c.getColumnIndexOrThrow(COL_DUONG));
                String da = c.getString(c.getColumnIndexOrThrow(COL_DA));
                String topping = c.getString(c.getColumnIndexOrThrow(COL_TOPPING));
                int soLuong = c.getInt(c.getColumnIndexOrThrow(COL_SOLUONG));
                int tongTien = c.getInt(c.getColumnIndexOrThrow(COL_TONGTIEN));

                list.add(new CartItem(id, ten, gia, duong, da, topping, soLuong, tongTien));
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }

    // Xóa item theo id
    public int deleteCartItem(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int r = db.delete(TABLE_CART, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return r;
    }

    // Xóa toàn bộ giỏ
    public void clearCart() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CART, null, null);
        db.close();
    }
}
