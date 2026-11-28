public class no3 {
    public static void main(String[] args) {
        // Membuat instance pertama menggunakan default constructor Animal()
        Animal animal1 = new Animal();

        // Membuat instance kedua menggunakan parameterized constructor Animal(int w, int h, int s)
        Animal animal2 = new Animal(100, 6, 15);

        // Mencetak kecepatan masing-masing objek menggunakan method getSpeed()
        System.out.println("Animal #1 memiliki kecepatan " + animal1.getSpeed() + ".");
        System.out.println("Animal #2 memiliki kecepatan " + animal2.getSpeed() + ".");
    }
}