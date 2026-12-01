# MrPotato - starter UTS MAD (Ike Putri Jonefar, 22415050)

**Status:** Aplikasi MrPotato telah berhasil dikompilasi dan dijalankan pada emulator Android 17 API 37. Dokumentasi screenshot pengujian CheckBox, Logcat, tampilan lanskap, dan video demonstrasi telah dibuat. Pengembangan proyek menggunakan bantuan ChatGPT. Aset karakter dan avatar merupakan gambar pengganti. Tema hijau teal dipilih sementara karena aturan penentuan tema berdasarkan NIM belum tersedia. 

## A. Membuka proyek di Android Studio
1. Ekstrak ZIP. Di Android Studio, instal SDK Platform Android 35 melalui SDK Manager dan pastikan Gradle JDK 17. Buat emulator melalui Device Manager (misalnya API 35) atau hubungkan ponsel yang mengaktifkan USB debugging.
2. Folder ini berisi konfigurasi AGP 8.7.3, Gradle 8.9, compileSdk 35, targetSdk 34, minSdk 24. Gradle wrapper JAR serta skrip gradlew/gradlew.bat belum disertakan karena lingkungan pembuatan tidak memiliki Gradle atau akses unduh. Pilih salah satu cara: (a) dengan Gradle 8.9 terpasang, buka terminal di folder MrPotato dan jalankan `gradle wrapper --gradle-version 8.9`, kemudian buka folder ini di Android Studio; (b) buat proyek baru **Empty Views Activity** bernama MrPotato, package `com.example.mrpotato`, Java, minimum API 24; pertahankan wrapper dan konfigurasi Gradle yang kompatibel dari proyek baru, lalu salin isi `app/src/main/` dari starter menggantikan manifest, java, dan res yang bertabrakan. Pastikan namespace sama; jika memakai targetSdk 35 atau lebih, periksa window insets untuk edge-to-edge atau gunakan targetSdk 34 untuk contoh kelas. Jangan menimpa wrapper proyek baru dengan versi properties yang berbeda tanpa menyesuaikan JAR/skrip.
3. Ganti 11 file body.png, arms.png, ears.png, eyes.png, eyebrows.png, glasses.png, hat.png, mouth.png, mustache.png, nose.png, shoes.png di `app/src/main/res/drawable/` dengan aset resmi dosen tanpa mengubah gambar. Jika ukuran kanvas resmi sama, fitCenter menjaga keselarasan. Ganti `profil.png` dengan foto diri (PNG; jika JPEG, simpan sebagai profil.jpg dan hapus profil.png). Foto akan muncul di repo publik jika dikumpulkan sesuai ketentuan dosen.
4. Periksa `strings.xml` (nama/NIM), `colors.xml`, `dimens.xml`, `styles.xml`. Jika dosen memberi aturan tema/struktur berdasarkan NIM 22415050, sesuaikan sebelum finalisasi. Gunakan layout portrait `res/layout/activity_main.xml` dan landscape `res/layout-land/activity_main.xml`; keduanya root horizontal.
5. Klik Sync Project with Gradle Files, perbaiki error yang muncul, kemudian Build > Make Project. Pilih emulator dan tekan Run. Ambil screenshot asli (lihat panduan pengujian).

## B. Bukti screenshot langkah demi langkah (asli)
Simpan di folder bukti di luar source jika perlu. Di emulator, gunakan ikon kamera; untuk Android Studio di Windows gunakan Win+Shift+S. Nama file berikut hanya saran.

| No | Screenshot yang harus diambil | Nama file |
|---|---|---|
| 1 | Proyek Java / min SDK 24 dan package | 01_proyek.png |
| 2 | Struktur Project dan AndroidManifest.xml | 02_struktur.png |
| 3 | Drawable dengan semua aset asli dan foto sendiri | 03_drawable.png |
| 4 | strings.xml, colors.xml, dimens.xml, styles.xml | 04_resource.png (boleh beberapa) |
| 5 | XML layout portrait dan landscape serta preview | 05_layout.png |
| 6 | MainActivity, bagian mapping dan listener | 06_java.png |
| 7 | Build berhasil/Run di emulator, seluruh bagian terlihat | 07_awal.png |
| 8 | Setiap CheckBox di-uncheck lalu check ulang | 08_topi.png dst. |
| 9 | Tombol bonus: semua tersembunyi dan semua terlihat | 09_bonus.png |
| 10 | Rotasi landscape, pilihan dipertahankan | 10_lanskap.png |
| 11 | Logcat filter tag:MrPotato, perubahan dan lifecycle | 11_logcat.png |
| 12 | GitHub publik dan minimal 8 commit nyata | 12_github.png |

## C. Pengujian dan Logcat
- Fresh launch: semua checkbox true, gambar lengkap, badan tanpa checkbox. Ubah setiap pilihan dua arah, cek bahwa hanya layer yang tepat berubah, Toast muncul, dan badan tetap tampak. Klik dua tombol bonus. Uji potret dan lanskap; ubah pilihan sebelum rotasi dan cek tetap sama. Tekan Home dan kembali untuk menguji lifecycle. Pada Logcat pilih device dan proses `com.example.mrpotato`, filter `tag:MrPotato` (atau cari teks MrPotato). Salin hasil asli, jangan menulis log contoh sebagai bukti.
- Contoh pesan yang *diharapkan*, bukan hasil rekaman: `Topi checked=false visibility=INVISIBLE`; `onCreate`, `onStart`, `onResume`. Batch button memberikan satu Toast ringkas dan Log.d untuk perubahan tiap CheckBox.
- Jika aplikasi crash, buka Logcat, cari AndroidRuntime/FATAL EXCEPTION, periksa ID, drawable, package dan XML. Uji ulang setelah perbaikan.

## D. GitHub - delapan commit nyata
Buat repo publik kosong `UTS-MAD_22415050_IkePutriJonefar`. Jangan centang pembuatan README di GitHub jika sudah ada lokal. Sesuaikan nama user Git dengan akun milik sendiri. Contoh tahapan di bawah dijalankan saat masing-masing pekerjaan selesai dan sudah ditinjau; jangan mengaku membuat commit yang belum dilakukan. Jika membuat dari proyek baru, hapus file template yang tidak diperlukan sebelum staging. Simpan perubahan aset resmi setelah commit 2 agar commit 7 memuat perubahan nyata.

```bash
git init
git add .gitignore settings.gradle build.gradle gradle.properties app/build.gradle gradle gradlew gradlew.bat
git commit -m "Inisialisasi proyek Android Java"
git add app/src/main/AndroidManifest.xml app/src/main/res/drawable
git commit -m "Tambahkan manifest dan aset sementara"
git add app/src/main/res/values
git commit -m "Definisikan string warna dimensi dan style"
git add app/src/main/res/layout
git commit -m "Rancang layout potret"
git add app/src/main/res/layout-land
git commit -m "Rancang layout lanskap"
git add app/src/main/java
git commit -m "Implementasikan listener dan log siklus hidup"
# Ganti aset resmi dan foto, periksa tema, uji di Android Studio.
git add app/src/main/res
git commit -m "Gunakan aset resmi dan identitas mahasiswa"
# Isi README dengan hasil pengujian asli, kendala dan cara menjalankan.
git add README.md
git commit -m "Dokumentasikan pengujian dan petunjuk penggunaan"
git branch -M main
git remote add origin https://github.com/USERNAME/UTS-MAD_22415050_IkePutriJonefar.git
git push -u origin main
git log --oneline
git rev-parse HEAD
```
Jika nama file konfigurasi adalah .kts, sesuaikan perintah git add. Pastikan `git status` bersih, tidak ada folder build/.gradle/.idea/local.properties yang terlacak, dan tautan dapat dibuka tanpa login. Isi username yang benar. Catat hash terakhir setelah semua commit akhir.

## E. Screen record asli (1-2 menit)
Gunakan fitur Record Screen pada emulator (Extended Controls > Record and Playback jika tersedia) atau perekam Windows (Win+Alt+R jika Xbox Game Bar mendukung jendela). Alternatif: `adb shell screenrecord /sdcard/demo.mp4`, jalankan demo, Ctrl+C setelah 1-2 menit, lalu `adb pull /sdcard/demo.mp4`. Pastikan adb tersedia dan hanya satu device terhubung, atau tambahkan `-s SERIAL`.
- 00:00-00:10: buka aplikasi, tampilkan identitas asli dan semua checkbox.
- 00:10-00:50: ubah 10 checkbox satu demi satu (hilangkan dan munculkan kembali, perhatikan Toast).
- 00:50-01:05: Sembunyikan Semua lalu Tampilkan Semua.
- 01:05-01:20: putar ke landscape, perlihatkan tampilan dan status tetap sinkron; akhiri.
Unggah video asli ke Drive/YouTube unlisted dengan akses yang bisa dibuka dosen. Masukkan tautannya di lampiran laporan. Video simulasi web yang disediakan terpisah hanyalah demonstrasi rancangan dan tidak menggantikan rekaman Android.

## F. Sebelum mengumpulkan
Isi GitHub, hash, link video asli, bukti screenshot/Logcat, hasil pengujian dan refleksi sendiri pada draf laporan Word. Cantumkan bantuan AI secara jujur dan ikuti aturan dosen. Tanda tangani pernyataan orisinalitas hanya jika sesuai kenyataan. Ekspor PDF dengan nama `Laporan_UTS-MAD_22415050_IkePutriJonefar.pdf`. Unggah hanya PDF ke Classroom.

Referensi: https://developer.android.com/guide/components/activities/activity-lifecycle ; https://developer.android.com/guide/topics/resources/providing-resources ; https://developer.android.com/reference/android/widget/CompoundButton.OnCheckedChangeListener ; https://developer.android.com/build/releases/agp-8-7-0-release-notes

## Video Demonstrasi Aplikasi

Video screen record pengujian aplikasi MrPotato:

https://drive.google.com/file/d/1YjRr1BJkf-SwqbVfNFJ__rppv-ybCU7K/view

Video mendemonstrasikan penggunaan CheckBox untuk menampilkan dan menyembunyikan bagian tubuh MrPotato serta penggunaan tombol Tampilkan Semua dan Sembunyikan Semua.

