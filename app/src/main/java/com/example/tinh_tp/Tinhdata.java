package com.example.tinh_tp;

import java.util.ArrayList;

public class Tinhdata {

    public static ArrayList<Tinh> getList() {
        ArrayList<Tinh> list = new ArrayList<>();

        list.add(new Tinh("Hà Nội", "3.359 km²", "8.4 triệu", R.drawable.img));
        list.add(new Tinh("Hồ Chí Minh", "2.061 km²", "9.3 triệu", R.drawable.img_1));
        list.add(new Tinh("Đà Nẵng", "1.285 km²", "1.1 triệu", R.drawable.img_2));
        list.add(new Tinh("Hải Phòng", "1.527 km²", "2.0 triệu", R.drawable.img_3));
        list.add(new Tinh("Cần Thơ", "1.438 km²", "1.2 triệu", R.drawable.img_4));
        list.add(new Tinh("Bình Dương", "2.694 km²", "2.6 triệu", R.drawable.img_5));
        list.add(new Tinh("Nghệ An", "16.490 km²", "3.3 triệu", R.drawable.img));
        list.add(new Tinh("Thanh Hóa", "11.129 km²", "3.6 triệu", R.drawable.img_3));
        list.add(new Tinh("Huế", "5.053 km²", "1.1 triệu", R.drawable.img_4));
        list.add(new Tinh("Khánh Hòa", "5.197 km²", "1.2 triệu", R.drawable.ic_circle_8));

        return list;
    }
}
