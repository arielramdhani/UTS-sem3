/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kasircoffeeshop;

/**
 *
 * @author WINDOWS 11
 */
public class DetailPesanan {
   private MenuItem item; // Polymorphic reference
    private int qty;

    public DetailPesanan(MenuItem item, int qty) {
        this.item = item;
        setQty(qty);
    }

    public MenuItem getItem() {
        return item;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        if (qty > 0) {
            this.qty = qty;
        } else {
            this.qty = 1;
        }
    }

    public double getSubtotal() {
        // Memanggil method polymorphic sesuai tipe objek (MinumanKopi atau PastryMakanan)
        return item.hitungHargaTotal(qty);
    }  
}
