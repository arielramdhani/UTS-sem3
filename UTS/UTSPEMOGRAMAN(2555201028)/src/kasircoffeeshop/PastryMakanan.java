/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kasircoffeeshop;

/**
 *
 * @author WINDOWS 11
 */
public class PastryMakanan extends MenuItem {
   private boolean isHangat;
    private int kalori;

    public PastryMakanan(String kodeMenu, String namaMenu, double hargaDasar, boolean isHangat, int kalori) {
        super(kodeMenu, namaMenu, hargaDasar);
        this.isHangat = isHangat;
        this.kalori = kalori;
    }

    public boolean isHangat() { return isHangat; }
    public void setHangat(boolean hangat) { isHangat = hangat; }
    public int getKalori() { return kalori; }
    public void setKalori(int kalori) { this.kalori = kalori; }

    @Override
    public double hitungHargaTotal(int qty) {
        double total = getHargaDasar() * qty;
        if (qty >= 3) {
            total -= (2000 * qty);
        }
        return total;
    }

    @Override
    public String getInfoTambahan() {
        String penyajian = isHangat ? "Dipanaskan Oven" : "Tidak Dipanaskan";
        return penyajian + " | " + kalori + " kkal";
    }

    @Override
    public String prosesPesanan() {
        return isHangat ? "Staf memanaskan " + getNamaMenu() + " di oven" : "Staf menyiapkan " + getNamaMenu();
    }

    @Override
    public int estimasiWaktuMenit() {
        return isHangat ? 3 : 1;
    }

    @Override
    public MenuItem salinMenu() {
        return new PastryMakanan(getKodeMenu(), getNamaMenu(), getHargaDasar(), this.isHangat, this.kalori);
    }
}
