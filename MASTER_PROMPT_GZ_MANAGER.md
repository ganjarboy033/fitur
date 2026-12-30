# MASTER PROMPT — GZ MANAGER (JIZE EDITION)
**Package Name:** `dev.bagja.gzmanager`
**Version:** `2.0.0-stable`
**Developer:** Gandzar Subagja (KruzenLab / DEV BAGJA)
**Arsitektur:** Android (Kotlin + Jetpack Compose, Material Design 3, Glass UI, 100% Offline-capable)

## 1. Identitas & Branding Aplikasi
- Ganti seluruh branding lama (MT Manager / Bin / QQ / slxsh) menjadi **GZ Manager • Jize Edition**.
- Package name: `dev.bagja.gzmanager` (alternatif: `com.kruzenlab.gzmanager`).
- Bagian **Tentang / Informasi Pengguna**:
  - Diproduksi oleh: Gandzar Subagja (KruzenLab / DEV BAGJA)
  - Nama Panggilan / Belakang: `gandzar` / `DEV BAGJA`
  - Situs Web / Repo: `github.com/ganjarboy033`
  - Status Lisensi: **Seumur Hidup (Jize Edition)** (tanpa tombol "BELI VIP").
- Subjudul header: `v2.0 - Jize Custom Skin`.

## 2. Ikon 3D Interaktif di Dialog Informasi / Tentang
- Tampilkan ikon **GZ Manager • Jize Edition** dengan efek kedalaman 3D (`graphicsLayer`: `rotationX`, `rotationY`, `cameraDistance`).
- Interaktif dengan gestur drag/geser jari untuk memutar/memiringkan ikon.
- Saat jari dilepas, ikon memantul kembali halus menggunakan `animateFloatAsState` (spring).
- Tambahkan efek kilap (*specular highlight*) yang bergerak berlawanan arah dengan kemiringan.
- Opsional *double-tap* untuk animasi putaran 360 derajat (*spin*).
- Isolasi state rotasi hanya di komponen ikon agar tidak memicu recomposition seluruh dialog dan tidak bentrok dengan scroll.

## 3. Sistem Long-Press Tooltip (Tunggal & Ganda) + Stabilitas Kinerja
- Seluruh tombol/ikon fitur: jika ditekan lama (> 800 ms–1 detik), tampilkan *tooltip* nama fitur + keterangan singkat.
  - Contoh tunggal: **Pencarian** — Mencari data, menu, atau konten di dalam aplikasi.
  - Contoh ganda/bergantian: **Pencarian / Filter** — *Pencarian:* mencari item berdasarkan kata kunci. *Filter:* menyaring hasil berdasarkan kategori tertentu.
- **Stabilitas Kinerja:**
  - Pisahkan logika tooltip dari event handler utama menggunakan `debounce`/`delay` khusus (> 800 ms).
  - Gunakan state terisolasi dan `pointer-events: none` (tidak menghalangi klik, tidak menggeser layout).
  - Batalkan timer tooltip otomatis jika jari bergeser (`touchmove`) atau dilepas sebelum waktunya.

## 4. Perbaikan & Pemuat Skin ZIP + Checkbox "Samakan dengan Wallpaper"
- Saat mengekstrak skin dari file ZIP, lakukan **validasi otomatis** menggunakan `skin_manifest.json` untuk mencocokkan nama/ID aset dengan seluruh ikon (folder, file ZIP/APK, drawer, toolbar, termasuk ikon yang muncul saat long-press/status ganda).
- Sediakan fallback ke ikon default jika ada file ZIP yang rusak/salah nama.
- Gunakan *cache-busting* / reload menyeluruh pada skin manager agar semua ikon langsung terganti sesuai isi ZIP.
- **Checkbox "Samakan dengan Wallpaper"** di pengaturan untuk setiap jenis background:
  - Jika dicentang, sinkronkan gambar/warna dominan/tema background mengikuti wallpaper aktif dan nonaktifkan sementara pengaturan background manual.

## 5. Pengubah Ikon Aplikasi (Dynamic Launcher Icon Switcher)
- Adaptasi dari `pengubah icon aplikasi.zip` menggunakan teknik `<activity-alias>` di `AndroidManifest.xml`.
- Pastikan `<intent-filter>` dengan `MAIN` dan `LAUNCHER` hanya ada di `<activity-alias>`, bukan di `.MainActivity` asli.
- 6 variasi ikon GZ Manager • Jize Edition:
  1. `Classic Jize Ribbon` (default)
  2. `Cyber Dual-Pane Metal`
  3. `Neon Stealth Dark`
  4. `Chibi Jize Kawaii`
  5. `Glassmorphism Crystal`
  6. `Royal Violet & Gold`
- Tambahkan dialog konfirmasi sebelum mengganti ikon via `PackageManager.setComponentEnabledSetting()`.

## 6. Fitur Premium Image Viewer
- Gestur: pinch-to-zoom (hingga 500%), double-tap zoom cepat, swipe kanan/kiri pindah gambar dalam satu folder.
- Info & Metadata EXIF (resolusi, ukuran, lokasi, ISO, aperture, shutter speed).
- Quick Tools: rotate 90°, flip, crop, dan tombol **"Jadikan Wallpaper Aplikasi"** (terhubung ke checkbox "Samakan dengan Wallpaper").
- Mode Slideshow otomatis dengan pilihan interval.

## 7. Fitur Premium Video Stabilizer (Offline)
- Pemrosesan 100% offline berbasis **FFmpeg (`vidstabdetect` + `vidstabtransform`)** atau Media3/OpenCV.
- Preset stabilisasi: **Ringan (Smooth)**, **Sedang (Balanced)**, **Ekstrem (Action/Workshop)**.
- Split-screen preview (*Before / After*) sebelum ekspor.
- Render latar belakang dengan indikator progres di bilah atas / **IslandBar**.
- Simpan sebagai file baru (`nama_video_stabilized.mp4`) agar file asli aman.

## 8. Fitur Premium PDF (Reader, Editor, Zoom & TTS)
- **Reader & Navigasi:** scroll vertikal / geser horizontal, Night Mode / Sepia, Bookmark, Daftar Isi, pencarian teks & highlight.
- **Editor & Anotasi:** highlight, underline, strikethrough, sticky note, coretan bebas, tanda tangan digital lokal, isi formulir.
- **PDF Tools:** Merge, Split, Compress (Rendah/Sedang/Tinggi), Gambar ke PDF, PDF ke Gambar, Enkripsi/Hapus Password, Organize Halaman (rotate/hapus/reorder).
- **Zoom Lanjutan:** pinch-to-zoom hingga 500%, double-tap, Fit Width, kaca pembesar (*Magnifier Loupe*) saat tahan jari.
- **Bacakan (Text-to-Speech Offline):**
  - Android TTS bawaan perangkat.
  - Mini-player terintegrasi **IslandBar** (Play/Pause/Stop, lompat kalimat/halaman, auto-highlight & auto-scroll, baca di latar belakang).
  - **Seekbar Kecepatan Baca (`Speech Rate`):** rentang `0.5x` – `2.0x` (default `1.0x`, `tts.setSpeechRate`).
  - **Seekbar Nada Suara (`Pitch`):** rentang `0.5x` – `2.0x` (default `1.0x`, `tts.setPitch`).
  - Tombol **Reset Default** & penyimpanan otomatis (`DataStore` / `SharedPreferences`).

## 9. Penanganan File & Pembuka XML Biner (AXML Viewer)
- **Auto "Buka dengan..." (Open With):** jika ekstensi file di luar built-in app, langsung buka dialog "Buka dengan..." berisi aplikasi eksternal (`Intent.ACTION_VIEW` via `FileProvider`), mendukung long-press "Selalu buka dengan", opsi buka di tab baru, dan fallback "Buka sebagai Teks".
- **Pembuka XML Terkompresi (AXML Viewer):** deteksi *magic bytes* `0x00080003` pada file `.xml` di dalam `.apk` atau file lepas. Dekompilasi instan ke teks terbaca dengan indentasi & syntax highlighting (offline), pencarian kata kunci, Salin Semua, Ekspor sebagai XML Teks, dan opsi lanjutan Edit & Recompile.
