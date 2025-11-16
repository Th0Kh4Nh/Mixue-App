package com.example.tieuluanmixue;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;

public class TraSuaFragment extends Fragment {

    ListView listViewsua;
    ArrayList<SanPham> list;
    SanPhamAdapter adapter;

    public TraSuaFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tra_sua, container, false);

        listViewsua = view.findViewById(R.id.listViewsua);

        //Tao danh sach mon
        list = new ArrayList<>();
        list.add(new SanPham(1, "Trà Sữa Trân Châu Đường Đen", 25000, R.drawable.tra_sua_tcdd,"SUA"));
        list.add(new SanPham(2, "Trà Sữa Ococo", 28000, R.drawable.tra_sua_ococo,"SUA"));
        list.add(new SanPham(3, "Trà Sữa 2J", 25000, R.drawable.tra_sua_2j,"SUA"));
        list.add(new SanPham(4, "Trà Sữa 3Q", 25000, R.drawable.tra_sua_3q,"SUA"));
        list.add(new SanPham(5, "Trà Sữa Thạch Dừa", 25000, R.drawable.tra_sua_thach_dua,"SUA"));
        list.add(new SanPham(6, "Trà Sữa Bá Vương", 30000, R.drawable.tra_sua_ba_vuong,"SUA"));

        //Gan adapter de hien thi
        adapter = new SanPhamAdapter(getActivity(), list);
        listViewsua.setAdapter(adapter);

        //Xu ly bam vao cac mon
        listViewsua.setOnItemClickListener((adapterView, v, position, id) -> {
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