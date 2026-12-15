# calculator-project

Dua program Java berbasis terminal: **kalkulator** untuk operasi aritmetika dan **segitiga** untuk mengecek jenis, keliling, dan luas segitiga. Repository ini dibuat untuk latihan version control dengan Git dan GitHub.

## Tujuan

- Berlatih alur Git: clone, add, commit, push, pull, branch, dan pull request.
- Mendokumentasikan proyek supaya orang lain bisa memasang dan menjalankannya tanpa bertanya.
- Memisahkan konfigurasi lokal dari source code lewat `.gitignore`.

## Fitur

**Kalkulator** (`calculator/`)

- Tambah, kurang, kali, bagi, sisa bagi, dan pangkat.
- Pembagian dan sisa bagi dengan nol ditolak dengan pesan error, program tidak berhenti.
- Input bukan angka diminta ulang. Koma desimal (`3,5`) juga diterima.

**Segitiga** (`triangle/`)

- Menentukan jenis segitiga dari sisinya: sama sisi, sama kaki, atau sembarang, plus tanda siku-siku.
- Menghitung keliling dan luas (rumus Heron).
- Menolak sisi nol, sisi negatif, dan tiga sisi yang tidak bisa membentuk segitiga (misalnya 1, 2, 3).

## Tools

- Java (JDK 17 atau lebih baru)
- Git dan GitHub
- Visual Studio Code dan terminal (CMD, PowerShell, atau Terminal)

## Struktur Folder

```
calculator-project/
├── calculator/
│   ├── src/
│   │   ├── Calculator.java        # operasi aritmetika
│   │   └── CalculatorApp.java     # menu interaktif di terminal
│   └── test/
│       └── CalculatorTest.java
├── triangle/
│   ├── src/
│   │   ├── Triangle.java          # validasi sisi, jenis, keliling, luas
│   │   └── TriangleApp.java       # input sisi di terminal
│   └── test/
│       └── TriangleTest.java
├── config/
│   └── app.properties.example     # contoh konfigurasi
├── docs/
│   └── screenshots/               # screenshot hasil pengujian
├── .gitignore
└── README.md
```

## Prasyarat

1. JDK 17 atau lebih baru. Cek dengan:
   ```bash
   java -version
   javac -version
   ```
2. Git. Cek dengan `git --version`.

## Instalasi

```bash
git clone https://github.com/ricndraaa/calculator-project.git
cd calculator-project
```

Semua perintah di bawah dijalankan dari folder `calculator-project`.

## Konfigurasi

Konfigurasi bersifat opsional. Tanpa file konfigurasi, hasil ditampilkan dengan 2 angka di belakang koma.

Untuk mengubahnya, salin file contoh lalu edit nilainya:

```bash
# macOS / Linux / Git Bash
cp config/app.properties.example config/app.properties

# Windows CMD
copy config\app.properties.example config\app.properties
```

| Kunci            | Default | Keterangan                                    |
|------------------|---------|-----------------------------------------------|
| `decimal.places` | `2`     | Jumlah angka di belakang koma pada hasil      |

File `config/app.properties` tercantum di `.gitignore`, jadi tidak ikut ter-commit. Yang disimpan di repository hanya `app.properties.example`. Pola yang sama dipakai untuk `.env`, `*.key`, dan `*.pem` supaya credential tidak pernah masuk ke GitHub.

## Cara Menjalankan

### Kalkulator

```bash
javac -d out/calculator calculator/src/*.java
java -cp out/calculator CalculatorApp
```

Contoh sesi:

```
=== Kalkulator ===
1. Tambah (+)
2. Kurang (-)
3. Kali (*)
4. Bagi (/)
5. Sisa bagi (%)
6. Pangkat (^)
0. Keluar
Pilih menu: 4
Angka pertama: 10
Angka kedua: 4
Hasil: 2.50
```

### Segitiga

```bash
javac -d out/triangle triangle/src/*.java
java -cp out/triangle TriangleApp
```

Contoh sesi:

```
=== Segitiga ===
Sisi a: 5
Sisi b: 5
Sisi c: 8
Jenis      : Sama kaki
Keliling   : 18.00
Luas       : 12.00

Hitung lagi? (y/n): n
Sampai jumpa.
```

Hasil kompilasi masuk ke folder `out/`, yang juga diabaikan oleh `.gitignore`.

## Pengujian

Test ditulis tanpa library tambahan, cukup dikompilasi bersama source code.

```bash
javac -d out/calculator calculator/src/*.java calculator/test/*.java
java -cp out/calculator CalculatorTest

javac -d out/triangle triangle/src/*.java triangle/test/*.java
java -cp out/triangle TriangleTest
```

Hasil pengujian kalkulator:

```
[LULUS] tambah 7 + 5 = 12
[LULUS] kurang 7 - 10 = -3
[LULUS] kali 2.5 * 4 = 10
[LULUS] bagi 9 / 2 = 4.5
[LULUS] sisa bagi 17 % 5 = 2
[LULUS] pangkat 2 ^ 10 = 1024
[LULUS] bagi dengan nol ditolak
[LULUS] sisa bagi dengan nol ditolak

Hasil: 8 lulus, 0 gagal
```

Hasil pengujian segitiga:

```
[LULUS] 3-3-3 sama sisi
[LULUS] 5-5-8 sama kaki
[LULUS] 4-6-7 sembarang
[LULUS] 3-4-5 siku-siku
[LULUS] 0.3-0.4-0.5 siku-siku
[LULUS] 4-6-7 bukan siku-siku
[LULUS] keliling 3-4-5 = 12
[LULUS] luas 3-4-5 = 6
[LULUS] sisi 1-2-3 ditolak
[LULUS] sisi 0 ditolak
[LULUS] sisi negatif ditolak

Hasil: 11 lulus, 0 gagal
```

Jika ada test yang gagal, program keluar dengan kode 1 dan baris yang gagal ditandai `[GAGAL]`.

### Screenshot

Pengujian kalkulator:

![Hasil CalculatorTest di terminal](docs/screenshots/test-kalkulator.png)

Pengujian segitiga:

![Hasil TriangleTest di terminal](docs/screenshots/test-segitiga.png)

## Alur Git di Repository Ini

| Langkah | Perintah | Branch |
|---|---|---|
| Clone repository | `git clone` | `main` |
| Tambah source code | `git add calculator triangle` lalu `git commit` | `main` |
| Buat branch dokumentasi | `git switch -c feature/documentation` | `feature/documentation` |
| Tambah `.gitignore` dan contoh konfigurasi | `git commit` | `feature/documentation` |
| Tambah README | `git commit` | `feature/documentation` |
| Tambah screenshot pengujian | `git commit` | `feature/documentation` |
| Kirim branch ke GitHub | `git push -u origin feature/documentation` | `feature/documentation` |
| Pull request di-merge, lalu sinkronkan lokal | `git switch main` lalu `git pull origin main` | `main` |

Riwayat lengkapnya bisa dilihat dengan `git log --oneline --graph --all`.

## Penulis

[ricndraaa](https://github.com/ricndraaa)
