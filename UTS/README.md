```
# Sistem Kasir Artisan Coffee Shop
```

```
**Mata Kuliah:** Pemrograman Berorientasi Objek (PBO) — Ujian Tengah Semester
(UTS)
```

```
**Nama Mahasiswa:** [Isi Nama Lengkap Anda]
**NIM:** [Isi NIM Anda]
```

```
**Kelas:** [Isi Kelas Anda]
```

```
**Link Video Presentasi (YouTube):** [Tempelkan Link Video YouTube Anda di Sini]
```

```
## 1. Deskripsi Aplikasi
```

```
**Sistem Kasir Artisan Coffee Shop** adalah aplikasi berbasis *console*
(terminal) yang dikembangkan menggunakan bahasa pemrograman **Java** pada
**NetBeans IDE**. Aplikasi ini dirancang untuk membantu kasir kedai kopi dalam
mengelola katalog menu (minuman kopi dan *pastry*/makanan), mencatat pemesanan
multi-item beserta kustomisasi penyajian, memproses pembayaran, mencetak bukti
transaksi (struk), hingga menyimpan riwayat transaksi harian.
```

```
## 2. Struktur Folder & Package Proyek
Berikut adalah susunan direktori proyek pada NetBeans IDE dan repositori GitHub:
```

```
```text
KasirCoffeeShop/
├── src/
│   └── kasircoffeeshop/              # Package utama aplikasi
│       ├── LayananDapur.java         # Interface standar proses dapur &
estimasi waktu
```

```
│       ├── MenuItem.java             # Abstract Class / Superclass item menu
│       ├── MinumanKopi.java          # Subclass 1 (Pewarisan dari MenuItem)
│       ├── PastryMakanan.java        # Subclass 2 (Pewarisan dari MenuItem)
│       ├── DetailPesanan.java        # Class relasi item pesanan & kuantitas
│       ├── Transaksi.java            # Class transaksi pembayaran & pencetakan
struk
│       └── Main.java                 # Main Class (Menu interaktif & alur
utama)
├── docs/
│   └── class-diagram.png             # Gambar UML Class Diagram (opsional jika
ekspor gambar)
└── README.md                         # Dokumentasi proyek
```
```

```
## 3. Fitur Utama Aplikasi
```

`1. **Melihat Daftar Menu**: Menampilkan katalog seluruh menu minuman kopi dan makanan yang tersedia beserta kode menu dan harga dasarnya.` 

```
2. **Pemesanan (Multi-Item & Kustomisasi)**:
```

```
   - Pelanggan dapat memesan lebih dari satu jenis item dalam satu kali
transaksi.
```

```
   - **Opsi Khusus Minuman Kopi**: Memilih penyajian **Dingin** (otomatis
menambah biaya +Rp3.000) atau **Panas**, serta tingkat gula (**Less Sugar** atau
**Normal**).
   - **Opsi Khusus Makanan (Pastry)**: Memilih opsi **Dipanaskan** di oven atau
tidak, serta mendapatkan potongan diskon Rp2.000/item jika membeli minimal 3
item.
```

```
3. **Transaksi Pembayaran**: Menghitung total tagihan secara otomatis,
memvalidasi kecukupan nominal uang tunai pelanggan, dan menghitung kembalian.
4. **Bukti Transaksi**: Mencetak struk transaksi lengkap berisi ID transaksi,
waktu transaksi, nama pelanggan, rincian item beserta preferensi penyajian,
instruksi pemrosesan dapur, estimasi waktu siap, serta rincian pembayaran.
```

```
5. **Riwayat Transaksi**: Menampilkan seluruh daftar transaksi yang telah
```

```
berhasil dibayarkan selama aplikasi berjalan.
```

# `6. **Keluar**: Mengakhiri sesi penggunaan aplikasi kasir.` 

```
## 4. Penerapan Konsep Pemrograman Berorientasi Objek (PBO)
```

```
Aplikasi ini menerapkan seluruh prinsip utama PBO sebagai berikut:
```

# `### a. Class dan Object` 

```
Aplikasi dibangun menggunakan 7 struktur file Java yang saling terhubung di
dalam package `kasircoffeeshop`:
```

- ``LayananDapur.java` (*Interface*)` 

- ``MenuItem.java` (*Abstract Superclass*)` 

- ``MinumanKopi.java` (*Subclass*)` 

- ``PastryMakanan.java` (*Subclass*)` 

```
- `DetailPesanan.java` (*Class* relasi item dan kuantitas)
```

- ``Transaksi.java` (*Class* pengelolaan pembayaran dan struk)` 

- ``Main.java` (*Class* utama / pengendali alur menu)` 

```
Instansiasi objek dilakukan saat inisialisasi katalog menu (`new
MinumanKopi(...)`, `new PastryMakanan(...)`), pembuatan detail pesanan (`new
DetailPesanan(...)`), serta pencatatan transaksi (`new Transaksi(...)`).
```

# `### b. Attribute dan Method` 

```
Setiap kelas dilengkapi atribut untuk menyimpan karakteristik objek serta
*method* berparameter untuk memproses logika bisnis, seperti
`hitungHargaTotal(int qty)`, `prosesPembayaran(double uangBayar)`,
`setHargaDasar(double hargaDasar)`, dan `setQty(int qty)`.
```

# `### c. Encapsulation` 

```
Seluruh atribut pada setiap kelas dideklarasikan dengan *access modifier*
`private` untuk menjaga keamanan data, serta diakses menggunakan *getter* dan
*setter* yang dilengkapi validasi logika:
```

```
- Pada `MenuItem.setHargaDasar(double hargaDasar)`: Mencegah input harga
bernilai nol atau negatif (otomatis diatur ke nilai default Rp10.000 jika tidak
valid).
- Pada `DetailPesanan.setQty(int qty)`: Memastikan jumlah pesanan minimal
bernilai `1`.
```

```
- Pada `Transaksi.prosesPembayaran(double uangBayar)`: Memvalidasi bahwa uang
bayar tidak boleh kurang dari total tagihan.
```

# `### d. Inheritance (Pewarisan)` 

```
- **Superclass**: `MenuItem` menyimpan atribut dan perilaku umum setiap item
menu (`kodeMenu`, `namaMenu`, `hargaDasar`).
```

```
- **Subclass 1**: `MinumanKopi extends MenuItem` mewarisi atribut induk dan
menambahkan atribut spesifik `isDingin` dan `levelGula`.
```

```
- **Subclass 2**: `PastryMakanan extends MenuItem` mewarisi atribut induk dan
menambahkan atribut spesifik `isHangat` dan `kalori`.
```

# `### e. Abstraction` 

```
Kelas `MenuItem` dideklarasikan sebagai `abstract class` karena
merepresentasikan konsep menu secara umum. Kelas ini memiliki tiga *abstract
method* (`hitungHargaTotal(int qty)`, `getInfoTambahan()`, dan `salinMenu()`)
yang wajib diimplementasikan secara konkret oleh *subclass* `MinumanKopi` dan
`PastryMakanan`.
```

# `### f. Interface` 

```
`LayananDapur` dideklarasikan sebagai `interface` yang mendefinisikan kontrak
standar pemrosesan di dapur melalui *method* `prosesPesanan()` dan
`estimasiWaktuMenit()`. *Interface* ini diimplementasikan oleh `MenuItem` dan
dijabarkan secara spesifik pada `MinumanKopi` (penyeduhan oleh barista) dan
`PastryMakanan` (pemanasan oven oleh staf).
```

```
### g. Polymorphism
- **Method Overriding**: *Method* `hitungHargaTotal(int qty)`,
`getInfoTambahan()`, `prosesPesanan()`, dan `estimasiWaktuMenit()` di-*override*
oleh `MinumanKopi` dan `PastryMakanan` dengan logika perhitungan harga dan
keterangan dapur yang berbeda.
- **Runtime Polymorphism**: Koleksi `ArrayList<MenuItem>` pada kelas `Main` dan
referensi `MenuItem` pada `DetailPesanan` menampung objek dari berbagai
*subclass* (`MinumanKopi` maupun `PastryMakanan`). Saat `hitungHargaTotal(qty)`
atau `prosesPesanan()` dipanggil saat *runtime*, Java secara otomatis
mengeksekusi perilaku sesuai tipe objek aslinya.
```

```
## 5. Diagram UML (Class Diagram)
```

```
```mermaid
classDiagram
    direction TB
    class LayananDapur["LayananDapur <<interface>>"] {
```

- `+ prosesPesanan() : String + estimasiWaktuMenit() : int }` 

```
    class MenuItem["MenuItem <<abstract>>"] {
```

```
        - kodeMenu : String
        - namaMenu : String
        - hargaDasar : double
```

- `+ MenuItem(kodeMenu : String, namaMenu : String, hargaDasar : double)` 

- `+ getKodeMenu() : String` 

- `+ setKodeMenu(kodeMenu : String) : void` 

- `+ getNamaMenu() : String` 

- `+ setNamaMenu(namaMenu : String) : void` 

- `+ getHargaDasar() : double` 

- `+ setHargaDasar(hargaDasar : double) : void` 

- `+ hitungHargaTotal(qty : int)* : double` 

```
        + getInfoTambahan()* : String
        + salinMenu()* : MenuItem
    }
```

```
    class MinumanKopi["MinumanKopi <<class>>"] {
        - isDingin : boolean
        - levelGula : String
        + MinumanKopi(kodeMenu : String, namaMenu : String, hargaDasar : double,
isDingin : boolean, levelGula : String)
        + isDingin() : boolean
```

- `+ setDingin(dingin : boolean) : void` 

- `+ getLevelGula() : String` 

```
        + setLevelGula(levelGula : String) : void
```

```
        + hitungHargaTotal(qty : int) : double
```

- `+ getInfoTambahan() : String` 

- `+ prosesPesanan() : String` 

```
        + estimasiWaktuMenit() : int
        + salinMenu() : MenuItem
    }
```

```
    class PastryMakanan["PastryMakanan <<class>>"] {
        - isHangat : boolean
        - kalori : int
        + PastryMakanan(kodeMenu : String, namaMenu : String, hargaDasar :
double, isHangat : boolean, kalori : int)
        + isHangat() : boolean
```

```
        + setHangat(hangat : boolean) : void
        + getKalori() : int
```

- `+ setKalori(kalori : int) : void` 

- `+ hitungHargaTotal(qty : int) : double` 

- `+ getInfoTambahan() : String` 

- `+ prosesPesanan() : String` 

- `+ estimasiWaktuMenit() : int` 

- `+ salinMenu() : MenuItem }` 

```
    class DetailPesanan["DetailPesanan <<class>>"] {
        - item : MenuItem
        - qty : int
```

- `+ DetailPesanan(item : MenuItem, qty : int)` 

- `+ getItem() : MenuItem` 

- `+ getQty() : int` 

- `+ setQty(qty : int) : void` 

- `+ getSubtotal() : double }` 

```
    class Transaksi["Transaksi <<class>>"] {
```

- `idTransaksi : String` 

- `namaPelanggan : String` 

- `waktuTransaksi : String` 

- `daftarPesanan : ArrayList~DetailPesanan~` 

- `totalTagihan : double` 

- `uangBayar : double` 

- `kembalian : double` 

- `+ Transaksi(idTransaksi : String, namaPelanggan : String, daftarPesanan : ArrayList~DetailPesanan~)` 

- `hitungTotalTagihan() : void` 

- `+ getTotalTagihan() : double` 

- `+ getIdTransaksi() : String` 

- `+ getNamaPelanggan() : String` 

- `+ getWaktuTransaksi() : String` 

- `+ prosesPembayaran(uangBayar : double) : boolean` 

- `+ cetakBuktiTransaksi() : void }` 

```
    class Main["Main <<class>>"] {
```

- `daftarMenu : ArrayList~MenuItem~$` 

- `keranjangSementara : ArrayList~DetailPesanan~$` 

- `riwayatTransaksi : ArrayList~Transaksi~$` 

- `transaksiTerakhir : Transaksi$` 

- `input : Scanner$` 

- `+ main(args : String[])$ : void` 

- `inisialisasiMenu()$ : void` 

- `tampilkanDaftarMenu()$ : void` 

- `prosesPemesanan()$ : void` 

- `prosesTransaksi()$ : void` 

- `tampilkanBuktiTransaksi()$ : void - tampilkanRiwayatTransaksi()$ : void }` 

```
    LayananDapur <|.. MenuItem : implements
    MenuItem <|-- MinumanKopi : extends
```

