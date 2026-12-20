# Business Requirements Document (BRD): Floo (Platform Persewaan C2C/B2C - MVP Simulasi)

## 1. Ringkasan Eksekutif & Latar Belakang
Banyak penjual (*seller*) di platform e-commerce konvensional mengalami kerugian akibat fenomena *wardrobing* (pembeli membeli barang, memakainya untuk acara tertentu, lalu mengajukan pengembalian barang dengan berbagai alasan). **Floo** hadir sebagai solusi resmi yang mempertemukan pemilik barang (Penyewa/Mitra) dengan pengguna yang hanya membutuhkan barang tersebut untuk jangka waktu pendek (Peminjam), dilengkapi dengan sistem **Deposit, Bukti Kondisi Barang, dan Resolusi Sengketa**.

*Catatan Versi MVP:* Untuk mempercepat validasi dan pengembangan tahap awal, proses verifikasi identitas (e-KYC) **ditiadakan**, dan alur pembayaran menggunakan sistem **Mock Payment (Simulasi)** tanpa integrasi *payment gateway* pihak ketiga.

## 2. Ruang Lingkup Produk (MVP)
- **Aplikasi Mobile (Android):** Aplikasi **Floo** untuk Peminjam dan Penyewa (mode *switch role* dalam satu aplikasi).
- **Sistem Backend & API:** Mengelola transaksi, penjadwalan sewa (*calendar booking*), *mock escrow* (rekber simulasi), deposit, pengiriman, dan pelacakan kondisi barang.

---

## 3. Kebutuhan Backend (Architecture & Modules)
**Rekomendasi Tech Stack:** Node.js (NestJS/Hono) atau Go (Fiber), **Database: Turso (libSQL / SQLite)** untuk penyimpanan relasional yang cepat dan ringan di *edge*, Cloud Storage: AWS S3 / Cloudflare R2 / Google Cloud Storage.

### A. Modul Autentikasi (Tanpa e-KYC)
- Registrasi/Login cepat menggunakan Email & Password atau Google OAuth.
- Manajemen profil dasar (Nama, Nomor Telepon/WhatsApp, Alamat Pengiriman).

### B. Modul Manajemen Produk & Kalender Sewa
- CRUD produk sewa (foto, deskripsi, syarat sewa, harga per hari/minggu, nilai deposit).
- **Availability Engine:** Sistem pengecekan ketersediaan barang berdasarkan rentang tanggal agar tidak terjadi *double-booking* (menggunakan SQLite `BEGIN IMMEDIATE` transaction locking pada Turso).

### C. Modul Transaksi, Deposit & Mock Payment
- **Simulasi Pembayaran (Mock Payment Engine):** API khusus yang memungkinkan pengguna menyimulasikan status pembayaran (*Pending* -> *Paid* / *Failed*) secara instan tanpa memotong saldo asli.
- Perhitungan otomatis biaya sewa + **Uang Jaminan (Deposit)** + ongkos kirim + denda keterlambatan (*late fee*) per jam/hari.
- Sistem *Mock Escrow*: Pencatatan saldo tertahan secara internal di database hingga barang dikembalikan dan dikonfirmasi aman oleh penyewa.

### D. Modul Logistik & Bukti Kondisi Barang
- Pilihan pengiriman terbatas pada **Kurir Instan** (GoSend/GrabExpress - simulasi/tarif flat per km) dan **Ekspedisi Reguler** (JNE/J&T - tarif flat/berat).
- Penyimpanan wajib foto/video *unboxing* dan *packing* (sebelum dikirim & saat dikembalikan) sebagai bukti valid jika terjadi sengketa kerusakan.

### E. Modul Dispute (Resolusi Sengketa)
- Sistem tiket untuk klaim kerusakan/keterlambatan, di mana Admin dapat memotong sebagian atau seluruh deposit peminjam berdasarkan bukti foto/video.

---

## 4. Kebutuhan Frontend Mobile (Android)
**Rekomendasi Tech Stack:** Kotlin (Jetpack Compose) atau Flutter.

### A. Fitur Utama Sisi Peminjam (Renter)
- **Home & Discovery:** Pencarian barang, filter berdasarkan kategori, lokasi terdekat, dan rentang tanggal ketersediaan.
- **Detail Produk:** Galeri foto, kalender interaktif (menampilkan tanggal yang sudah ter-booking), rincian harga sewa + deposit, dan ulasan.
- **Checkout & Kontrak Digital:** Ringkasan biaya, pemilihan kurir (**Instan** atau **Reguler**), dan *checkbox* persetujuan Syarat & Ketentuan sewa digital.
- **Simulasi Pembayaran:** Halaman instruksi pembayaran dengan tombol aksi cepat **"Simulasikan Bayar Berhasil"** atau **"Simulasikan Gagal"**.
- **Manajemen Pesanan & Pelacakan:** Upload bukti *unboxing* saat barang tiba, tombol pengingat jadwal pengembalian (H-1), dan input resi pengembalian.

### B. Fitur Utama Sisi Penyewa/Pemilik (Lender)
- **Dashboard Toko:** Pendapatan simulasi, status barang yang sedang disewa, dan notifikasi pesanan masuk.
- **Tambah/Kelola Produk:** Mengatur harga sewa, nominal deposit, dan memblokir tanggal tertentu (*block-out dates*) jika barang sedang dirawat/dicuci.
- **Konfirmasi Pengembalian:** Checklist kondisi barang saat kembali (Aman -> Deposit kembali ke saldo simulasi peminjam / Bermasalah -> Ajukan Klaim Deposit).

---

## 5. Rencana Sprint Tugas (Agile Roadmap - 4 Sprint @ 2 Minggu)

### Sprint 1: Fondasi, Auth & Katalog (Minggu 1 - 2)
- **Backend:** Setup project, konfigurasi database **Turso (SQLite)** beserta *migrations*, API Auth (JWT tanpa KYC), dan API CRUD Produk & Kategori.
- **Mobile:** Setup arsitektur aplikasi (MVVM/Clean Arch), integrasi UI Login/Register, halaman Home, dan Pencarian Produk.
- **Deliverable:** User bisa mendaftar, login, dan melihat daftar barang sewa di **Floo**.

### Sprint 2: Kalender, Booking Engine & Logistik (Minggu 3 - 4)
- **Backend:** Pembuatan logika *Availability Engine* (cek bentrok tanggal), kalkulasi ongkir (Instan/Reguler), dan API Checkout.
- **Mobile:** Komponen Kalender Interaktif di halaman detail produk, pilihan kurir Instan/Reguler, dan alur Checkout.
- **Deliverable:** User bisa memilih tanggal sewa, kurir, dan membuat pesanan (status: *Pending Payment*).

### Sprint 3: Mock Payment, Deposit & Bukti Kondisi (Minggu 5 - 6)
- **Backend:** Pembuatan endpoint *Mock Payment* (ubah status bayar secara instan), logika penahanan saldo *Mock Escrow* & Deposit, dan upload media.
- **Mobile:** Halaman simulasi pembayaran, fitur *switch role* ke Dashboard Penyewa, dan fitur upload foto/video bukti kondisi barang (sebelum kirim & saat terima).
- **Deliverable:** Alur transaksi penuh dari simulasi pembayaran hingga barang dikirim dan diterima berjalan lancar.

### Sprint 4: Pengembalian, Denda, Dispute & QA (Minggu 7 - 8)
- **Backend:** *Cron job* untuk pengingat pengembalian (Push Notification FCM), kalkulator denda otomatis, dan API Klaim/Dispute.
- **Mobile:** Halaman pengembalian barang, alur konfirmasi kondisi barang oleh pemilik, sistem rating/ulasan, dan *bug fixing*.
- **Deliverable:** Aplikasi MVP **Floo** siap untuk *Demo / Beta Testing*.