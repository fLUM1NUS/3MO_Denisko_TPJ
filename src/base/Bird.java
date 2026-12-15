package base;

public abstract class Bird extends Animal {

    protected double wingspan;
    public Bird(String name, int age, double weight, double wingspan) {
        super(name, age, weight);
        this.wingspan = wingspan;
    }
    public abstract void cleanFeather();
}
