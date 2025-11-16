package com.example.tieuluanmixue;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;

public class DetailActivity extends AppCompatActivity {

    ImageView imgDetail;
    TextView txtName, txtPrice;
    RadioGroup rgDuong, rgDa;
    View layoutDuongDa;
    CheckBox cbTranChau, cbThach, cbKemThem;
    EditText edtSoLuong;
    Button btnPlus, btnMinus, btnAdd;

    int id, price, image;
    String name, loai;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        imgDetail = findViewById(R.id.imgDetail);
        txtName = findViewById(R.id.txtDetailName);
        txtPrice = findViewById(R.id.txtDetailPrice);
        rgDuong = findViewById(R.id.rgDuong);
        rgDa = findViewById(R.id.rgDa);
        layoutDuongDa = findViewById(R.id.layoutDuongDa);
        cbTranChau = findViewById(R.id.cbTranChau);
        cbThach = findViewById(R.id.cbThach);
        cbKemThem = findViewById(R.id.cbKemThem);
        edtSoLuong = findViewById(R.id.edtSoLuong);
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnAdd = findViewById(R.id.btnAddToCart);

        db = new DatabaseHelper(this);

        // Nhận intent (bạn đã gửi id,name,price,image, loai từ fragment)
        Intent it = getIntent();
        id = it.getIntExtra("id", 0);
        name = it.getStringExtra("name");
        price = it.getIntExtra("price", 0);
        image = it.getIntExtra("image", 0);
        loai = it.getStringExtra("loai"); // "KEM", "TRAHOAQUA", "TRASUA"

        txtName.setText(name);
        txtPrice.setText(DinhDang.formatMoney(price));
        imgDetail.setImageResource(image);

        // Quy tắc: nếu là KEM thì ẩn phần Duong/Da; nếu kem ốc quế (ví dụ tên) thì ẩn cả topping (chỉ số lượng)
        if ("KEM".equalsIgnoreCase(loai)) {
            layoutDuongDa.setVisibility(View.GONE);
            // Nếu muốn một số loại kem KHÔNG cho topping (ví dụ Kem Ốc Quế)
            if ("Kem Ốc Quế".equalsIgnoreCase(name) || name.toLowerCase().contains("ốc quế")) {
                cbTranChau.setVisibility(View.GONE);
                cbThach.setVisibility(View.GONE);
                cbKemThem.setVisibility(View.GONE);
            }
        } else {
            layoutDuongDa.setVisibility(View.VISIBLE);
            cbTranChau.setVisibility(View.VISIBLE);
            cbThach.setVisibility(View.VISIBLE);
            cbKemThem.setVisibility(View.VISIBLE);
        }

        // Buttons +/- cho số lượng
        btnPlus.setOnClickListener(v -> {
            int so = Integer.parseInt(edtSoLuong.getText().toString());
            edtSoLuong.setText(String.valueOf(so + 1));
        });
        btnMinus.setOnClickListener(v -> {
            int so = Integer.parseInt(edtSoLuong.getText().toString());
            if (so > 1) edtSoLuong.setText(String.valueOf(so - 1));
        });
        // Nút Thêm vào giỏ
        btnAdd.setOnClickListener(v -> {
            int soLuong = 1;
            try {
                soLuong = Integer.parseInt(edtSoLuong.getText().toString());
                if (soLuong < 1) soLuong = 1;
            } catch (NumberFormatException e) {
                soLuong = 1;
            }

            // lấy thông tin đường/đá
            String duong = "";
            String da = "";
            if (layoutDuongDa.getVisibility() == View.VISIBLE) {
                int duongId = rgDuong.getCheckedRadioButtonId();
                if (duongId == -1) duong = "100%";
                else duong = ((RadioButton)findViewById(duongId)).getText().toString();

                int daId = rgDa.getCheckedRadioButtonId();
                if (daId == -1) da = "Đá";
                else da = ((RadioButton)findViewById(daId)).getText().toString();
            } else {
                duong = "";
                da = "";
            }

            // topping
            String topping = "";
            int toppingExtra = 0;
            if (cbTranChau.getVisibility() == View.VISIBLE && cbTranChau.isChecked()) {
                topping += "Trân châu, ";
                toppingExtra += 3000;
            }
            if (cbThach.getVisibility() == View.VISIBLE && cbThach.isChecked()) {
                topping += "Thạch đào, ";
                toppingExtra += 3000;
            }
            if (cbKemThem.getVisibility() == View.VISIBLE && cbKemThem.isChecked()) {
                topping += "Thạch dừa, ";
                toppingExtra += 3000;
            }
            if (topping.endsWith(", ")) topping = topping.substring(0, topping.length()-2);

            // Tính tiền: (gia + toppingExtra) * soLuong
            int tongTien = (price + toppingExtra) * soLuong;

            // Lưu vào SQLite
            long rowId = db.addToCart(name, price, duong, da, topping, soLuong, tongTien);
            if (rowId > 0) {
                Toast.makeText(DetailActivity.this, "Đã thêm vào giỏ hàng", Toast.LENGTH_SHORT).show();
                finish(); // quay lại menu
            } else {
                Toast.makeText(DetailActivity.this, "Lỗi khi thêm giỏ", Toast.LENGTH_SHORT).show();
            }
        });
        //Nút Xong
        Button btnXong = (Button) findViewById(R.id.btnXong);
        btnXong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
