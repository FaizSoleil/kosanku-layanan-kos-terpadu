/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kosanku.util;

/**
 *
 * @author ACER
 */
import java.text.NumberFormat;
import java.util.Locale;

public class RupiahFormatter {
    public static String formatRupiah(double amount) {
        Locale localeID = new Locale("in", "ID");
        NumberFormat formatter = NumberFormat.getCurrencyInstance(localeID);
        return formatter.format(amount);
    }

    public static double parseRupiah(String formatted) {
        String cleaned = formatted.replace("Rp", "").trim();
        cleaned = cleaned.replace(".", "").replace(",", ".");
        return Double.parseDouble(cleaned);
    }

//    public static void main(String[] args) {
//        System.out.println(formatRupiah(1000000)); // Output: Rp1.000.000,00
//    }
}
