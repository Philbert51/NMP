# DapurOK

Project Native Mobile Programming - Gasal 2026/2027
placeholder - KP C

**Github Repository** : https://github.com/Philbert51/NMP

## Anggota Kelompok

1. Michael Joshua - 160424083
2. Dennis Alexander Kamaruddin - 160424050
3. Nadia Maria Veltroni - 160424117

## Deskripsi Singkat

DapurOK adalah aplikasi katalog makanan berbasis Android yang dikembangkan menggunakan bahasa pemrograman Kotlin dan layout XML klasik dengan menerapkan standar Material Design. Aplikasi ini memungkinkan pengguna untuk melihat daftar makanan yang tersedia, melihat detail informasi produk, serta menambahkan data makanan baru yang terhubung secara langsung dengan web service (PHP & MySQL) menggunakan pustaka Volley.

## Fitur Utama

- **LoginActivity**: masuk ke aplikasi sebelum ke halaman utama.
- **ListProductFragment**: menampilkan daftar produk yang terdaftar di database. Menggunakan RecyclerView dan CardView.
- **AddProductFragment**: form penambahan barang. Terdapat fitur implicit intent penggunaan kamera untuk menangkap gambar.
- **MainActivity**: perpindahan antara List Product dan Add Product menggunakan BottomNavigationView dan Fragment, serta ke halaman detail (DetailActivity).
- **DetailActivity**: menampilkan rincian makanan, tombol tambah/kurangi stok, dan implicit intent untuk membagikan info makanan ke aplikasi lain.

## Cara Menjalankan Aplikasi

1. **Jalankan XAMPP**: buka XAMPP Control Panel, klik Start pada Apache dan MySQL.
2. **Salin file PHP**: copy folder nmp dari repo ini ke C:\xampp\htdocs\.
3. **Import database**: buka http://localhost/phpmyadmin, pilih tab Import, pilih nmp/myproduct.sql, klik Import. Database myproduct dibuat otomatis.
4. **Run**: buka project di Android Studio, klik Sync Project with Gradle Files jika diminta, lalu klik Run ke emulator atau HP.
5. **Login**: username admin, password admin123. Isi kolom IP Address:
   - Emulator: 10.0.2.2 (sudah terisi otomatis)
   - HP asli: IPv4 laptop (cek dengan ipconfig), HP dan laptop harus satu Wi-Fi

## Deklarasi Penggunaan Kecerdasan Buatan (AI)

- Google Gemini: halaman Home, membantu menyusun kerangka awal, merapikan struktur layout XML, menyesuaikan ViewBinding.
- Google Gemini: template README.
- ChatGPT: membantu membuat AddProductFragment.kt, DetailActivity.kt, ProductAdapter.kt.
- Claude: membantu merancang layout XML pada halaman detail produk dan item produk.
- **ProductAdapter**: membantu debugging penggunaan Picasso dari folder images/ dan binding category, stockType, available ke card (Claude)
- **AddProductFragment**: membantu implementasi ACTION_IMAGE_CAPTURE + izin CAMERA, konversi foto ke Base64, ArrayAdapter spinner, dan ErrorListener (Claude)
- **Layout XML** (activity_detail, fragment_add_product, item_product): membantu mengganti warna hardcode di xml menjadi ?attr/colorPrimary, ?attr/colorSecondary, ?attr/colorSurface (Claude)
- **PHP** (add_product.php, koneksi.php, get_products.php): membantu base64_decode foto, bind_param field baru, dan respon error koneksi dalam JSON (Claude)
- **SQL** (myproduct.sql): membantu rename kolom ke stockType dan menambah CREATE DATABASE/USE (Claude)
- **Debugging**: membantu mencari penyebab JsonSyntaxException (Gson), TimeoutError (Volley), dan layout tombol Share (Claude)
- **Git**: membantu menyelesaikan merge conflict (Claude)
