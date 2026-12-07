/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kasircoffeeshop;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 *
 * @author WINDOWS 11
 */
public class Transaksi {
    private String idTransaksi;
    private String namaPelanggan;
    private String waktuTransaksi;
    private ArrayList<DetailPesanan> daftarPesanan;
    private double totalTagihan;
    private double uangBayar;
    private double kembalian;

    public Transaksi(String idTransaksi, String namaPelanggan, ArrayList<DetailPesanan> daftarPesanan) {
        this.idTransaksi = idTransaksi;
        this.namaPelanggan = namaPelanggan;
        this.daftarPesanan = new ArrayList<>(daftarPesanan);
        
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        this.waktuTransaksi = dtf.format(LocalDateTime.now());
        
        hitungTotalTagihan();
    }

    private void hitungTotalTagihan() {
        double total = 0;
        for (DetailPesanan dp : daftarPesanan) {
            total += dp.getSubtotal();
        }
        this.totalTagihan = total;
    }

    public double getTotalTagihan() {
        return totalTagihan;
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getWaktuTransaksi() {
        return waktuTransaksi;
    }

    public boolean prosesPembayaran(double uangBayar) {
        if (uangBayar >= totalTagihan) {
            this.uangBayar = uangBayar;
            this.kembalian = uangBayar - totalTagihan;
            return true;
        }
        return false;
    }

    public void cetakBuktiTransaksi() {
        System.out.println("\n==============================================");
        System.out.println("          BUKTI TRANSAKSI COFFEE SHOP         ");
        System.out.println("==============================================");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("Waktu        : " + waktuTransaksi);
        System.out.println("Pelanggan    : " + namaPelanggan);
        System.out.println("----------------------------------------------");
        
        int totalEstimasi = 0;
        for (DetailPesanan dp : daftarPesanan) {
            MenuItem m = dp.getItem();
            System.out.printf("%s x%d \t\t Rp %,.0f\n", m.getNamaMenu(), dp.getQty(), dp.getSubtotal());
            System.out.println("   [" + m.getInfoTambahan() + "]");
            System.out.println("   -> Status Dapur: " + m.prosesPesanan());
            totalEstimasi += m.estimasiWaktuMenit();
        }
        
        System.out.println("----------------------------------------------");
        System.out.printf("Total Tagihan : Rp %,.0f\n", totalTagihan);
        System.out.printf("Tunai Bayar   : Rp %,.0f\n", uangBayar);
        System.out.printf("Kembalian     : Rp %,.0f\n", kembalian);
        System.out.println("Estimasi Siap : ~" + totalEstimasi + " menit");
        System.out.println("==============================================\n");
    }
}
