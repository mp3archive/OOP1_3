package oop4;

public class BottleApp {

    public static void main(String[] args) {

        Bottle b1 = new Bottle(1000, new Bruch(1, 2));
        System.out.println("Test 1: " + b1);

        Bottle b2 = new Bottle(500, new Bruch(1, 4));
        System.out.println("Test 2: " + b2);

        Bottle b3 = new Bottle(1000, new Bruch(3, 2));
        System.out.println("Test 3: " + b3);

        b1.setLevel(new Bruch(3, 4));
        System.out.println("Test 4: " + b1);

        b1.fillBottle(500);
        System.out.println("Test 5: " + b1);

        b1.emptyBottle(200);
        System.out.println("Test 6: " + b1);
    }
}
