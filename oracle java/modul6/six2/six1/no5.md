## 5. Program Menghitung Rata-Rata Nilai Tes Menggunakan *Array* (`HitungRataRataTes.java`)

Program ini menggunakan `Scanner` untuk membaca 5 nilai tes dari pengguna, menyimpannya ke dalam *array* satu dimensi berukuran 5, lalu menjumlahkan seluruh elemennya untuk menghitung nilai rata-rata. Simpan kode dengan nama **`HitungRataRataTes.java`**.

```java
import java.util.Scanner;

public class HitungRataRataTes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi array untuk menyimpan 5 nilai tes
        double[] nilaiTes = new double[5];
        double total = 0;

        System.out.println("Masukkan 5 nilai tes (skala 0 - 100):");

        // Membaca input pengguna dan menyimpannya ke dalam array
        for (int i = 0; i < nilaiTes.length; i++) {
            System.out.print("Nilai tes ke-" + (i + 1) + ": ");
            nilaiTes[i] = input.nextDouble();
            total += nilaiTes[i];
        }

        // Menghitung rata-rata dari seluruh nilai di dalam array
        double rataRata = total / nilaiTes.length;

        // Menampilkan kembali nilai yang tersimpan beserta rata-ratanya
        System.out.print("\nNilai yang tersimpan di array: ");
        for (int i = 0; i < nilaiTes.length; i++) {
            System.out.print(nilaiTes[i]);
            if (i < nilaiTes.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("\nRata-rata nilai mahasiswa    : " + rataRata);

        input.close();
    }
}
```

### Contoh *Output* Program

```text
Masukkan 5 nilai tes (skala 0 - 100):
Nilai tes ke-1: 85
Nilai tes ke-2: 90
Nilai tes ke-3: 78.5
Nilai tes ke-4: 92
Nilai tes ke-5: 88.5

Nilai yang tersimpan di array: 85.0, 90.0, 78.5, 92.0, 88.5
Rata-rata nilai mahasiswa    : 86.8
```

> **Catatan Teknis:**
> * Tipe data `double[]` digunakan agar *array* tetap mampu menampung nilai pecahan (seperti `78.5`) sekaligus menghindari pembagian bilangan bulat (*integer division*) saat menghitung `total / nilaiTes.length`.
> * Properti `nilaiTes.length` dipakai sebagai batas perulangan agar program tetap fleksibel mengikuti ukuran *array* yang dideklarasikan.