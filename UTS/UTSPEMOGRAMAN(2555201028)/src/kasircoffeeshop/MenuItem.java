/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kasircoffeeshop;

/**
 *
 * @author WINDOWS 11
 */
public abstract class MenuItem implements LayananDapur {
   private String kodeMenu;
    private String namaMenu;
    private double hargaDasar;

    public MenuItem(String kodeMenu, String namaMenu, double hargaDasar) {
        this.kodeMenu = kodeMenu;
        this.namaMenu = namaMenu;
        setHargaDasar(hargaDasar);
    }

    public String getKodeMenu() { return kodeMenu; }
    public void setKodeMenu(String kodeMenu) { this.kodeMenu = kodeMenu; }
    public String getNamaMenu() { return namaMenu; }
    public void setNamaMenu(String namaMenu) { this.namaMenu = namaMenu; }
    public double getHargaDasar() { return hargaDasar; }

    public void setHargaDasar(double hargaDasar) {
        if (hargaDasar > 0) {
            this.hargaDasar = hargaDasar;
        } else {
            this.hargaDasar = 10000;
        }
    }

    public abstract double hitungHargaTotal(int qty);
    public abstract String getInfoTambahan();
    public abstract MenuItem salinMenu(); // Tambahan baru
}
