# Paket Dokumentasi & Adaptasi GZ Manager (Jize Edition)

## Struktur Isi ZIP
- `MASTER_PROMPT_GZ_MANAGER.md` : Prompt lengkap dari awal sampai akhir untuk pengembangan AI Studio / GitHub.
- `AndroidManifest_aliases.xml` : Potongan deklarasi `<activity-alias>` untuk fitur Ganti Ikon Aplikasi.
- `res/values/colors.xml` : Palet warna tema ungu-perak Jize Edition.
- `res/values/strings.xml` : String identitas aplikasi & dialog Tentang.
- `res/layout/main_ubah_icon.xml` : Template adaptasi layout pemilih ikon.
- `kotlin/IconSwitcher.kt` : Contoh implementasi Kotlin untuk mengganti ikon launcher.
- `kotlin/Interactive3DIcon.kt` : Contoh komponen Jetpack Compose ikon 3D interaktif.
- `skin/skin_manifest.json` : Contoh manifest validasi skin ZIP agar semua ikon terganti sempurna.

## Catatan Penempatan Aset Gambar (Manual)
Karena gambar ikon yang sudah dibuat terpisah disimpan di perangkat/chat, masukkan PNG (disarankan 192x192 atau 256x256 px) ke dalam `res/drawable-xhdpi-v4/`:
- `launcher_black.png` -> Classic Jize Ribbon (default)
- `launcher_blue.png` -> Cyber Dual-Pane Metal
- (Opsional tambahan sesuai selera untuk 4 ikon lainnya: Neon Stealth Dark, Chibi Jize Kawaii, Glassmorphism Crystal, Royal Violet & Gold)
