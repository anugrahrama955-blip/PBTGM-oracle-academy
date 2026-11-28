public class FishMain {
    public static Fish nicestFish(Fish... fishes) {
        if (fishes == null || fishes.length == 0) {
            return null;
        }

        Fish temp = fishes[0];
        for (int i = 1; i < fishes.length; i++) {
            if (fishes[i].getFriendliness() > temp.getFriendliness()) {
                temp = fishes[i];
            }
        }
        return temp;
    }

    public static void main(String[] args) {
        Fish ikan1 = new Fish("AngelFish", 5);
        Fish ikan2 = new Fish("Guppy", 3);
        Fish ikan3 = new Fish("Goldfish", 4);

        Fish palingRamah2 = nicestFish(ikan1, ikan2);
        System.out.println("Terbaik dari 2 ikan: " + palingRamah2.typeOfFish + " (" + palingRamah2.getFriendliness() + ")");

        Fish palingRamah3 = nicestFish(ikan2, ikan3, ikan1);
        System.out.println("Terbaik dari banyak ikan: " + palingRamah3.typeOfFish + " (" + palingRamah3.getFriendliness() + ")");
    }
}