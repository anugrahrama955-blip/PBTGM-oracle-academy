public class o5 {
    // Instance variables (belum diberi nilai karena akan di-set di constructor)
    String typeOfFish;
    int friendliness;

    // No-argument constructor dengan nilai default
    public Fish) {
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    // Parameterized constructor untuk mengisi tipe ikan dan tingkat keramahan
    public Fish(String t, int f) {
        typeOfFish = t;
        friendliness = f;
    }

    // Method untuk mengembalikan tingkat keramahan ikan
    public int getFriendliness() {
        return friendliness;
    }
}