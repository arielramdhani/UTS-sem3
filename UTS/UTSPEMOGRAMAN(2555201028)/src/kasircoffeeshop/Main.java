/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kasircoffeeshop;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author WINDOWS 11
 */
public class Main {
    private static ArrayList<MenuItem> daftarMenu = new ArrayList<>();
    private static ArrayList<DetailPesanan> keranjangSementara = new ArrayList<>();
    private static ArrayList<Transaksi> riwayatTransaksi = new ArrayList<>();
    private static Transaksi transaksiTerakhir = null;
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        inisialisasiMenu();
        int pilihan = 0;

        do {
            System.out.println("\n=== SISTEM KASIR BRAZKO COFFEE SHOP ===");
            System.out.println("1. Melihat Daftar Menu");
            System.out.println("2. Pemesanan (Bisa Lebih dari 1)");
            System.out.println("3. Transaksi Pembayaran");
            System.out.println("4. Bukti Transaksi Terakhir");
            System.out.println("5. Riwayat Transaksi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu (1-6): ");

            if (input.hasNextInt()) {
                pilihan = input.nextInt();
                input.nextLine();
            } else {
                System.out.println("Input harus berupa angka!");
                input.nextLine();
                continue;
            }

            switch (pilihan) {
                case 1:
                    tampilkanDaftarMenu();
                    break;
                case 2:
                    prosesPemesanan();
                    break;
                case 3:
                    prosesTransaksi();
                    break;
                case 4:
                    tampilkanBuktiTransaksi();
                    break;
                case 5:
                    tampilkanRiwayatTransaksi();
                    break;
                case 6:
                    System.out.println("Terima kasih telah menggunakan Sistem Kasir Coffee Shop!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan pilih 1-6.");
            }
        } while (pilihan != 6);
    }

    private static void inisialisasiMenu() {
        daftarMenu.add(new MinumanKopi("K01", "Americano Gayo", 20000, false, "Normal"));
        daftarMenu.add(new MinumanKopi("K02", "Caffe Latte", 25000, false, "Normal"));
        daftarMenu.add(new MinumanKopi("K03", "Caramel Macchiato", 28000, false, "Normal"));
        daftarMenu.add(new MinumanKopi("K04", "Butterscot", 23000, false, "Normal"));
        daftarMenu.add(new MinumanKopi("K05","Matchalatte", 25000, false, "Normal"));
        daftarMenu.add(new PastryMakanan("P01", "French Fries", 22000, false, 250));
        daftarMenu.add(new PastryMakanan("P02", "Cocholate Dounut", 16000, false, 320));
        daftarMenu.add(new PastryMakanan("P03", "Piscok", 10000, false, 100));
    }

    // Fitur 1: Melihat Daftar Menu (Tanpa kolom keterangan)
    private static void tampilkanDaftarMenu() {
        System.out.println("\n--- DAFTAR MENU BRAZKO COFFEE SHOP ---");
        System.out.printf("%-6s | %-22s | %-15s\n", "Kode", "Nama Menu", "Harga Dasar");
        System.out.println("--------------------------------------------------");
        for (MenuItem item : daftarMenu) {
            System.out.printf("%-6s | %-22s | Rp %,-10.0f\n",
                    item.getKodeMenu(), item.getNamaMenu(), item.getHargaDasar());
        }
    }

    // Fitur 2: Pemesanan dengan Opsi Kustomisasi Minuman & Makanan
    private static void prosesPemesanan() {
        tampilkanDaftarMenu();
        String lanjut;
        do {
            System.out.print("\nMasukkan Kode Menu yang dipesan: ");
            String kode = input.nextLine().toUpperCase();

            MenuItem menuDitemukan = null;
            for (MenuItem item : daftarMenu) {
                if (item.getKodeMenu().equalsIgnoreCase(kode)) {
                    menuDitemukan = item;
                    break;
                }
            }

            if (menuDitemukan != null) {
                // Salin objek agar kustomisasi tidak mengubah master katalog
                MenuItem itemPesanan = menuDitemukan.salinMenu();

                // Cek apakah item adalah MinumanKopi atau PastryMakanan
                if (itemPesanan instanceof MinumanKopi) {
                    MinumanKopi kopi = (MinumanKopi) itemPesanan;

                    System.out.print("Sajikan Dingin (+Rp3.000)? (y = Dingin / n = Panas): ");
                    String pilihDingin = input.nextLine();
                    kopi.setDingin(pilihDingin.equalsIgnoreCase("y"));

                    System.out.print("Less Sugar? (y = Less Sugar / n = Normal): ");
                    String pilihGula = input.nextLine();
                    kopi.setLevelGula(pilihGula.equalsIgnoreCase("y") ? "Less Sugar" : "Normal");

                } else if (itemPesanan instanceof PastryMakanan) {
                    PastryMakanan makanan = (PastryMakanan) itemPesanan;

                    System.out.print("Apakah makanan ingin dipanaskan? (y/n): ");
                    String pilihHangat = input.nextLine();
                    makanan.setHangat(pilihHangat.equalsIgnoreCase("y"));
                }

                System.out.print("Masukkan Jumlah (Qty): ");
                int qty = input.nextInt();
                input.nextLine();

                if (qty > 0) {
                    keranjangSementara.add(new DetailPesanan(itemPesanan, qty));
                    System.out.println("Berhasil menambahkan: " + itemPesanan.getNamaMenu()
                            + " [" + itemPesanan.getInfoTambahan() + "] (x" + qty + ")");
                } else {
                    System.out.println("Jumlah pesanan minimal 1.");
                }
            } else {
                System.out.println("Kode menu tidak ditemukan!");
            }

            System.out.print("Ingin menambah pesanan lain? (y/n): ");
            lanjut = input.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));
    }

    // Fitur 3: Transaksi
    private static void prosesTransaksi() {
        if (keranjangSementara.isEmpty()) {
            System.out.println("\nKeranjang pesanan masih kosong! Silakan pilih menu Pemesanan (No. 2) terlebih dahulu.");
            return;
        }

        System.out.print("\nMasukkan Nama Pelanggan: ");
        String nama = input.nextLine();

        String idTrx = "TRX-" + (riwayatTransaksi.size() + 101);
        Transaksi trxBaru = new Transaksi(idTrx, nama, keranjangSementara);

        System.out.printf("Total Tagihan yang harus dibayar: Rp %,.0f\n", trxBaru.getTotalTagihan());

        boolean lunas = false;
        while (!lunas) {
            System.out.print("Masukkan Nominal Uang Bayar: Rp ");
            double bayar = input.nextDouble();
            input.nextLine();

            if (trxBaru.prosesPembayaran(bayar)) {
                lunas = true;
                transaksiTerakhir = trxBaru;
                riwayatTransaksi.add(trxBaru);
                keranjangSementara.clear();
                System.out.println("Pembayaran berhasil! Berikut Bukti Transaksi Anda:");
                trxBaru.cetakBuktiTransaksi();
            } else {
                System.out.println("Uang pembayaran kurang! Silakan masukkan nominal yang cukup.");
            }
        }
    }

    // Fitur 4: Bukti Transaksi
    private static void tampilkanBuktiTransaksi() {
        if (transaksiTerakhir == null) {
            System.out.println("\nBelum ada transaksi yang selesai dilakukan.");
        } else {
            transaksiTerakhir.cetakBuktiTransaksi();
        }
    }

    // Fitur 5: Riwayat Transaksi
    private static void tampilkanRiwayatTransaksi() {
        System.out.println("\n--- RIWAYAT TRANSAKSI ---");
        if (riwayatTransaksi.isEmpty()) {
            System.out.println("Belum ada riwayat transaksi.");
            return;
        }

        System.out.printf("%-10s | %-20s | %-18s | %s\n", "ID Trx", "Waktu", "Pelanggan", "Total Bayar");
        System.out.println("--------------------------------------------------------------------");
        for (Transaksi trx : riwayatTransaksi) {
            System.out.printf("%-10s | %-20s | %-18s | Rp %,.0f\n",
                    trx.getIdTransaksi(), trx.getWaktuTransaksi(), trx.getNamaPelanggan(), trx.getTotalTagihan());
        }
    }
    
}
