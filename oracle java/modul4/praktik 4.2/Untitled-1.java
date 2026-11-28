// 1. Kelas Student (Blueprint / Template Objek)
class Student {
    String name;
    String studentId;
    String major;

    // Constructor untuk inisialisasi data student
    public Student(String name, String studentId, String major) {
        this.name = name;
        this.studentId = studentId;
        this.major = major;
    }

    // Method untuk mencetak informasi student
    public void displayInfo() {
        System.out.println("Nama Mahasiswa : " + name);
        System.out.println("Nomor Induk    : " + studentId);
        System.out.println("Jurusan        : " + major);
    }
}

// 2. Driver Class (Kelas utama yang menjalankan program / berisi method main)
public class StudentDriver {
    public static void main(String[] args) {
        // Membuat object Student baru (Instansiasi)
        Student student1 = new Student("Budi Santoso", "202456789", "Teknik Informatika");

        // Mencetak informasi object ke layar
        System.out.println("=== Informasi Data Student ===");
        student1.displayInfo();
    }
}