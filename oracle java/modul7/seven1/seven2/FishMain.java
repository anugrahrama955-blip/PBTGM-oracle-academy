public public class FishMain {
    public static Fish nicestFish(Fish firstFish, Fish secondFish) {
        if (firstFish.getFriendliness() >= secondFish.getFriendliness()) {
            return firstFish;
        } else {
            return secondFish;
        }
    }

    public static void main(String[] args) {
        // Ikan 1: Nama - Amber, Jenis - AngelFish, Tingkat Keramahan - 5
        String namaIkan1 = "Amber";
        Fish ikan1 = new Fish("AngelFish", 5);

        // Ikan 2: Nama - James, Jenis - Guppy, Tingkat Keramahan - 3
        String namaIkan2 = "James";
        Fish ikan2 = new Fish("Guppy", 3);

        Fish palingRamah = nicestFish(ikan1, ikan2);
        System.out.println("Ikan paling ramah: " + palingRamah.typeOfFish + " (Friendliness: " + palingRamah.getFriendliness() + ")");
    }
} {
    
}
