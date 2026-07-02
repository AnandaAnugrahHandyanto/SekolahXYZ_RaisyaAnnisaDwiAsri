# 🎓 Aplikasi Data Siswa

![Java](https://img.shields.io/badge/Java-26-orange)
![NetBeans](https://img.shields.io/badge/IDE-Apache%20NetBeans-blue)
![MariaDB](https://img.shields.io/badge/Database-MariaDB-blue)
![MVC](https://img.shields.io/badge/Architecture-MVC-success)
![JDBC](https://img.shields.io/badge/JDBC-Enabled-green)

Aplikasi desktop berbasis **Java Swing** yang dibuat sebagai **Ujian Akhir Semester (UAS)** Mata Kuliah **Pemrograman Berorientasi Objek (Java II)**.

Project ini mengimplementasikan konsep **MVC (Model-View-Controller)** dan menggunakan **JDBC** untuk menghubungkan aplikasi dengan database **MariaDB/MySQL**.

---

# 📋 Informasi Project

| Keterangan   | Nilai                          |
| ------------ | ------------------------------ |
| Nama Project | SekolahXYZ_RaisyaAnnisaDwiAsri |
| Bahasa       | Java                           |
| GUI          | Java Swing                     |
| IDE          | Apache NetBeans                |
| Database     | MariaDB / MySQL                |
| Koneksi      | JDBC                           |
| Arsitektur   | MVC (Model View Controller)    |

---

# ✨ Fitur

- ✅ Menyimpan Data Siswa
- ✅ Mencari Data berdasarkan NIS
- ✅ Mengubah Data Siswa
- ✅ Menghapus Data Siswa
- ✅ Validasi Input
- ✅ Validasi NIS hanya angka
- ✅ Validasi Email
- ✅ Validasi Nomor HP
- ✅ Konfirmasi Hapus Data
- ✅ Koneksi Database menggunakan JDBC

---

# 📂 Struktur Project

```text
SekolahXYZ_RaisyaAnnisaDwiAsri
│
├── database/
│   └── db_siswa.sql
│
├── docs/
│   ├── Data.png
│   ├── Database.png
│   ├── Edit.png
│   ├── Form.png
│   ├── Hapus.png
│   ├── Project.png
│   └── Simpan.png
│
├── src/
│   ├── Controller/
│   ├── Koneksi/
│   ├── Model/
│   ├── View/
│   └── main/
│
├── README.md
├── build.xml
└── manifest.mf
```

---

# 🛠 Teknologi

- Java 26
- Apache NetBeans
- Java Swing
- MariaDB
- JDBC
- MVC Architecture

---

# 🚀 Instalasi

## 1. Clone Repository

```bash
git clone https://github.com/AnandaAnugrahHandyanto/SekolahXYZ_RaisyaAnnisaDwiAsri.git
```

Masuk ke folder project

```bash
cd SekolahXYZ_RaisyaAnnisaDwiAsri
```

---

## 2. Import Database

Buat database

```sql
CREATE DATABASE db_siswa;
```

Import file

```
database/db_siswa.sql
```

Menggunakan:

- phpMyAdmin
- MariaDB
- MySQL

---

## 3. Konfigurasi Database

Buka file

```
src/Koneksi/KoneksiDatabase.java
```

Sesuaikan konfigurasi berikut:

```java
String url = "jdbc:mysql://localhost:3306/db_siswa";
String user = "dbuser";
String password = "********";
```

Apabila menggunakan konfigurasi database yang berbeda, ubah username dan password sesuai server masing-masing.

---

## 4. Jalankan Project

Buka project menggunakan **Apache NetBeans** kemudian pilih

```
Run Project
```

atau tekan

```
F6
```

---

# 🖼 Screenshot

## Struktur Project

![Project](docs/Project.png)

---

## Tampilan Form

![Form](docs/Form.png)

---

## Database

![Database](docs/Database.png)

---

## Simpan Data

![Simpan](docs/Simpan.png)

---

## Cari Data

![Data](docs/Data.png)

---

## Edit Data

![Edit](docs/Edit.png)

---

## Hapus Data

![Hapus](docs/Hapus.png)

---

# 📌 Hasil Pengujian

| Fitur            | Status      |
| ---------------- | ----------- |
| Koneksi Database | ✅ Berhasil |
| Simpan Data      | ✅ Berhasil |
| Cari Data        | ✅ Berhasil |
| Edit Data        | ✅ Berhasil |
| Hapus Data       | ✅ Berhasil |
| Validasi Input   | ✅ Berhasil |
| MVC              | ✅ Berhasil |
| JDBC             | ✅ Berhasil |

---

## 👨‍💻 Author

**Ananda Anugrah Handyanto**

GitHub: <https://github.com/AnandaAnugrahHandyanto>

---

# 📄 Lisensi

Project ini dibuat untuk keperluan akademik sebagai tugas **Ujian Akhir Semester (UAS) Pemrograman Berorientasi Objek (Java II)**.
