package app.gui;

import java.text.NumberFormat;
import java.util.Locale;

public class Ui {
    private static final NumberFormat RUPIAH = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    public static String rp(int n) {
        return RUPIAH.format(n);
    }
}