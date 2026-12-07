/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kasircoffeeshop;

/**
 *
 * @author WINDOWS 11
 */
public class MinumanKopi  extends MenuItem {
     private boolean isDingin;
    private String levelGula;

    public MinumanKopi(String kodeMenu, String namaMenu, double hargaDasar, boolean isDingin, String levelGula) {
        super(kodeMenu, namaMenu, hargaDasar);
        this.isDingin = isDingin;
        this.levelGula = levelGula;
    }

    public boolean isDingin() { return isDingin; }
    public void setDingin(boolean dingin) { isDingin = dingin; }
    public String getLevelGula() { return levelGula; }
    public void setLevelGula(String levelGula) { this.levelGula = levelGula; }

    @Override
    public double hitungHargaTotal(int qty) {
        double hargaSatuan = getHargaDasar();
        if (isDingin) {
            hargaSatuan += 3000;
        }
        return hargaSatuan * qty;
    }

    @Override
    public String getInfoTambahan() {
        String suhu = isDingin ? "Dingin (+Rp3.000)" : "Panas";
        return suhu + " | Gula: " + levelGula;
    }

    @Override
    public String prosesPesanan() {
        return "Barista menyeduh " + getNamaMenu() + " (" + (isDingin ? "Dingin" : "Panas") + ", " + levelGula + ")";
    }

    @Override
    public int estimasiWaktuMenit() {
        return 4;
    }

    @Override
    public MenuItem salinMenu() {
        return new MinumanKopi(getKodeMenu(), getNamaMenu(), getHargaDasar(), this.isDingin, this.levelGula);
    }
}
