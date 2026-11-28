import java.util.Scanner;

public class LuasSegitigaCalculator {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk menerima input dari keyboard
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Program Penghitung Luas Segitiga ===");
        
        // Menerima input alas (b)
        System.out.print("Masukkan panjang alas (b): ");
        double alas = scanner.nextDouble();

        // Menerima input tinggi (h)
        System.out.print("Masukkan tinggi (h): ");
        double tinggi = scanner.nextDouble();

        // Menghitung luas menggunakan rumus A = (1/2) * b * h
        double luas = 0.5 * alas * tinggi;

        // Menampilkan hasil
        System.out.println("----------------------------------------");
        System.out.println("Luas Segitiga (A) adalah: " + luas);

        // Menutup scanner
        scanner.close();
    }
}