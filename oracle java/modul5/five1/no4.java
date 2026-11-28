## 4. Program Menghitung Berat Badan di Planet Lain

Program ini menggunakan `Scanner` untuk membaca berat di Bumi dan pilihan menu planet, lalu memakai percabangan `switch` untuk menentukan faktor konversi gravitasinya. Simpan kode dengan nama **`BeratPlanet.java`**.

```java
import java.util.Scanner;

public class BeratPlanet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Meminta input berat pengguna di Bumi
        System.out.print("Masukkan berat Anda di Bumi (lbs): ");
        double beratBumi = input.nextDouble();

        // Menampilkan menu pilihan planet
        System.out.println("\nPilih planet di tata surya:");
        System.out.println("1. Merkurius");
        System.out.println("2. Venus");
        System.out.println("3. Mars");
        System.out.println("4. Jupiter");
        System.out.println("5. Saturnus");
        System.out.println("6. Uranus");
        System.out.println("7. Neptunus");
        System.out.print("Masukkan pilihan (1-7): ");
        int pilihan = input.nextInt();

        String namaPlanet = "";
        double faktorKonversi = 0;
        boolean pilihanValid = true;

        // Menentukan faktor konversi berdasarkan pilihan menu
        switch (pilihan) {
            case 1:
                namaPlanet = "Merkurius";
                faktorKonversi = 0.38;
                break;
            case 2:
                namaPlanet = "Venus";
                faktorKonversi = 0.91;
                break;
            case 3:
                namaPlanet = "Mars";
                faktorKonversi = 0.38;
                break;
            case 4:
                namaPlanet = "Jupiter";
                faktorKonversi = 2.36;
                break;
            case 5:
                namaPlanet = "Saturnus";
                faktorKonversi = 0.92;
                break;
            case 6:
                namaPlanet = "Uranus";
                faktorKonversi = 0.89;
                break;
            case 7:
                namaPlanet = "Neptunus";
                faktorKonversi = 1.13;
                break;
            default:
                System.out.println("Error: Pilihan menu tidak valid!");
                pilihanValid = false;
        }

        // Menghitung dan mencetak hasil sesuai format
        if (pilihanValid) {
            double beratPlanet = beratBumi * faktorKonversi;
            System.out.println("Your weight on " + namaPlanet + " is " + beratPlanet + " lbs.");
        }

        input.close();
    }
}
```

### Contoh *Output* Program

```text
Masukkan berat Anda di Bumi (lbs): 145

Pilih planet di tata surya:
1. Merkurius
2. Venus
3. Mars
4. Jupiter
5. Saturnus
6. Uranus
7. Neptunus
Masukkan pilihan (1-7): 3
Your weight on Mars is 55.1 lbs.
```

> **Catatan:** Di dalam kode Java, penulisan bilangan desimal wajib menggunakan tanda titik (`.` seperti `0.38`), bukan tanda koma (`,`).