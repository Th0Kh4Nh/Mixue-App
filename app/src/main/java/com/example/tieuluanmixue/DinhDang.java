package com.example.tieuluanmixue;

import java.text.DecimalFormat;

public class DinhDang {
    public static String formatMoney(int money) {
        DecimalFormat df = new DecimalFormat("#,###");
        return df.format(money) + " đ";
    }
}
