# Kasir Android - Aplikasi Kasir Sederhana

Aplikasi point of sale (POS) sederhana untuk Android yang memudahkan proses transaksi penjualan.

## Fitur Utama

- ✅ **Daftar Produk** - Tampilkan semua produk yang tersedia
- ✅ **Tambah Produk** - Tambahkan produk baru ke katalog
- ✅ **Pilih Produk** - Pilih produk dan tentukan jumlah
- ✅ **Hitung Total** - Otomatis menghitung total belanja
- ✅ **Checkout** - Proses pembayaran
- ✅ **Riwayat Transaksi** - Lihat transaksi sebelumnya

## Struktur Proyek

```
kasir-android/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/kasir/
│   │       │   ├── MainActivity.java              # Activity utama kasir
│   │       │   ├── AddProductActivity.java        # Activity tambah produk
│   │       │   ├── TransactionHistoryActivity.java # Activity riwayat
│   │       │   ├── Product.java                   # Model produk
│   │       │   └── ProductAdapter.java            # Adapter RecyclerView
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_add_product.xml
│   │       │   │   ├── activity_transaction_history.xml
│   │       │   │   └── item_product.xml
│   │       │   └── values/
│   │       │       ├── strings.xml
│   │       │       └── themes.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

## Persyaratan

- Android Studio (Flamingo atau lebih baru)
- JDK 8+
- Android SDK 21+
- Gradle 8.0.0+

## Instalasi & Menjalankan

1. Clone repository:
   ```bash
   git clone https://github.com/anonymouseachmad-ai/kasir-android.git
   cd kasir-android
   ```

2. Buka di Android Studio:
   - File → Open → Pilih folder kasir-android
   - Tunggu sync gradle

3. Jalankan aplikasi:
   - Klik Run atau tekan Shift + F10
   - Pilih emulator atau device fisik

## Cara Menggunakan

1. **Melihat Daftar Produk** - Layar utama menampilkan semua produk
2. **Pilih Produk** - Klik tombol "Pilih" pada produk yang ingin dibeli
3. **Masukkan Jumlah** - Ketik jumlah di field "Jumlah" dan klik OK
4. **Ulangi untuk Produk Lain** - Tambahkan lebih banyak produk
5. **Lihat Total** - Total belanja akan otomatis terhitung
6. **Checkout** - Klik tombol "Checkout" untuk selesaikan transaksi

## Fitur yang Akan Ditambahkan

- [ ] Database lokal (Room) untuk menyimpan data produk dan transaksi
- [ ] Fitur hapus dari keranjang
- [ ] Fitur diskon
- [ ] Fitur pembayaran cash
- [ ] Export laporan transaksi ke PDF
- [ ] Notifikasi
- [ ] Dark mode

## Lisensi

MIT License

## Kontribusi

Silakan buat pull request atau issue untuk perbaikan dan saran.
