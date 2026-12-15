public class Car extends Transport implements Washable {

    private final int doors;

    public Car(int wheel, int maxSpeed, int doors) {
        super(wheel, maxSpeed);
        this.doors = doors;
    }

    public int getDoors() {return doors;}

    @Override
    public void move() {
        System.out.println(wheel + " wheels of car with " + doors + "doors are moving. Speed is " + maxSpeed);
    }

    @Override
    public void wash() {
        System.out.println("Car was washed");
    }
}
