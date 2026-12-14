<div align="center">

# PitchBoss FM

Game manajer sepak bola untuk HP. Seluruh game ada di satu file HTML, dan dibungkus jadi aplikasi Android lewat WebView.

![Platform](https://img.shields.io/badge/platform-Android-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?logo=kotlin&logoColor=white)
![Min SDK](https://img.shields.io/badge/minSdk-24-blue)
![License](https://img.shields.io/badge/license-MIT-green)

<br>

<img src="https://github.com/user-attachments/assets/4f992d37-f8d0-4009-910c-924542634ffd" width="215" alt="Screenshot 1" />
&nbsp;
<img src="https://github.com/user-attachments/assets/4321d084-f51f-4848-acf1-642f6dcb92f7" width="215" alt="Screenshot 2" />
&nbsp;
<img src="https://github.com/user-attachments/assets/eec62616-a0a9-45a2-a312-8539d56777f5" width="215" alt="Screenshot 3" />

</div>

## Tentang

PitchBoss FM adalah game football manager berbahasa Indonesia. Logika game, tampilan, dan simulasi pertandingan ada di satu file, `football_manager.html`, ditulis dengan HTML, CSS, dan JavaScript tanpa framework. Di Android, file itu dimuat lewat `WebView` di dalam aplikasi Kotlin dengan Jetpack Compose.

Kamu memilih klub dari 100 liga dunia, lalu main sebagai manajer tim utama atau pelatih akademi U-19.

## Fitur

- Dua peran: manajer tim utama atau pelatih akademi U-19
- 100 liga dunia, termasuk Liga 1 Indonesia
- Simulasi pertandingan live, dengan kompetisi liga dan piala
- Taktik: formasi 4-3-3, 4-4-2, 3-5-2, 4-2-3-1, 3-4-3, pressing, mentalitas, dan susunan pemain inti
- Skuad: kondisi fisik, cedera, dan kontrak pemain
- Transfer: beli permanen atau pinjam, bursa transfer, scouting, dan negosiasi gaji
- Keuangan: gaji, sponsor, stadion, dan kepercayaan manajemen
- Latihan mingguan dengan pilihan fokus (Balanced, Attacking, Defending, Tactical, Fitness, Set Pieces) dan intensitas
- Akademi untuk mengembangkan pemain muda
- Progres tersimpan otomatis di penyimpanan lokal, dan save bisa disalin ke clipboard sebagai JSON
- Logo klub dan foto pemain diambil dari Wikipedia, Wikidata, Wikimedia Commons, dan TheSportsDB bila tersedia

Menu utama: Home, Squad, Tactics, Transfer, Club, Liga.

## Tech stack

| Bagian | Teknologi |
| --- | --- |
| Game | HTML, CSS, JavaScript (satu file) |
| Wrapper Android | Kotlin, Jetpack Compose, WebView |
| Build | Gradle Kotlin DSL, Android Gradle Plugin 9.1.1 |
| Target | minSdk 24, targetSdk 36 |

## Struktur proyek

```
.
├── app/
│   └── src/main/
│       ├── java/com/example/MainActivity.kt   # host WebView dan bridge ke Android
│       ├── assets/football_manager.html       # game yang dimuat aplikasi
│       ├── res/                               # ikon, tema, string
│       └── AndroidManifest.xml
├── football_manager.html                      # salinan untuk dibuka di browser
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── metadata.json
```

## Menjalankan

### Di browser

Buka `football_manager.html` di browser. Tidak perlu build atau server. Pakai mode layar HP (DevTools, Toggle device toolbar) supaya tampilannya pas.

Logo klub dan foto pemain butuh internet. Game tetap bisa dimainkan tanpa itu.

### Di Android

Butuh Android Studio dan JDK 11 atau lebih baru.

```bash
git clone https://github.com/<username>/pitchboss-fm.git
cd pitchboss-fm
```

Buka folder proyek di Android Studio, tunggu Gradle sync selesai, pilih emulator atau HP (Android 7.0 ke atas), lalu klik Run. Dari terminal:

```bash
./gradlew assembleDebug
```

APK debug ada di `app/build/outputs/apk/debug/`.

Build debug memakai `debug.keystore` di root proyek, yang sudah masuk `.gitignore`. Kalau build gagal karena keystore tidak ada, buat dengan `keytool` atau hapus baris `signingConfig = signingConfigs.getByName("debugConfig")` di `app/build.gradle.kts`. Build release butuh variabel lingkungan `KEYSTORE_PATH`, `STORE_PASSWORD`, dan `KEY_PASSWORD`.

### Menyalin perubahan game ke aplikasi

Aplikasi memuat `app/src/main/assets/football_manager.html`. Setelah mengedit `football_manager.html` di root, salin ke sana:

```bash
cp football_manager.html app/src/main/assets/football_manager.html
```

## Environment

`.env.example` berisi placeholder `GEMINI_API_KEY`. Game ini tidak memakai API key untuk dimainkan. Kalau kamu menambah fitur yang memakai Gemini API, salin `.env.example` ke `.env` dan isi key-nya. File `.env` sudah ada di `.gitignore`.

## Kontribusi

Fork repo, buat branch, commit, lalu buka pull request.

## Lisensi

Dirilis dengan lisensi MIT. Lihat file [LICENSE](LICENSE).

Proyek ini tidak berafiliasi dengan klub, liga, pemain, atau game manajer sepak bola mana pun. Nama dan logo yang tampil milik pemiliknya masing-masing.
