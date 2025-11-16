package com.example.tieuluanmixue;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;

public class TraHoaQuaFragment extends Fragment {

    ListView listViewtra;
    ArrayList<SanPham> list;
    SanPhamAdapter adapter;

    public TraHoaQuaFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tra_hoa_qua, container, false);

        listViewtra = view.findViewById(R.id.listViewtra);

        //Tao danh sach mon
        list = new ArrayList<>();
        list.add(new SanPham(1, "Dương Chi Cam Lộ", 28000, R.drawable.duong_chi_cam_lo,"TRA"));
        list.add(new SanPham(2, "Nước Chanh Tươi Lạnh", 15000, R.drawable.nuoc_chanh_tuoi_lanh,"TRA"));
        list.add(new SanPham(3, "Trà Đào Bigsize", 22000, R.drawable.tra_dao_bigsize,"TRA"));
        list.add(new SanPham(4, "Trà Đào Bốn Mùa", 22000, R.drawable.tra_dao_bon_mua,"TRA"));
        list.add(new SanPham(5, "Trà Mâm Xôi", 25000, R.drawable.tra_mam_xoi,"TRA"));
        list.add(new SanPham(6, "Trà Đào Tứ Kỳ Xuân", 25000, R.drawable.tra_dao_tu_ky_xuan,"TRA"));

        //Gan adapter de hien thi
        adapter = new SanPhamAdapter(getActivity(), list);
        listViewtra.setAdapter(adapter);

        //Xu ly bam vao cac mon
        listViewtra.setOnItemClickListener((adapterView, v, position, id) -> {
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