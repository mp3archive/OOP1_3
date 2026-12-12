package oop4;

public class Bottle {

    private double volume;
    private double currentLevel;

    public Bottle(double volume) {
        this.volume = volume;
    }

    public Bottle(double volume, double currentLevel) {
        this.volume = volume;
        this.currentLevel = currentLevel;
    }

    public Bottle(double volume, Bruch level) {
        this.volume = volume;
        setLevel(level);
    }

    public Bottle() {
        volume = 0;
        currentLevel = 0;
    }

    public void setVolume(double v) {
        volume = v;
    }

    public double getVolume() {
        return volume;
    }

    public void setCurrentLevel(double level) {
        this.currentLevel = level;
    }

    public double getCurrentLevel() {
        return currentLevel;
    }

    public void setLevel(Bruch level) {
        double fraction = level.toDouble();

        if (fraction > 1) {
            fraction = 1;
        }

        if (fraction < 0) {
            fraction = 0;
        }

        currentLevel = volume * fraction;
    }

    @Override
    public String toString() {
        return "Die Flasche ist mit " + currentLevel
                + " ml von " + volume + " ml gefüllt.";
    }

    public void fillBottle(double v) {
        currentLevel += v;

        if (currentLevel > volume) {
            currentLevel = volume;
        }
    }

    public void emptyBottle(double v) {
        currentLevel -= v;

        if (currentLevel < 0) {
            currentLevel = 0;
        }
    }
}

