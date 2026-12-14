<div align="center">

# ⚽ PitchBoss FM

**Game manajer sepak bola mobile-first dengan simulasi pertandingan live, taktik, transfer, keuangan, dan akademi — semuanya dalam satu file HTML, dibungkus jadi aplikasi Android.**

![Platform](https://img.shields.io/badge/platform-Android-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?logo=kotlin&logoColor=white)
![Min SDK](https://img.shields.io/badge/minSdk-24-blue)
![Bahasa](https://img.shields.io/badge/bahasa-Indonesia-red)

</div>

---

## 📖 Tentang

PitchBoss FM adalah game *football manager* yang dimainkan di HP. Seluruh logika game, UI, dan simulasi ada di satu file, [`football_manager.html`](football_manager.html) (HTML + CSS + JavaScript murni, tanpa framework). Di Android, file itu dimuat lewat `WebView` di dalam aplikasi Kotlin/Jetpack Compose, jadi bisa diinstal seperti aplikasi biasa.
<img width="1080" height="2400" alt="image" src="https://github.com/user-attachments/assets/4f992d37-f8d0-4009-910c-924542634ffd" />
<img width="1080" height="2400" alt="image" src="https://github.com/user-attachments/assets/4321d084-f51f-4848-acf1-642f6dcb92f7" />
<img width="1080" height="2400" alt="image" src="https://github.com/user-attachments/assets/eec62616-a0a9-45a2-a312-8539d56777f5" />

Kamu bisa memilih klub dari **100 liga dunia**, lalu menjalankan karier sebagai manajer tim utama atau pelatih akademi U-19.

## ✨ Fitur

- **Dua peran karier**: Manajer Tim Utama atau Pelatih Akademi U-19
- **100 liga dunia**: pilih liga dan klub dari berbagai wilayah, termasuk Liga 1 Indonesia
- **Simulasi pertandingan live** dengan kompetisi liga dan piala
- **Taktik**: formasi (4-3-3, 4-4-2, 3-5-2, 4-2-3-1, 3-4-3), pressing, mentalitas, dan susunan pemain inti
- **Skuad**: kelola pemain, kondisi fisik, cedera, dan kontrak
- **Transfer**: beli permanen atau pinjam (loan), bursa transfer, scouting, dan negosiasi gaji
- **Keuangan klub**: gaji, sponsor, stadion, dan kepercayaan manajemen (*board confidence*)
- **Latihan mingguan**: atur fokus tim (Balanced, Attacking, Defending, Tactical, Fitness, Set Pieces) dan intensitas
- **Akademi**: kembangkan pemain muda dan promosikan ke tim utama
- **Simpan & muat progres**: tersimpan otomatis di penyimpanan lokal, dengan opsi salin save ke clipboard (JSON)
- **Logo klub & foto pemain** diambil dari Wikipedia/Wikidata/Wikimedia Commons dan TheSportsDB bila tersedia
- **Tombol Back Android** terintegrasi dengan navigasi di dalam game

Navigasi utama: **Home · Squad · Tactics · Transfer · Club · Liga**

## 🧱 Tech Stack

| Bagian | Teknologi |
| --- | --- |
| Game | HTML, CSS, JavaScript (satu file, tanpa dependensi) |
| Wrapper Android | Kotlin, Jetpack Compose, `WebView` |
| Build | Gradle (Kotlin DSL), Android Gradle Plugin 9.1.1 |
| Target | `minSdk 24` · `targetSdk 36` |

## 📁 Struktur Proyek

```
.
├── app/
│   └── src/main/
│       ├── java/com/example/MainActivity.kt   # Host WebView + bridge ke Android
│       ├── assets/football_manager.html       # Game yang dimuat aplikasi
│       ├── res/                               # Ikon, tema, string
│       └── AndroidManifest.xml
├── football_manager.html                      # Salinan game untuk dijalankan langsung di browser
├── gradle/                                    # Gradle wrapper & version catalog
├── build.gradle.kts
├── settings.gradle.kts
└── metadata.json
```

## 🚀 Cara Menjalankan

### Opsi 1 — Langsung di browser

Cukup buka `football_manager.html` di browser. Tidak perlu build atau server. Untuk tampilan terbaik, gunakan mode layar HP (DevTools → *Toggle device toolbar*).

> Koneksi internet dibutuhkan agar logo klub dan foto pemain bisa dimuat. Game tetap bisa dimainkan tanpa itu.

### Opsi 2 — Sebagai aplikasi Android

**Prasyarat:** [Android Studio](https://developer.android.com/studio) versi terbaru dengan JDK 11+.

1. Clone repo ini:
   ```bash
   git clone https://github.com/<username>/pitchboss-fm.git
   cd pitchboss-fm
   ```
2. Buka folder proyek di Android Studio (**Open**), lalu tunggu Gradle sync selesai.
3. Pilih emulator atau HP fisik (Android 7.0 / API 24 ke atas).
4. Klik **Run ▶**.

Atau lewat terminal:

```bash
./gradlew assembleDebug
```

APK debug akan ada di `app/build/outputs/apk/debug/`.

> **Catatan build:** konfigurasi debug memakai `debug.keystore` di root proyek (sudah masuk `.gitignore`). Jika build gagal karena keystore tidak ditemukan, buat satu dengan `keytool` atau hapus baris `signingConfig = signingConfigs.getByName("debugConfig")` di `app/build.gradle.kts`. Build release membutuhkan variabel lingkungan `KEYSTORE_PATH`, `STORE_PASSWORD`, dan `KEY_PASSWORD`.

### Sinkronisasi file game

Aplikasi Android memuat `app/src/main/assets/football_manager.html`. Jika kamu mengubah game, pastikan perubahan juga disalin ke file itu:

```bash
cp football_manager.html app/src/main/assets/football_manager.html
```

## 🔑 Environment (opsional)

File `.env.example` berisi placeholder `GEMINI_API_KEY`. Versi game saat ini **tidak memerlukan** API key untuk dimainkan. Jika kamu menambahkan fitur yang memakai Gemini API, salin `.env.example` menjadi `.env` dan isi key-nya. File `.env` sudah di-ignore oleh Git, jadi aman dari ter-commit.

## 🤝 Kontribusi

Pull request dan saran sangat diterima.

1. Fork repo ini
2. Buat branch fitur: `git checkout -b fitur/nama-fitur`
3. Commit perubahan: `git commit -m "Tambah fitur ..."`
4. Push dan buka Pull Request

## 📄 Lisensi

Belum ditentukan. Tambahkan file `LICENSE` (misalnya MIT) sebelum repo dipublikasikan.

## ⚠️ Disclaimer

Proyek ini adalah game fan-made untuk hiburan dan tidak berafiliasi dengan klub, liga, pemain, atau waralaba game manajer sepak bola mana pun. Nama dan logo yang tampil adalah milik pemiliknya masing-masing.
