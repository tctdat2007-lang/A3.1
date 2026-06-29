public class Car {
    private double speed;
    private double gasolineLevel;
    private String typeName;

    public Car(String typeName) {
        this.typeName = typeName;
        this.speed = 0;
        this.gasolineLevel = 0;
    }

    public void accelerate() {
        if (gasolineLevel > 0) {
            speed = speed + 10;
            gasolineLevel = gasolineLevel - 1;
        }
    }

    public void decelerate(int amount) {
        if (gasolineLevel > 0) {
            if (amount > 0) {
                speed = Math.max(0, speed - amount);
                gasolineLevel = gasolineLevel - 1;
            }
        }
    }

    public double getSpeed() {
        return speed;
    }

    public void fillTank() {
        gasolineLevel = 100;
    }

    public double getGasolineLevel() {
        return gasolineLevel;
    }

    public String getTypeName() {
        return typeName;
    }
}