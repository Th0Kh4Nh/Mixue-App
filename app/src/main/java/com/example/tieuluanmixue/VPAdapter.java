package com.example.tieuluanmixue;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import java.util.ArrayList;

public class VPAdapter extends FragmentStatePagerAdapter {
    //Tạo mảng chứa các Fragment
    private final ArrayList<Fragment> fragmentArrayList = new ArrayList<>();
    //Tạo mảng chứa các tiêu đề Tab
    private final ArrayList<String> fragmentTitle = new ArrayList<>();

    //Phương thức khởi tạo, Click chuột phải chọn Generate...
    public VPAdapter(FragmentManager fm, int behavior) {
        super(fm, behavior);
    }

    //Phương thức lấy các Fragment đưa vào Tab
    @NonNull
    @Override
    public Fragment getItem(int position) {
        return fragmentArrayList.get(position);
    }

    //Phương thức đếm các Fragment trong Tab
    @Override
    public int getCount() {
        return fragmentArrayList.size();
    }

    //Phương thức đưa các Fragment và tiêu đề vào Tab
    public void addFragment(Fragment fragment, String title) {
        fragmentArrayList.add(fragment);
        fragmentTitle.add(title);
    }

    //Phương thức lấy tiêu đề Tab
    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        return fragmentTitle.get(position);
    }
}
