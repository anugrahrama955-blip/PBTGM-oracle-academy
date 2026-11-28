import java.util.Scanner;

public class SchoolTripTransport {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Kapasitas maksimal satu buah bus
        final int KAPASITAS_BUS = 45;

        System.out.println("=== Program Alokasi Transportasi Perjalanan Sekolah ===");
        
        // Menerima input jumlah orang yang mendaftar
        System.out.print("Masukkan jumlah orang yang mendaftar: ");
        int totalOrang = scanner.nextInt();

        // Menghitung jumlah bus (hanya bus yang terisi penuh menggunakan pembagian integer)
        int jumlahBus = totalOrang / KAPASITAS_BUS;

        // Menghitung sisa orang yang tidak muat di bus menggunakan operator modulo (%)
        int jumlahVan = totalOrang % KAPASITAS_BUS;

        // Menampilkan hasil ke layar
        System.out.println("-----------------------------------------------------");
        System.out.println("Jumlah bus yang diperlukan (terisi penuh) : " + jumlahBus);
        System.out.println("Total orang yang harus naik van           : " + jumlahVan);

        scanner.close();
    }
}