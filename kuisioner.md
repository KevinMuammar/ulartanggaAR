# 📝 Kuisioner Functional Testing — UlarTanggaAR

Dokumen ini digunakan untuk melakukan pengujian fungsionalitas dan antarmuka pengguna (UI) pada aplikasi **UlarTanggaAR**. Pastikan perangkat sudah terhubung dengan kamera dan memiliki akses ke papan fisik (marker).

## 👤 Informasi Penguji

| Item | Isian |
| :--- | :--- |
| **Nama Penguji** | |
| **Tanggal Testing** | |
| **Perangkat & Model** | |
| **Versi Android** | |
| **Kondisi Lingkungan** | (Indoor / Outdoor) |
| **Intensitas Cahaya** | (Cerah / Redup / Gelap) |

---

## 🛠 Panduan Pengisian

1. Lakukan pengujian secara berurutan sesuai tabel di bawah.
2. Berikan tanda **✅ Lolos** jika fitur berfungsi sesuai harapan.
3. Berikan tanda **❌ Gagal** jika ditemukan bug atau ketidaksesuaian.
4. Berikan tanda **⏭ N/A** jika skenario tidak dapat diuji.
5. Gunakan kolom **Catatan/Feedback** untuk detail bug atau saran perbaikan.

---

## A. Antarmuka & Navigasi Utama (UI/UX)

| No | Skenario Pengujian | Hasil | Catatan/Feedback |
|:---|:---|:---:|:---|
| A1 | **Splash Screen:** Muncul saat aplikasi dibuka dan beralih otomatis ke Home dalam ~1.2 detik. | | |
| A2 | **Home Layout:** Menampilkan desain modern dengan gradient, ikon fitur, dan tombol "Mulai Petualangan". | | |
| A3 | **Edge-to-Edge:** Konten pada Home & Scanner tidak tertutup oleh *Notch/Status Bar* atau *Navigation Bar*. | | |
| A4 | **Navigasi:** Tombol "Mulai Petualangan" mengarah ke layar Kamera AR dengan lancar. | | |
| A5 | **Kembali:** Tombol *Back* (Sistem) atau tombol Panah di layar AR kembali ke Home dengan benar. | | |

## B. Image Tracking (Deteksi Marker)

| No | Skenario Pengujian | Hasil | Catatan/Feedback |
|:---|:---|:---:|:---|
| B1 | **Deteksi Valid:** Kamera mengenali marker fisik dan mengganti status menjadi "[Nama Alat] Terdeteksi". | | |
| B2 | **Status Bar UI:** Panel status di bagian atas terlihat jelas (*Glassmorphism*) dan teks terbaca. | | |
| B3 | **Marker Hilang:** Saat kamera dijauhkan/marker ditutup, status berubah menjadi "Marker hilang". | | |
| B4 | **Rescan:** Tombol *Refresh* di pojok kanan atas meriset tracker dan menghapus model yang ada. | | |
| B5 | **Multi-Marker:** Berpindah dari satu gambar ke gambar lain mengganti info instrumen secara dinamis. | | |

## C. Visualisasi AR & Interaksi 3D

| No | Skenario Pengujian | Hasil | Catatan/Feedback |
|:---|:---|:---:|:---|
| C1 | **Render Model:** Model 3D muncul tepat di atas marker dengan skala yang proporsional. | | |
| C2 | **Stabilitas:** Model tetap menempel pada marker meskipun kamera digerakkan perlahan. | | |
| C3 | **Rotasi:** User dapat memutar model 3D menggunakan gerakan dua jari (*twist/rotate*). | | |
| C4 | **Constraint:** Model **tidak bisa** digeser (*drag*) atau di-zoom sesuai batasan logic aplikasi. | | |

## D. Audio & Multimedia

| No | Skenario Pengujian | Hasil | Catatan/Feedback |
|:---|:---|:---:|:---|
| D1 | **Visibility:** Tombol ikon Melodi (♪) muncul hanya ketika instrumen telah terdeteksi. | | |
| D2 | **Playback:** Menekan tombol ♪ memutar audio asli instrumen tersebut dengan jernih. | | |
| D3 | **Interrupt:** Audio berhenti otomatis saat berpindah marker atau keluar dari layar scanner. | | |

## E. Sistem Kuis Edukasi

| No | Skenario Pengujian | Hasil | Catatan/Feedback |
|:---|:---|:---:|:---|
| E1 | **Panel Kuis:** Tombol "Buka Quiz" memunculkan panel informasi bergaya *Bottom Sheet*. | | |
| E2 | **Konten:** Menampilkan Nama, Asal Daerah, Deskripsi, dan Pertanyaan Kuis yang relevan. | | |
| E3 | **Feedback Benar:** Memilih jawaban benar memberikan warna **Hijau** pada opsi dan pesan sukses. | | |
| E4 | **Feedback Salah:** Memilih jawaban salah memberikan warna **Merah** dan menampilkan kunci jawaban. | | |
| E5 | **Locking:** Setelah menjawab, semua pilihan jawaban menjadi tidak aktif (tidak bisa diubah). | | |

## F. Skenario Khusus & Kestabilan

| No | Skenario Pengujian | Hasil | Catatan/Feedback |
|:---|:---|:---:|:---|
| F1 | **Izin Kamera:** Menolak izin kamera saat pertama kali tidak menyebabkan crash (muncul pesan). | | |
| F2 | **Rotasi Layar:** Mengubah orientasi ke Horizontal tidak merusak tampilan UI atau posisi AR. | | |
| F3 | **Low Light:** Pengujian di ruangan redup/cahaya kurang (apakah tracking masih stabil?). | | |
| F4 | **Thermal & FPS:** Aplikasi berjalan mulus (min 30 FPS) dan perangkat tidak panas berlebih (>5 menit). | | |
| F5 | **Lifecycle:** Tekan Home lalu buka kembali aplikasi, kondisi AR tetap sinkron. | | |

---

## 📊 Ringkasan Hasil Pengujian

| Kategori | Total Skenario | ✅ Lolos | ❌ Gagal | ⏭ N/A |
| :--- | :---: | :---: | :---: | :---: |
| Antarmuka & Navigasi | 5 | | | |
| Deteksi Marker | 5 | | | |
| Visualisasi AR | 4 | | | |
| Audio & Multimedia | 3 | | | |
| Sistem Kuis | 5 | | | |
| Khusus & Kestabilan | 5 | | | |
| **TOTAL** | **27** | | | |

**Persentase Kelayakan:** `(Total Lolos / 27) * 100%` = **_______ %**

---

## 📝 Catatan Tambahan & Saran Perbaikan
1. 
2. 
3. 

**Tanda Tangan Penguji,**

*( ____________________ )*
