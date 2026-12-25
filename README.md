<div align="center">
  <img src="LogoNilaiKu.png" alt="Logo NilaiKu" width="120" />
  <h1>NilaiKu — Sistem Manajemen Nilai Mahasiswa</h1>
  <p><strong>Final Project Mata Kuliah - Dasar Pemrograman</strong></p>
  <p>
    Aplikasi desktop berbasis <strong>Java Swing</strong> yang dibangun menggunakan <strong>Apache NetBeans IDE 21</strong> 
    untuk mengelola data nilai mahasiswa secara terstruktur, mulai dari autentikasi pengguna, 
    input nilai & perhitungan grade otomatis, hingga pencarian dan laporan statistik.
  </p>

  <p>
    <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
    <img src="https://img.shields.io/badge/GUI-Java%20Swing-007396?style=for-the-badge" alt="Java Swing" />
    <img src="https://img.shields.io/badge/IDE-Apache%20NetBeans%2021-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white" alt="NetBeans" />
  </p>
</div>

---

## Tampilan Aplikasi (GUI)

| Halaman Login (`LoginView`) | Halaman Input Nilai (`InputNilaiView`) | Halaman Laporan (`LaporanNilaiView`) |
| :---: | :---: | :---: |
| ![LoginView](screenshots/login-view.png) | ![InputNilaiView](screenshots/input-nilai-view.png) | ![LaporanNilaiView](screenshots/laporan-nilai-view.png) |

---

## Alur Kerja Aplikasi

Aplikasi ini berjalan secara berurutan dengan alur sebagai berikut:

1. **Inisialisasi (`NilaiKu.java`)**
   Aplikasi dimulai dari `main()` method yang memanggil dan menampilkan jendela `LoginView`.
2. **Login/Autentikasi (`LoginView.java`)**
   User memasukkan akun (*default*: `admin` / `123456`). Jika valid, `LoginView` akan ditutup (`dispose()`) dan membuka `InputNilaiView`.
3. **Input & Pengolahan Data (`InputNilaiView.java`)**
   * User mengisi data mahasiswa (NIM, Nama, Nilai Tugas, Nilai UTS, Nilai UAS).
   * Sistem memvalidasi input (tidak boleh kosong, harus berupa angka, rentang `0–100`).
   * Sistem menghitung **Nilai Akhir** secara berbobot dan menentukan **Grade (A–E)** serta **Status Kelulusan** secara otomatis.
   * Data yang valid disimpan ke dalam `ArrayList` statis agar bisa diakses oleh form lain.
4. **Laporan, Pencarian & Rekap (`LaporanNilaiView.java`)**
   * Seluruh data dari `ArrayList` ditampilkan ke dalam komponen `JTable`.
   * Pengguna dapat melakukan **pencarian** berdasarkan NIM/Nama, melihat **statistik kelas** (rata-rata, nilai tertinggi/terendah), menghapus data, kembali ke halaman input, atau melakukan *logout*.

---

## Konsep Dasar Java yang diterapkan

* **ArrayList**: Menyimpan koleksi data nilai mahasiswa secara dinamis selama aplikasi berjalan (*in-memory storage*).
* **if-else**: Digunakan pada logika validasi login, pengecekan input kosong/rentang nilai, serta penentuan huruf grade dan status kelulusan.
* **for` / `for-each**: Digunakan untuk mencari isi `ArrayList` saat menampilkan data ke tabel, melakukan pencarian data, serta menghitung statistik (rata-rata, nilai min/maks).
* **try-catch**: Menangkap error `NumberFormatException` ketika pengguna salah memasukkan huruf pada kolom nilai angka agar aplikasi tidak *crash*.
* **Method**: Memisahkan logika ke dalam method-method spesifik (validasi, hitung grade, refresh tabel, clear form) agar kode mudah dibaca dan dirawat.
* **Konversi Tipe Data (*Parsing*)**: Mengubah input teks dari `JTextField` (`String`) menjadi numerik (`double` / `int`) menggunakan `Double.parseDouble()` atau `Integer.parseInt()`.

---

# Cara Kerja Event pada GUI (Java Swing)

Sederhananya, setiap aksi di aplikasi ini baru berjalan saat pengguna melakukan sesuatu di layar—seperti klik tombol. Konsep ini disebut **Event-Driven Programming**:

* **Respon Tombol (`ActionListener`)**: Setiap kali tombol seperti **Login**, **Simpan/Hitung**, **Reset**, **Hapus**, **Lihat Laporan**, atau **Logout** diklik, aplikasi akan langsung menangkap klik tersebut lalu menjalankan urutan prosesnya: ambil data dari form → cek apakah input sudah benar → hitung/simpan data → perbarui tampilan.
* **Pindah Halaman (Antar-`JFrame`)**: Saat pengguna berpindah menu (misalnya dari halaman Input ke Laporan), aplikasi akan membuka jendela yang dituju (`new LaporanNilaiView().setVisible(true);`) dan otomatis menutup jendela sebelumnya (`this.dispose();`) agar layar tidak penuh tumpukan jendela.
* **Pesan Pop-up (`JOptionPane`)**: Agar pengguna tidak bingung apakah aksinya berhasil atau gagal, aplikasi akan memunculkan kotak pesan singkat—baik untuk memberi tahu kalau ada kolom yang kosong/salah ketik, maupun untuk meminta konfirmasi sebelum menghapus data atau *logout*.

---

## Tim Developer & Collaborators Github

Repository ini dikelola secara kolaboratif menggunakan **Git** dan **GitHub** dengan pembagian modul yang jelas agar setiap anggota tim memiliki tanggung jawab spesifik pada riwayat *commit*:

| Nama Anggota | Username GitHub | Modul / File yang Dikerjakan |
| :--- | :--- | :--- |
| **Muhammad Irsyad Hanafi** | [@rsyadhanafi](https://github.com/rsyadhanafi) | `NilaiKu.java`, `InputNilaiView.java`, `InputNilaiView.form`, `Logo.png` (Core Logic, Input & Validasi) |
| **Naveed Akhdan** | [@akhdan110607](https://github.com/akhdan110607) | `LoginView.java`, `LoginView.form` (Halaman Login & Autentikasi) |
| **Annisa Fitria** | [@xbrssa](https://github.com/xbrssa) | `LaporanNilaiView.java`, `LaporanNilaiView.form` (Tabel Laporan, Pencarian & Statistik) |

## Cara Menjalankan Project ini

1. *Clone* repository ini:
   git clone [https://github.com/rsyadhanafi/NilaiKu.git]
2. Buka **Apache NetBeans IDE 21**.
3. Pilih **File → Open Project...** lalu arahkan ke folder `NilaiKu`.
4. Tekan **`Shift + F11`** (*Clean and Build*), lalu tekan **`F6`** (*Run*) untuk menjalankan aplikasi.
5. Gunakan salah satu akun yang tersedia untuk login:
   * **Username:** `Hanafi` | **Password:** `hanafi123`
   * **Username:** `Akhdan` | **Password:** `akhdan123`
   * **Username:** `Annisa` | **Password:** `annisa123`
   * **Username:** `Admin` | **Password:** `admin321`
