# KALKULATOR-SEDERHANA
# Java Console Calculator 

Aplikasi kalkulator sederhana berbasis Java yang dijalankan melalui terminal (console). Program ini menyediakan beberapa operasi matematika dan fitur tambahan melalui menu interaktif. Cocok untuk pemula yang ingin belajar fundamental Java, Tugas Dasar Pemrograman Java, dan latihan membuat aplikasi berbasis console.

Proyek ini dibuat sebagai bagian dari proses pembelajaran fundamental Java, dengan menerapkan konsep dasar seperti methods, conditional statements, looping, arrays, ArrayList, recursion, dan variable arguments (varargs).

## Application Preview

### Main Menu
![Main Menu](assets/menu.png)

### Riwayat Operasi
![History](assets/riwayat.png)

## Features

Aplikasi ini memiliki beberapa fitur utama:

| Menu | Fitur | Deskripsi |
|---|---|---|
| 1 | Penjumlahan | Melakukan operasi penjumlahan dua bilangan. |
| 2 | Pengurangan| Melakukan operasi pengurangan dua bilangan. |
| 3 | Perkalian | Melakukan operasi perkalian dua bilangan. |
| 4 | Pembagian| Melakukan operasi pembagian dengan validasi pembagian nol. |
| 5 | Odd / Even Checker | Memeriksa apakah suatu bilangan termasuk ganjil atau genap. |
| 6 | Factorial | Menghitung nilai faktorial menggunakan rekursi. |
| 7 | Variable Arguments | Menjumlahkan sejumlah bilangan menggunakan parameter varargs. |
| 8 | Calculation History | Menampilkan riwayat operasi yang telah dilakukan. |
| 0 | Exit | Mengakhiri program. |

## Technologies

- **Programming Language:** Java
- **Java Utilities:** Scanner
- **Java Collections Framework:** ArrayList
- **Execution Environment:** Java Console / Terminal

## Java Concepts Implemented

Beberapa konsep fundamental Java yang diterapkan dalam proyek ini:

### 1. Variables & Data Types
Penggunaan beberapa tipe data Java:
- `int` untuk bilangan bulat.
- `double` untuk bilangan desimal.
- `long` untuk hasil perhitungan faktorial.
- `String` untuk menyimpan data teks.

### 2. Conditional Statements
Menggunakan percabangan untuk mengatur alur program:
- `if-else` untuk validasi pembagian dan faktorial.
- `switch-case` untuk menentukan operasi berdasarkan pilihan menu.
- `Ternary Operator` untuk menentukan bilangan ganjil atau genap.

### 3. Looping
Menggunakan perulangan untuk menjalankan proses berulang:
- `do-while` untuk menampilkan menu hingga pengguna memilih keluar.
- `for` untuk membaca input array dan menampilkan riwayat.
- `foreach` untuk mengakses setiap elemen array dalam proses penjumlahan.

### 4. Methods
Membagi fungsi program menjadi beberapa method agar kode lebih terstruktur dan mudah dikelola.

Contoh:
- `tambah()`
- `kurang()`
- `kali()`
- `faktorial()`
- `jumlahkan()`
- `catat()`
- `tampilkanMenu()`
- `tampilkanRiwayat()`

### 5. Array
Menggunakan array bertipe `int[]` untuk menampung sejumlah bilangan yang dimasukkan pengguna sebelum dijumlahkan.

### 6. ArrayList
Menggunakan `ArrayList<String>` untuk menyimpan riwayat operasi selama program berjalan.

Riwayat dapat ditampilkan kembali melalui menu Calculation History.

### 7. Recursion
Menerapkan konsep rekursi pada method `faktorial()`.

Method memanggil dirinya sendiri hingga mencapai kondisi dasar (base case).

Contoh:

```java
5! = 5 × 4 × 3 × 2 × 1
5! = 120
```

Perhitungan dibatasi pada angka 0 sampai 20 untuk menjaga agar hasilnya tetap berada dalam kapasitas tipe data `long`.

### 8. Variable Arguments (Varargs)
Menggunakan parameter `int... angka` pada method `jumlahkan()`.

Konsep varargs memungkinkan sebuah method menerima sejumlah argumen dengan jumlah yang fleksibel.

Contoh pemanggilan:

```java
jumlahkan(10, 20, 30);
```

### 9. Input Handling
Menggunakan `Scanner` untuk membaca pilihan menu dan data numerik yang dimasukkan pengguna melalui terminal.

## Project Structure

```text
KalkulatorMenu/
│
├── src/
│   └── KalkulatorMenu.java
│
└── README.md
```

## Requirements

Sebelum menjalankan aplikasi, pastikan perangkat telah memiliki:

- Java Development Kit (JDK).
- Java Compiler (`javac`).
- Terminal atau Command Prompt.

IDE yang dapat digunakan:
- IntelliJ IDEA
- Visual Studio Code
- Eclipse

## How to Run

**1. Clone repository**

```bash
git clone https://github.com/gregoriusgado/KalkulatorMenu.git
```

**2. Masuk ke direktori proyek**

```bash
cd KalkulatorMenu
```

**3. Compile program**

```bash
javac -d out src/KalkulatorMenu.java
```

**4. Jalankan aplikasi**

```bash
java -cp out KalkulatorMenu
```

## Application Preview

Contoh tampilan menu aplikasi:

```text
=== KALKULATOR MENU ===
1. Tambah
2. Kurang
3. Kali
4. Bagi
5. Cek ganjil/genap
6. Faktorial
7. Variable arguments
8. Lihat riwayat
0. Keluar

Masukkan pilihan :
```

## Notes

- Aplikasi berjalan melalui terminal tanpa antarmuka grafis (GUI).
- Riwayat operasi disimpan menggunakan ArrayList.
- Data riwayat hanya tersedia selama program berjalan.
- Pembagian dengan nol dicegah melalui validasi.
- Faktorial menerima input dari 0 sampai 20.
- Program belum menerapkan validasi untuk input non-numerik.

## Learning Objectives

Tujuan pengembangan proyek ini adalah memahami dan mempraktikkan fundamental Java melalui pembuatan aplikasi sederhana yang memiliki interaksi dengan pengguna.

Proyek ini menjadi salah satu tahap awal dalam mempelajari Java sebelum melanjutkan ke konsep Object-Oriented Programming (OOP), pengelolaan database, dan pengembangan aplikasi backend.

---

**Author:** Gregorius Albertus Setu Gado

**Project Type:** Beginner Project

**Category:** Java Console Application

**Programming Language:** Java
