# Floo

Aplikasi Android untuk platform persewaan barang C2C/B2C (MVP simulasi). Floo mempertemukan pemilik barang (**Penyewa/Lender**) dengan pengguna yang membutuhkan barang untuk jangka waktu pendek (**Peminjam/Renter**), dilengkapi sistem deposit, bukti kondisi barang, dan resolusi sengketa.

> Versi MVP: verifikasi identitas (e-KYC) ditiadakan dan pembayaran menggunakan **Mock Payment** (simulasi) tanpa integrasi payment gateway.

## Fitur yang Direncanakan

### Sisi Peminjam (Renter)
- Home & discovery: pencarian barang, filter kategori, lokasi terdekat, dan ketersediaan tanggal
- Detail produk: galeri foto, kalender booking, rincian harga sewa + deposit, ulasan
- Checkout & kontrak digital: ringkasan biaya, pilihan kurir (Instan/Reguler), persetujuan S&K
- Simulasi pembayaran: aksi cepat "Simulasikan Bayar Berhasil" / "Simulasikan Gagal"
- Manajemen pesanan: upload bukti unboxing, pengingat pengembalian (H-1), input resi pengembalian

### Sisi Penyewa/Pemilik (Lender)
- Dashboard toko: pendapatan simulasi, status barang disewa, notifikasi pesanan masuk
- Tambah/kelola produk: harga sewa, nominal deposit, block-out dates
- Konfirmasi pengembalian: checklist kondisi barang (Aman -> deposit kembali, Bermasalah -> ajukan klaim)

### Backend (Rencana)
- Auth (JWT, tanpa e-KYC), produk & kalender sewa (Availability Engine), Mock Payment & Mock Escrow, logistik & bukti kondisi, dispute

## Status Implementasi Saat Ini

Proyek masih tahap awal (fondasi):

- [x] Setup proyek Android (Kotlin + Jetpack Compose)
- [x] Dependency injection Hilt (`FlooApp`)
- [x] Tema Material 3 dengan dynamic color (`FlooTheme`)
- [x] Bottom navigation 4 tab: Beranda, Pesanan, Chat, Profil
- [x] Set ikon kustom (Home, Contract, Chat, Person)
- [ ] Halaman Beranda, Pesanan, Chat, Profil (masih placeholder)
- [ ] Fitur sesuai Sprint 1-4 pada BRD

Detail kebutuhan lengkap dan roadmap sprint dapat dilihat di [`business_requirements_document_brd_floo.md`](business_requirements_document_brd_floo.md).

## Tech Stack

| Komponen | Teknologi |
|---|---|
| Bahasa | Kotlin 2.5.0 |
| UI | Jetpack Compose + Material 3 |
| Build | Android Gradle Plugin 9.4.1, Gradle (Kotlin DSL) |
| DI | Hilt 2.61 + KSP |
| Navigasi | Navigation 3 (runtime & ui) |
| Networking | Retrofit 3.0.0 + kotlinx.serialization |
| Serialization | kotlinx.serialization JSON 1.13.0 |
| Lifecycle | Lifecycle Runtime KTX + Compose 2.11.1 |
| Min / Target SDK | 28 / 37 |
| Java | 17 |

## Struktur Proyek

```
floo/
├── app/
│   └── src/main/
│       ├── java/com/anydev/floo/
│       │   ├── FlooApp.kt              # Application class (@HiltAndroidApp)
│       │   ├── MainActivity.kt         # Entry point + bottom navigation
│       │   ├── core/
│       │   │   ├── icons/              # Ikon vektor kustom
│       │   │   └── theme/              # Tema, warna, tipografi Material 3
│       │   └── ui/screen/
│       │       └── HomeScreen.kt       # Halaman Beranda (placeholder)
│       ├── res/                        # Resource Android (string, mipmap, dll.)
│       └── AndroidManifest.xml
├── gradle/
│   └── libs.versions.toml              # Version catalog
├── build.gradle.kts
├── settings.gradle.kts
└── business_requirements_document_brd_floo.md
```

## Prasyarat

- Android Studio (versi terbaru dengan dukungan AGP 9.4.1)
- JDK 17
- Android SDK API 37 (compileSdk 37.2)
- Perangkat/emulator Android dengan API minimal 28

## Menjalankan Aplikasi

1. Clone repositori:
   ```bash
   git clone <url-repo>
   cd floo
   ```
2. Buka proyek di Android Studio dan tunggu Gradle sync selesai.
3. Pilih perangkat/emulator lalu klik **Run** (`Shift+F10`).

Atau via terminal:

```bash
# Windows
gradlew.bat assembleDebug

# macOS/Linux
./gradlew assembleDebug
```

APK debug akan dihasilkan di `app/build/outputs/apk/debug/`.

### Menjalankan Tes

```bash
# Windows
gradlew.bat testDebugUnitTest

# macOS/Linux
./gradlew testDebugUnitTest
```

Tes instrumented (memerlukan perangkat/emulator):

```bash
gradlew.bat connectedDebugAndroidTest
```

## Roadmap (BRD)

| Sprint | Fokus | Deliverable |
|---|---|---|
| 1 | Fondasi, Auth & Katalog | User bisa mendaftar, login, dan melihat daftar barang sewa |
| 2 | Kalender, Booking Engine & Logistik | User bisa memilih tanggal sewa, kurir, dan membuat pesanan |
| 3 | Mock Payment, Deposit & Bukti Kondisi | Alur transaksi penuh hingga barang dikirim dan diterima |
| 4 | Pengembalian, Denda, Dispute & QA | Aplikasi MVP siap demo/beta testing |

## Kontribusi

Gunakan format commit yang jelas, ikuti gaya kode Kotlin resmi (`kotlin.code.style=official`), dan pastikan `assembleDebug` serta tes unit berjalan sebelum membuat pull request.

## Lisensi

Belum ditentukan.
