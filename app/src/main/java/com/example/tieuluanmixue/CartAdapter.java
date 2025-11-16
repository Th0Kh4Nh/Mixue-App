package com.example.tieuluanmixue;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class CartAdapter extends BaseAdapter {

    Activity activity;
    ArrayList<CartItem> list;
    DatabaseHelper db;

    public CartAdapter(Activity activity, ArrayList<CartItem> list, DatabaseHelper db) {
        this.activity = activity;
        this.list = list;
        this.db = db;
    }
    public interface OnCartChangeListener {
        void onCartUpdated();
    }

    private OnCartChangeListener listener;

    public void setOnCartChangeListener(OnCartChangeListener listener) {
        this.listener = listener;
    }

    @Override
    public int getCount() { return list.size(); }

    @Override
    public Object getItem(int i) { return list.get(i); }

    @Override
    public long getItemId(int i) { return list.get(i).getId(); }

    @Override
    public View getView(int i, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(activity).inflate(R.layout.item_cart, parent, false);
        }

        CartItem item = list.get(i);

        TextView name = convertView.findViewById(R.id.txtCartName);
        TextView price = convertView.findViewById(R.id.txtCartPrice);
        TextView detail = convertView.findViewById(R.id.txtCartDetail);
        TextView qty = convertView.findViewById(R.id.txtCartQty);
        TextView btnDelete = convertView.findViewById(R.id.btnDeleteItem);

        name.setText(item.getTen());
        price.setText(DinhDang.formatMoney(item.getTongTien()));
        detail.setText("Topping: " + (item.getTopping()==null || item.getTopping().isEmpty() ? "-" : item.getTopping())
                + " | Đường: " + item.getDuong() + " | Đá: " + item.getDa());
        qty.setText("Số lượng: " + item.getSoLuong());

        btnDelete.setOnClickListener(v -> {
            db.deleteCartItem(item.getId());  // Xoá trong DB

            list.remove(i);            // Xoá trong danh sách
            notifyDataSetChanged();           // Cập nhật ListView

            if (listener != null) listener.onCartUpdated(); //Gọi ngược lên Activity
        });

        return convertView;
    }
}
