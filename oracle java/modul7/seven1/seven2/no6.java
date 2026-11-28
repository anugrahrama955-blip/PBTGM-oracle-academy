public class no6 {
    public static void main(String[] args) {
        // Ikan 1: Nama - Amber, Jenis - AngelFish, Tingkat Keramahan - 5
        String namaIkan1 = "Amber";
        Fish ikan1 = new Fish("AngelFish", 5);

        // Ikan 2: Nama - James, Jenis - Guppy, Tingkat Keramahan - 3
        String namaIkan2 = "James";
        Fish ikan2 = new Fish("Guppy", 3);

        System.out.println(namaIkan1 + " (" + ikan1.typeOfFish + ") - Friendliness: " + ikan1.getFriendliness());
        System.out.println(namaIkan2 + " (" + ikan2.typeOfFish + ") - Friendliness: " + ikan2.getFriendliness());
    }
}