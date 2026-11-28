## 5. Program Seleksi Penerimaan Mountville University

Program ini mengevaluasi empat kriteria penerimaan menggunakan operator logika `&&` (*AND*) dan `||` (*OR*) di dalam struktur percabangan `if/else`. Simpan kode dengan nama **`PenerimaanMountville.java`**.

```java
import java.util.Scanner;

public class PenerimaanMountville {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Membaca data pendaftar
        System.out.print("Apakah Anda valedictorian atau salutatorian? (ya/tidak): ");
        String statusPeringkat = input.next();
        boolean isValOrSal = statusPeringkat.equalsIgnoreCase("ya");

        System.out.print("Masukkan jumlah siswa di sekolah Anda: ");
        int jumlahSiswa = input.nextInt();

        System.out.print("Masukkan nilai GPA Anda (contoh: 3.8): ");
        double gpa = input.nextDouble();

        System.out.print("Masukkan skor SAT Anda: ");
        int skorSAT = input.nextInt();

        // Mengevaluasi keempat kriteria penerimaan
        boolean kriteria1 = isValOrSal && (jumlahSiswa >= 1400);
        boolean kriteria2 = (gpa >= 4.0) && (skorSAT >= 1100);
        boolean kriteria3 = (gpa >= 3.5) && (skorSAT >= 1300);
        boolean kriteria4 = (gpa >= 3.0) && (skorSAT >= 1500);

        // Mahasiswa diterima jika memenuhi salah satu (OR) dari kriteria di atas
        if (kriteria1 || kriteria2 || kriteria3 || kriteria4) {
            System.out.println("\nSelamat! Anda DITERIMA di Mountville University.");
        } else {
            System.out.println("\nMaaf, Anda TIDAK DITERIMA di Mountville University.");
        }

        input.close();
    }
}
```

### Contoh *Output* Program

```text
Apakah Anda valedictorian atau salutatorian? (ya/tidak): tidak
Masukkan jumlah siswa di sekolah Anda: 950
Masukkan nilai GPA Anda (contoh: 3.8): 3.6
Masukkan skor SAT Anda: 1320

Selamat! Anda DITERIMA di Mountville University.
```

> **Logika Percabangan:** Karena mahasiswa cukup memenuhi **salah satu** dari empat syarat tersebut, setiap syarat dikelompokkan terlebih dahulu menggunakan operator `&&` (*AND*), lalu keempatnya digabungkan dengan operator `||` (*OR*).