# CodaSoaka - Employee Management System

Aplikasi management karyawan berbasis Android menggunakan **Jetpack Compose**. Aplikasi ini dirancang untuk memudahkan monitoring kehadiran (Check-In), penugasan (Tasks), dan interaksi antar karyawan (Komentar).

## 📂 Struktur Proyek & Tata Letak Folder

Proyek ini menggunakan arsitektur MVVM (Model-View-ViewModel) yang bersih untuk memudahkan integrasi Backend di masa mendatang.

### 1. `ui/` (Layar & Antarmuka)
Berisi seluruh tampilan aplikasi yang dibuat dengan Jetpack Compose.
- **`dashboard/`**: Layar utama (Beranda) yang menampilkan daftar karyawan dan ringkasan persetujuan.
- **`checkin/`**: Layar riwayat kehadiran karyawan.
- **`task/`**: Layar pengelolaan tugas (Penugasan).
- **`komentar/`**: Layar interaksi/chat antar karyawan.
- **`settings/`**: Layar pengaturan aplikasi (Tema, Notifikasi).
- **`chat/`**: Layar percakapan (Chat) antar karyawan.
- **`login/`**: Layar autentikasi (Login & Register).
- **`splash/`**: Layar awal saat aplikasi dibuka.
- **`theme/`**: Pengaturan tema global (Warna, Tipografi/Font Poppins).

### 2. `viewmodel/` (Logika & Data)
Penghubung antara UI dan Data (Backend/API).
- Setiap layar memiliki ViewModel-nya sendiri (misal: `TaskViewModel`, `ChatViewModel`, `LoginViewModel`).
- **Penting untuk Backend**: Di dalam file-file inilah Anda akan melakukan pemanggilan API menggunakan Retrofit atau Ktor. Data saat ini masih berupa simulasi (*hardcoded*).

### 3. `model/` & `utils/`
- **`model/`**: Definisi struktur data (Data Class).
- **`utils/Result.kt`**: Wrapper standar untuk menangani status API (Loading, Success, Error).

### 4. `di/` & `usecase/`
- **`di/`**: Tempat konfigurasi Dependency Injection (misal: menyediakan instance Retrofit).
- **`usecase/`**: Tempat menyimpan logika bisnis yang lebih kompleks sebelum masuk ke ViewModel.

---

## 🛠️ Cara Kerja Aplikasi

1. **Alur Navigasi**:
   - Dimulai dari `SplashScreen` (animasi logo).
   - Masuk ke `MainScreen` di `MainActivity.kt` yang mengelola Bottom Navigation.
   - User bisa berpindah antar menu utama via Bottom Bar.
   - Dari Beranda, user bisa menekan tombol FAB (Tambah) untuk masuk ke layar Penugasan.

2. **Manajemen State**:
   - Menggunakan `StateFlow` di ViewModel untuk mengirim data ke UI secara real-time.
   - UI akan otomatis terupdate jika data di ViewModel berubah (misal setelah panggil API).

3. **Autentikasi & Role**:
   - `LoginViewModel` sudah disiapkan untuk menangani dua peran utama: **ATASAN** dan **KARYAWAN**.
   - Logika pemisahan dashboard berdasarkan Role dapat diimplementasikan setelah `LoginResult.Success` diterima.

3. **Asset & Resources**:
   - Gambar/Icon disimpan di `res/drawable`.
   - Font kustom menggunakan Google Fonts (Poppins).

---

## 🚀 Petunjuk untuk Pengembangan Backend

Jika ingin menghubungkan ke API asli:
1. Tambahkan library `Retrofit` atau `Ktor` di `build.gradle`.
2. Buat API Interface di folder baru `data/api/`.
3. Implementasikan pemanggilan API di fungsi `load...()` yang ada di setiap ViewModel.
4. Gunakan `Result.kt` untuk membungkus hasil respon agar UI bisa menampilkan indikator loading atau pesan error.
