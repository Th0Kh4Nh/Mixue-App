package com.example.tieuluanmixue;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class GioHangActivity extends AppCompatActivity {

    ListView lvCart;
    TextView txtTotal;
    Button btnClear, btnCheckout;

    DatabaseHelper db;
    ArrayList<CartItem> list;
    CartAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gio_hang);

        lvCart = findViewById(R.id.lvCart);
        txtTotal = findViewById(R.id.txtTotal);
        btnClear = findViewById(R.id.btnClear);
        btnCheckout = findViewById(R.id.btnCheckout);

        db = new DatabaseHelper(this);

        loadCart();

        btnClear.setOnClickListener(v -> {
            db.clearCart();
            loadCart();
            Toast.makeText(this, "Đã xóa toàn bộ giỏ", Toast.LENGTH_SHORT).show();
        });
        Button btnQuay = (Button) findViewById(R.id.btnQuay);
        btnQuay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        btnCheckout.setOnClickListener(v -> {
            // Ở đây bạn có thể thêm logic thanh toán; đơn giản: xóa giỏ và báo thành công
            db.clearCart();
            loadCart();
            Toast.makeText(this, "Thanh toán thành công!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
    private void updateTotal() {
        int tong = 0;
        for (CartItem it : list) {
            tong += it.getTongTien();
        }
        txtTotal.setText("Tổng: " + DinhDang.formatMoney(tong));
    }
    private void loadCart() {
        list = db.getAllCartItems();
        adapter = new CartAdapter(this, list, db);
        adapter.setOnCartChangeListener(() -> updateTotal());

        lvCart.setAdapter(adapter);
        updateTotal();
        int tong = 0;
        for (CartItem it : list) tong += it.getTongTien();
        txtTotal.setText("Tổng: " + DinhDang.formatMoney(tong));
    }

}
