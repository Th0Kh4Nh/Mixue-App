package com.example.tieuluanmixue;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;


public class KemFragment extends Fragment {

    ListView listViewkem;
    ArrayList<SanPham> list;
    SanPhamAdapter adapter;

    public KemFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_kem, container, false);

        listViewkem = view.findViewById(R.id.listViewkem);

        //Tao danh sach mon
        list = new ArrayList<>();
        list.add(new SanPham(1, "Kem Ốc Quế", 10000, R.drawable.kem_oc_que,"KEM"));
        list.add(new SanPham(2, "Super Sundea Socola", 25000, R.drawable.kem_socola,"KEM"));
        list.add(new SanPham(3, "Super Sundea Trân Châu Đường Đen", 25000, R.drawable.kem_tcdd,"KEM"));
        list.add(new SanPham(4, "Super Sundea Xoài", 25000, R.drawable.kem_xoai,"KEM"));
        list.add(new SanPham(5, "Super Sundea Lô Hội", 25000, R.drawable.kem_lo_hoi,"KEM"));
        list.add(new SanPham(6, "Sữa Kem Lắc Dâu Tây", 25000, R.drawable.sua_kem_lac_dau,"KEM"));
        list.add(new SanPham(7, "Hồng Trà Kem", 27000, R.drawable.hong_tra_kem,"KEM"));

        //Gan adapter de hien thi
        adapter = new SanPhamAdapter(getActivity(), list);
        listViewkem.setAdapter(adapter);

        //Xu ly bam vao cac mon
        listViewkem.setOnItemClickListener((adapterView, v, position, id) -> {
            SanPham sp = list.get(position);

            Intent myIntent = new Intent(getActivity(), DetailActivity.class);
            myIntent.putExtra("id", sp.getId());
            myIntent.putExtra("name", sp.getName());
            myIntent.putExtra("price", sp.getPrice());
            myIntent.putExtra("image", sp.getImage());
            myIntent.putExtra("loai", sp.getLoai());
            startActivity(myIntent);
        });
            return view;
    }
}