package oop4;

public class BruchApp {

    public static void main(String[] args) {

        Bruch b1 = new Bruch(7, 5);
        Bruch b2 = new Bruch(-3, 8);
        Bruch b3 = new Bruch(-4, -3);
        Bruch b4 = new Bruch(13, -6);

        System.out.println("b1 = " + b1);
        System.out.println("b2 = " + b2);
        System.out.println("b3 = " + b3);
        System.out.println("b4 = " + b4);

        Bruch b5 = new Bruch(7, 10);
        Bruch b6 = new Bruch(5, 7);

        Bruch ergebnis = b5.mult(b6);

        System.out.println("b5 = " + b5);
        System.out.println("b6 = " + b6);
        System.out.println("b5 * b6 = " + ergebnis);

        System.out.println("b5 + b6 = " + b5.add(b6));
        System.out.println("b5 - b6 = " + b5.sub(b6));
        System.out.println("b5 / b6 = " + b5.div(b6));
    }
}
