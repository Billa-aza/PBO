# PERTEMUAN 11 – EXCEPTION HANDLING

## Pemrograman Berorientasi Objek (PBO)

### Deskripsi Praktikum

Pada pertemuan ke-11, praktikum membahas Exception Handling dalam bahasa pemrograman Java. Exception Handling merupakan mekanisme yang digunakan untuk menangani kesalahan saat program dijalankan agar program dapat mengelola kondisi error dengan lebih baik.

Melalui latihan ini, mahasiswa mempelajari penggunaan `try`, `catch`, `finally`, `throw`, `throws`, serta teknik multi-catch untuk menangani berbagai jenis kesalahan dalam program.

---

## Tujuan Pembelajaran

1. Memahami konsep dasar Exception Handling pada Java.
2. Mengetahui fungsi `try`, `catch`, dan `finally`.
3. Mengidentifikasi berbagai jenis Exception dalam Java.
4. Menemukan dan memperbaiki kesalahan pada program.
5. Memahami penggunaan `throw` dan `throws`.
6. Menerapkan multi-catch dan perulangan dalam penanganan Exception.

---

# LATIHAN DAN JAWABAN

## 1. Soal 1 – Tebak Output (try, catch, finally)

### Soal

Perhatikan kode Java yang diberikan. Tentukan output yang muncul pada console dan jelaskan apakah baris B akan tercetak atau tidak.

### Jawaban

Output program:

```text
A
C
D
E
```

### Coding Java

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};

        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");

        } finally {
            System.out.println("D");
        }

        System.out.println("E");
    }
}
```

### Penjelasan

1. Program menampilkan huruf A karena perintah pertama dalam blok try berhasil dijalankan.
2. Program mencoba mengakses indeks array ke-3, padahal array hanya memiliki indeks 0, 1, dan 2.
3. Terjadi `ArrayIndexOutOfBoundsException`, sehingga program langsung berpindah ke blok catch.
4. Huruf C ditampilkan sebagai penanganan kesalahan.
5. Blok finally tetap dijalankan dan menampilkan huruf D.
6. Setelah blok exception selesai, program melanjutkan perintah berikutnya dan menampilkan huruf E.

**Kesimpulan:** Huruf B tidak tercetak karena terjadi Exception sebelum perintah tersebut dijalankan.

---

## 2. Soal 2 – Identifikasi Jenis Exception

### Soal

Identifikasi nama class Exception yang muncul pada setiap potongan kode berikut.

### Jawaban dan Penjelasan

**1. Pembagian dengan angka nol**

```java
int hasil = 15 / 0;
```

Exception: `ArithmeticException`

Penjelasan: Terjadi karena program melakukan operasi pembagian dengan angka nol, yang tidak diperbolehkan dalam operasi pembagian bilangan bulat.

**2. Mengakses variabel bernilai null**

```java
String nama = null;
System.out.println(nama.length());
```

Exception: `NullPointerException`

Penjelasan: Terjadi karena program mencoba memanggil method length() pada variabel nama yang memiliki nilai null.

**3. Konversi String menjadi Integer**

```java
int nilai = Integer.parseInt("sepuluh");
```

Exception: `NumberFormatException`

Penjelasan: Terjadi karena teks "sepuluh" tidak dapat dikonversi menjadi bilangan bertipe Integer.

**4. Mengakses indeks array di luar batas**

```java
int[] data = {1, 2};
System.out.println(data[5]);
```

Exception: `ArrayIndexOutOfBoundsException`

Penjelasan: Terjadi karena program mencoba mengakses indeks ke-5, sedangkan array hanya memiliki indeks 0 dan 1.

### Tabel Hasil Identifikasi

| No. | Kesalahan | Jenis Exception |
|---|---|---|
| 1 | Pembagian dengan nol | ArithmeticException |
| 2 | Mengakses objek null | NullPointerException |
| 3 | Konversi String tidak valid | NumberFormatException |
| 4 | Indeks array di luar batas | ArrayIndexOutOfBoundsException |

---

## 3. Soal 3 – Cari dan Perbaiki Bug (Debugging)

### Soal

Memperbaiki program yang meminta pengguna memasukkan umur berupa angka secara berulang sampai mendapatkan input yang valid.

### Kesalahan pada Program

Terdapat dua kesalahan pada kode awal:

1. Urutan blok catch tidak tepat. `catch (Exception e)` diletakkan sebelum `catch (InputMismatchException e)`. Hal ini menyebabkan blok catch yang lebih spesifik tidak dapat digunakan karena Exception merupakan superclass dari InputMismatchException.
2. Tidak terdapat perintah untuk membersihkan input yang salah. Akibatnya, Scanner dapat membaca kembali input yang tidak valid dan menyebabkan perulangan error terus-menerus.

### Coding Java (Perbaikan)

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                sc.nextLine();
            }
        }

        sc.close();
    }
}
```

### Contoh Output

```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

### Penjelasan

1. `Scanner` digunakan untuk menerima input dari pengguna.
2. `while (true)` membuat program terus berjalan sampai input berhasil.
3. `try` digunakan untuk menjalankan proses input umur.
4. `catch (InputMismatchException e)` menangani kesalahan ketika pengguna memasukkan data selain angka.
5. `sc.nextLine()` digunakan untuk membersihkan input yang salah.
6. `catch (Exception e)` menangani jenis kesalahan lainnya.
7. `break` digunakan untuk menghentikan perulangan ketika input berhasil.
8. `sc.close()` digunakan untuk menutup Scanner setelah proses selesai.

**Kesimpulan:** Dengan memperbaiki urutan catch dan menambahkan pembersihan input, program dapat menerima input berulang sampai mendapatkan data yang valid.

---

## 4. Soal 4 – Penggunaan throw dan throws

### Soal

Membuat method `tarikSaldo()` yang dapat melakukan pengecekan jumlah penarikan. Program harus menampilkan pesan kesalahan apabila jumlah penarikan tidak valid atau saldo tidak mencukupi.

### Coding Java

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {

        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}
```

### Contoh Output

```text
Terjadi kesalahan: Saldo tidak mencukupi
```

### Penjelasan

1. Method `tarikSaldo()` menerima dua parameter, yaitu saldo dan jumlah penarikan.
2. `throws Exception` digunakan untuk mendeklarasikan bahwa method dapat menghasilkan Exception.
3. `throw new Exception()` digunakan untuk melempar Exception ketika kondisi tertentu terpenuhi.
4. Kondisi pertama memeriksa apakah jumlah penarikan kurang dari atau sama dengan nol.
5. Kondisi kedua memeriksa apakah jumlah penarikan melebihi saldo.
6. Jika kedua kondisi tersebut tidak terpenuhi, penarikan berhasil dilakukan.
7. Blok try-catch digunakan untuk menangani kesalahan yang terjadi.
8. `e.getMessage()` digunakan untuk menampilkan pesan kesalahan dari Exception.

**Kesimpulan:** `throw` digunakan untuk melempar Exception secara langsung, sedangkan `throws` digunakan untuk mendeklarasikan kemungkinan Exception pada method.

---

## 5. Soal 5 – Praktik Ngoding (Multi-catch + Loop + finally)

### Soal

Membuat program Java untuk melakukan pembagian dua bilangan bulat menggunakan Scanner. Program harus menangani kesalahan input, pembagian dengan nol, melakukan perulangan sampai berhasil, dan menampilkan pesan pada setiap proses pengecekan.

### Coding Java

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan pertama (a): ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan kedua (b): ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException | ArithmeticException e) {

                if (e instanceof InputMismatchException) {
                    System.out.println("Error: Input harus berupa angka!");
                    sc.nextLine();

                } else if (e instanceof ArithmeticException) {
                    System.out.println("Error: Bilangan tidak boleh dibagi dengan 0!");
                }

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

### Contoh Output 1 – Pembagian Berhasil

```text
Masukkan bilangan pertama (a): 20
Masukkan bilangan kedua (b): 5
Hasil pembagian: 4
--- Proses pengecekan selesai ---
```

### Contoh Output 2 – Pembagian dengan Nol

```text
Masukkan bilangan pertama (a): 20
Masukkan bilangan kedua (b): 0
Error: Bilangan tidak boleh dibagi dengan 0!
--- Proses pengecekan selesai ---
Masukkan bilangan pertama (a): 20
Masukkan bilangan kedua (b): 4
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

### Contoh Output 3 – Input Bukan Angka

```text
Masukkan bilangan pertama (a): abc
Error: Input harus berupa angka!
--- Proses pengecekan selesai ---
Masukkan bilangan pertama (a): 20
Masukkan bilangan kedua (b): 4
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

### Penjelasan

1. `Scanner` digunakan untuk menerima input dua bilangan dari pengguna.
2. `while (true)` membuat program terus melakukan perulangan sampai proses pembagian berhasil.
3. `try` digunakan untuk menjalankan proses input dan pembagian.
4. `InputMismatchException` digunakan untuk menangani kesalahan ketika pengguna memasukkan input selain angka.
5. `ArithmeticException` digunakan untuk menangani kesalahan pembagian dengan nol.
6. Multi-catch digunakan untuk menangani kedua jenis Exception dalam satu blok catch.
7. `instanceof` digunakan untuk membedakan jenis Exception yang terjadi.
8. `sc.nextLine()` digunakan untuk membersihkan input yang tidak valid.
9. `finally` digunakan untuk menampilkan pesan bahwa proses pengecekan telah selesai pada setiap percobaan.
10. `break` digunakan untuk menghentikan perulangan ketika pembagian berhasil.

**Kesimpulan:** Program berhasil menerapkan multi-catch, perulangan, dan finally untuk menangani kesalahan input maupun pembagian dengan nol.

---

# KESIMPULAN PRAKTIKUM

Berdasarkan latihan Pertemuan 11, dapat disimpulkan bahwa Exception Handling merupakan bagian penting dalam pemrograman Java. Dengan adanya mekanisme penanganan Exception, program dapat mengelola kesalahan yang terjadi selama proses eksekusi tanpa langsung menghentikan keseluruhan proses secara tidak terkendali.

Pada praktikum ini, telah dipelajari penggunaan `try`, `catch`, dan `finally`, identifikasi jenis Exception, perbaikan kesalahan program melalui debugging, penggunaan `throw` dan `throws`, serta penerapan multi-catch dengan perulangan.

Penerapan Exception Handling membantu menghasilkan program yang lebih terstruktur, mudah dipahami, dan mampu menangani berbagai kondisi kesalahan dengan lebih baik.

---