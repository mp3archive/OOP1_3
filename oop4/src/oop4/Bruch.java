package oop4;

public class Bruch {

    private int zaehler;
    private int nenner;

    public Bruch() {
        zaehler = 0;
        nenner = 1;
    }

    public Bruch(int zaehler, int nenner) {
        if (nenner == 0) {
            throw new IllegalArgumentException("Nenner darf nicht 0 sein");
        }

        this.zaehler = zaehler;
        this.nenner = nenner;
        kuerzen();
    }

    public void setZaehler(int z) {
        zaehler = z;
        kuerzen();
    }

    public void setNenner(int n) {
        if (n == 0) {
            throw new IllegalArgumentException("Nenner darf nicht 0 sein");
        }

        nenner = n;
        kuerzen();
    }

    public int getZaehler() {
        return zaehler;
    }

    public int getNenner() {
        return nenner;
    }

    @Override
    public String toString() {
        if (nenner < 0) {
            return (-zaehler) + "/" + (-nenner);
        }

        if (nenner == 1) {
            return String.valueOf(zaehler);
        }

        return zaehler + "/" + nenner;
    }

    public Bruch add(Bruch b) {
        int z = zaehler * b.nenner + b.zaehler * nenner;
        int n = nenner * b.nenner;

        return new Bruch(z, n);
    }

    public Bruch sub(Bruch b) {
        int z = zaehler * b.nenner - b.zaehler * nenner;
        int n = nenner * b.nenner;

        return new Bruch(z, n);
    }

    public Bruch mult(Bruch b) {
        int z = zaehler * b.zaehler;
        int n = nenner * b.nenner;

        return new Bruch(z, n);
    }

    public Bruch div(Bruch b) {
        if (b.zaehler == 0) {
            throw new ArithmeticException("Division durch 0 ist nicht erlaubt!");
        }

        int z = zaehler * b.nenner;
        int n = nenner * b.zaehler;

        return new Bruch(z, n);
    }

    private int ggT(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }

        return a;
    }

    private void kuerzen() {
        int teiler = ggT(zaehler, nenner);

        if (teiler != 0) {
            zaehler /= teiler;
            nenner /= teiler;
        }

        if (nenner < 0) {
            zaehler = -zaehler;
            nenner = -nenner;
        }
    }

    public void set(int zaehler, int nenner) {
        if (nenner != 0) {
            this.zaehler = zaehler;
            this.nenner = nenner;
            kuerzen();
        }
    }

    public Bruch kehrwert() {
        if (zaehler == 0) {
            throw new ArithmeticException(
                    "Nenner darf nicht 0 sein"
            );
        }

        return new Bruch(nenner, zaehler);
    }

    public double toDouble() {
        return (double) zaehler / nenner;
    }
}