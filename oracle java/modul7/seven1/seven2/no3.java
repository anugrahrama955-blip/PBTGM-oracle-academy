public class no3 {
    // Instance variables (belum diberi nilai karena akan di-set di constructor)
    String typeOfFish;
    int friendliness;

    // No-argument constructor dengan nilai default
    public no3() {
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    // Parameterized constructor untuk mengisi tipe ikan dan tingkat keramahan
    public no3(String t, int f) {
        typeOfFish = t;
        friendliness = f;
    }
}