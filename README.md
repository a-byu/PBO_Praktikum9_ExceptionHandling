# Sistem Input Data Mahasiswa (Java OOP)

Proyek praktikum Pemrograman Berorientasi Objek (OOP) berbasis Java yang mengimplementasikan konsep **Exception Handling** menggunakan hierarki **Custom Exception** (*Checked Exception*), mekanisme propagasi `throw` & `throws`, *multiple catch*, serta validasi input berulang berbasis konsol.

## 📌 Struktur & Arsitektur Kelas

Program terdiri dari 7 komponen utama:

1. **`DataMahasiswaException.java` (*Parent Custom Exception*)**
   - Berperan sebagai kelas induk (*superclass*) bagi seluruh *exception* validasi mahasiswa dengan mewarisi kelas `Exception` (*checked exception*).
   - Meneruskan pesan kesalahan ke konstruktor induk melalui `super(pesan)`.
2. **`NIMFormatException.java` (*Subclass Exception*)**
   - Mewarisi `DataMahasiswaException` untuk menangani kesalahan format Nomor Induk Mahasiswa (NIM).
   - Menyimpan konteks atribut `nim` yang bermasalah beserta *getter*-nya, dan dilempar jika NIM tidak terdiri dari tepat **10 digit angka**.
3. **`UsiaTidakValidException.java` (*Subclass Exception*)**
   - Mewarisi `DataMahasiswaException` untuk menangani kesalahan rentang usia mahasiswa.
   - Menyimpan konteks atribut `usia` yang tidak valid beserta *getter*-nya, dan dilempar jika usia berada di luar rentang **17–40 tahun**.
4. **`JurusanNotFoundException.java` (*Subclass Exception*)**
   - Mewarisi `DataMahasiswaException` untuk menangani input kode jurusan yang tidak terdaftar.
   - Menyimpan konteks atribut `jurusan` beserta *getter*-nya, dan dilempar jika jurusan tidak termasuk dalam daftar valid (`SI`, `TI`, `SK`, `MI`, `KA`).
5. **`Mahasiswa.java` (*Model Class*)**
   - Merepresentasikan entitas data mahasiswa dengan atribut terenkapsulasi (`private`): `nim`, `nama`, `usia`, dan `jurusan`.
   - Menyediakan konstruktor inisialisasi dan metode *getter* (`getNim()`, `getNama()`, `getUsia()`, `getJurusan()`) untuk pembacaan data secara aman.
6. **`ValidatorMahasiswa.java` (*Validator Class*)**
   - Memisahkan logika pengecekan aturan bisnis melalui metode `validasi(Mahasiswa m)` yang mendeklarasikan `throws NIMFormatException, UsiaTidakValidException, JurusanNotFoundException`.
   - Memanfaatkan *regular expression* (`\\d{10}`), pengecekan batas numerik, serta `ArrayList<String>` untuk memverifikasi daftar jurusan valid.
7. **`MainInputMahasiswa.java` (*Main Class*)**
   - Mengelola interaksi input pengguna dari konsol menggunakan `Scanner` di dalam perulangan `while (!valid)` agar program tidak berhenti sebelum seluruh data valid.
   - Menerapkan blok `try` dan **multiple `catch`** untuk menangkap setiap *custom exception* spesifik maupun `NumberFormatException` saat konversi usia.

---

## 💡 Lessons Learned

Dari pengerjaan praktikum ini, beberapa konsep fundamental Java OOP dan penanganan *exception* yang berhasil dipelajari dan dipraktikkan adalah:

- **Hierarki *Custom Exception* (*Checked Exception*):**
  - Memahami cara membangun hierarki pengecualian sendiri (`DataMahasiswaException` sebagai induk dari `NIMFormatException`, `UsiaTidakValidException`, dan `JurusanNotFoundException`) agar pesan dan konteks kesalahan dapat dipisahkan secara spesifik sekaligus tetap memiliki satu induk yang seragam.
- **Perbedaan `throw` dan `throws` serta Kontrak Kompilator:**
  - Mempelajari bahwa `throws` pada tanda tangan metode `validasi()` berfungsi sebagai kontrak bahwa metode tersebut berpotensi melempar *checked exception*, sehingga pemanggil (`MainInputMahasiswa`) wajib menanganinya dengan blok `try-catch`.
- **Pemisahan Tanggung Jawab (*Separation of Concerns*):**
  - Memisahkan model data (`Mahasiswa`), logika validasi (`ValidatorMahasiswa`), representasi *error* (`*Exception`), dan alur antarmuka input (`MainInputMahasiswa`) menjadikan kode lebih modular, bersih, dan mudah ditelusuri saat terjadi *bug*.
- **Validasi Input Defensif & *Resilient Loop*:**
  - Menggunakan tipe `String` untuk NIM agar angka nol di depan (*leading zero*) tidak hilang, menormalisasi input teks dengan `.trim().toUpperCase()`, serta mengombinasikan `while` dengan *multiple catch* agar kesalahan input pengguna tidak menyebabkan *runtime crash*.

---

## Output
<img width="679" height="354" alt="Screenshot from 2026-12-04 12-35-24" src="https://github.com/user-attachments/assets/f76b639c-f938-4854-8167-6093a71ccc28" />
