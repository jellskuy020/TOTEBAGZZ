# TOTEBAGZ — Full-stack e-commerce starter

Project e-commerce totebag menggunakan HTML, CSS, JavaScript, dan Java Spring Boot. Database demo memakai H2 in-memory; MySQL tersedia untuk penyimpanan persisten.

## Fitur yang sudah disiapkan
- Katalog produk dari database H2/MySQL, pencarian produk, keranjang.
- Registrasi/login customer dengan password BCrypt dan session.
- Checkout QRIS statis manual, reservasi stok, dan riwayat pesanan.
- TOTEBAGZ Points: setiap Rp10.000 transaksi memperoleh 10 poin; 100 poin ditukar Rp1.000.
- Custom Design Studio: pilihan warna, teks, font, upload gambar, drag gambar, download preview, dan checkout custom item.
- Panel customer: edit profil, riwayat pesanan dan status, serta riwayat poin.
- Panel admin: ringkasan omzet/pesanan/customer/produk, daftar customer, update status pesanan, dan tambah/edit/nonaktifkan produk (akses role ADMIN).
- Seed produk awal dan akun demo admin/customer.

## Menjalankan demo tanpa MySQL

Persyaratan: Java 17+ dan Maven 3.9+. Dari PowerShell:

```powershell
cd D:\game\totebagz-fullstack\backend
$env:SPRING_PROFILES_ACTIVE = "demo"
mvn spring-boot:run
```

Buka `http://localhost:8080`. Data produk dan akun admin akan dibuat otomatis; semua data H2 hilang saat aplikasi dimatikan.

## Menjalankan dengan MySQL

Persyaratan: Java 17+, Maven 3.9+, dan MySQL 8+.

1. Buat database (opsional karena `createDatabaseIfNotExist=true`):
   ```sql
   CREATE DATABASE totebagz;
   ```
2. Dari PowerShell, atur kredensial bila berbeda dari default:
   ```powershell
   cd D:\game\totebagz-fullstack\backend
   $env:DB_USERNAME = "root"
   $env:DB_PASSWORD = "password-MySQL-Anda"
   ```
3. Jalankan tanpa mengaktifkan profil `demo` dari folder `backend`:
   ```powershell
   Remove-Item Env:SPRING_PROFILES_ACTIVE -ErrorAction SilentlyContinue
   mvn spring-boot:run
   ```
4. Buka `http://localhost:8080`.

## Deploy ke Vercel, Render, dan Supabase

Frontend statis di-deploy ke Vercel, backend Spring Boot ke Render, dan PostgreSQL disediakan Supabase. Kredensial database hanya disimpan sebagai environment variables di Render; jangan masukkan ke frontend atau repository.

1. Push repository ini ke GitHub.
2. Buat project Supabase. Dari **Connect**, pilih **Session pooler** dan salin host, port, database, serta username dari connection string. Render memakai backend persisten; session pooler cocok untuk koneksi IPv4. Ubah connection string menjadi JDBC:
   ```text
   jdbc:postgresql://<POOLER-HOST>:5432/postgres?sslmode=require
   ```
   Isi password database di environment variable terpisah.
3. Di Render, buat **Blueprint** dari repository ini dan konfirmasi service `totebagz-api` dari `render.yaml`. Isi `SUPABASE_JDBC_URL`, `SUPABASE_DB_USERNAME`, `SUPABASE_DB_PASSWORD`, `BOOTSTRAP_ADMIN_EMAIL`, `BOOTSTRAP_ADMIN_PASSWORD`, `BOOTSTRAP_CUSTOMER_EMAIL`, dan `BOOTSTRAP_CUSTOMER_PASSWORD` saat diminta. Gunakan password unik yang kuat. Render memakai `backend/Dockerfile` dengan repository root sebagai build context.
4. Setelah service Render aktif, pastikan URL service-nya `https://totebagz-api.onrender.com`. Jika Render memberikan hostname berbeda, ubah destination rewrite di `frontend/vercel.json` agar memakai hostname tersebut.
5. Import repository yang sama ke Vercel dan set **Root Directory** ke `frontend`. Konfigurasi `frontend/vercel.json` menyalin frontend ke `frontend/dist` dan meneruskan `/api/*` ke Render, sehingga session login tetap memakai origin Vercel.
6. Deploy Vercel, buka URL deployment, lalu cek katalog dan login. Endpoint backend dapat dicek di `https://<HOST-RENDER>/api/products`.

Render free service dapat tidur saat tidak aktif. Request pertama setelah idle bisa lambat. Database Supabase baru juga tidak otomatis berisi data dari database lokal/MySQL; seeder hanya menambahkan data awal yang didefinisikan aplikasi.

## QRIS statis

Gambar QRIS milik merchant tersedia di `frontend\assets\qris.jpg` dan ikut disertakan di deployment Vercel maupun backend. Aplikasi memakai `/assets/qris.jpg` secara default; atur `QRIS_IMAGE_URL` hanya jika lokasinya berbeda. Checkout tetap dinonaktifkan jika gambar tidak tersedia.

Untuk MySQL non-default, atur `DB_URL`, `DB_USERNAME`, dan `DB_PASSWORD` sebelum menjalankan aplikasi.

## Akun awal demo

Dengan profil `demo`, aplikasi membuat dua akun berikut jika emailnya belum terdaftar:

| Peran | Email | Password |
|---|---|---|
| Admin | `admin@totebagz.local` | `Admin12345!` |
| Customer | `customer@totebagz.local` | `Customer12345!` |

Di Supabase, kredensial akun awal wajib diatur melalui empat environment variables `BOOTSTRAP_*` di Render. Akun hanya dibuat bila email belum ada; password akun yang sudah tersimpan tidak akan ditimpa saat restart. Jangan gunakan password demo di deployment publik.

## Aturan poin
- Perolehan: 10 poin untuk setiap Rp10.000 total setelah diskon.
- Penukaran: 100 poin = Rp1.000.
- Backend memvalidasi saldo poin; frontend tidak menjadi sumber kebenaran.
- Poin penukaran ditahan saat checkout dan dikembalikan jika pesanan menunggu pembayaran dibatalkan.
- Poin perolehan diberikan setelah admin memeriksa transaksi QRIS di akun merchant dan mengubah status menjadi `PAID`.

## Fitur demo vs produksi
- Tampilan marketplace menggunakan gaya premium cream, charcoal, dan sage.
- QRIS menggunakan kode statis: pembeli perlu memasukkan nominal yang tepat, lalu admin memverifikasi pembayaran secara manual. Ini bukan payment gateway dan aplikasi tidak menerima konfirmasi otomatis dari GoPay.
- Status pesanan baru: `PENDING_PAYMENT` → admin verifikasi menjadi `PAID` → `PROCESSING` → `SHIPPED` → `COMPLETED`. Admin dapat membatalkan pesanan yang masih `PENDING_PAYMENT`; stok dan poin yang ditahan akan dikembalikan.
- `PAID_DEMO` tetap didukung untuk pesanan demo lama.

## Catatan penting sebelum produksi
- QRIS statis tidak memverifikasi pembayaran otomatis. Jangan tandai pesanan `PAID` sebelum mengecek transaksi pada aplikasi/akun merchant.
- Untuk pembayaran otomatis, integrasikan API resmi payment provider dan verifikasi callback/webhook bertanda tangan.
- Tambahkan validasi alamat, ongkir, pajak, invoice, pembatalan/refund, dan status fulfillment.
- Endpoint admin sudah memeriksa role pada session, tetapi perlu pembatasan rate, audit log, CSRF protection untuk deployment berbasis cookie, validasi upload, dan pengamanan CORS/origin.
- File desain disimpan sebagai data URL pada detail order; untuk skala produksi pindahkan ke object storage (S3/MinIO) dan simpan URL.
- UI admin tersedia untuk CRUD produk, status pesanan, ringkasan, dan daftar customer.
- Gunakan HTTPS, secrets dari environment/secret manager, backup database, dan monitoring.

## Struktur
- `frontend/` — website untuk Vercel (HTML, CSS, JS, QRIS)
- `backend/` — aplikasi Spring Boot untuk Render (Maven, Java, dan konfigurasi database)
- `render.yaml` — konfigurasi deployment backend
