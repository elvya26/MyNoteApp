# MyNote 📝

**MyNote** adalah aplikasi catatan sederhana berbasis Android yang dibangun menggunakan **Jetpack Compose**. Aplikasi ini dirancang untuk memudahkan pengguna dalam mencatat ide, tugas, atau informasi penting lainnya dengan antarmuka yang bersih dan fitur kustomisasi ala *sticky notes*.

## ✨ Fitur Utama

- **Kustomisasi Warna**: Ganti warna latar belakang setiap catatan sesuai keinginan untuk pengorganisasian yang lebih visual.
- **Pin Catatan**: Sematkan catatan penting agar selalu muncul di urutan teratas daftar.
- **Waktu Pembaruan**: Menampilkan tanggal dan jam terakhir catatan dibuat atau diperbarui.
- **Penyimpanan Permanen**: Catatan disimpan di penyimpanan lokal menggunakan `SharedPreferences` dan `Gson`, sehingga data tetap aman meskipun aplikasi ditutup.
- **Navigasi Modern**: Perpindahan antar layar yang mulus menggunakan *Compose Navigation*.
- **Halaman Tentang**: Informasi mengenai pengembang aplikasi.

## 📸 Cuplikan Layar

Berikut adalah tampilan antarmuka dari aplikasi MyNote:

| Beranda | Tambah Catatan | Edit Catatan | Tentang Aplikasi |
| :---: | :---: | :---: | :---: |
| ![Beranda](screenshots/beranda.png) | ![Tambah](screenshots/tambahcatatan.png) | ![Edit](screenshots/editcatatan.png) | ![About](screenshots/about.png) |

## 🛠️ Teknologi yang Digunakan

- **Bahasa**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Design System**: Material Design 3
- **Arsitektur**: MVVM (Model-View-ViewModel)
- **Komponen**:
  - `ViewModel` & `StateFlow` (Manajemen State)
  - `Navigation Compose` (Navigasi antar Layar)
  - `SharedPreferences` & `Gson` (Local Persistence)
  - `AndroidX Lifecycle` (Awareness terhadap siklus hidup Android)

## 📁 Struktur Proyek

```text
com.dosen.mynotemaster/
├── model/          # Data class (Note)
├── viewmodel/      # Logika bisnis & manajemen data (NoteViewModel)
├── screens/        # Komponen UI (Dashboard, Editor, About)
├── navigation/     # Konfigurasi rute & graf navigasi
└── MainActivity.kt # Entry point aplikasi
```

## 👨‍💻 Pengembang

- **Nama**: Elvya Hikmal
- **NIM**: 2211512345
- **Tanggal**: Juli 2026

---
*Dibuat untuk memenuhi tugas pengembangan aplikasi mobile.*
