/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package praktikum10;

/**
 *
 * @author acer
 */
public class MainTugas {
    public static void main(String[] args) {
        Pembayaran elektronik = new Elektronik();
        Pembayaran makanan = new Makanan();
        double hargaElektronik = 5000000;
        double hargaMakanan = 100000;
        System.out.printf("Pajak Elektronik (harga Rp%.0f): Rp%.0f%n",
                hargaElektronik, elektronik.hitungPajak(hargaElektronik));
        System.out.printf("Pajak Makanan (harga Rp%.0f): Rp%.0f%n",
                hargaMakanan, makanan.hitungPajak(hargaMakanan));
    }
}

