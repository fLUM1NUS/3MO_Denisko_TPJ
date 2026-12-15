package species;

import abilities.Swimmable;
import abilities.Walkable;
import base.Bird;

public class Penguin extends Bird implements Swimmable, Walkable {
    private final double maxDepth;

    public Penguin(String name, int age, double weight, double wingspan, double maxDepth) {
        super(name, age, weight, wingspan);
        this.maxDepth = maxDepth;
    }
    @Override
    public void cleanFeather() {

    }
    @Override
    public void eat() {

    }
    @Override
    public void sleep() {

    }
    @Override
    public void swim() {

    }
    @Override
    public void walk() {

    }
    @Override
    public void run() {

    }
    public double getMaxDepth() {
        return maxDepth;
    }

    public void slide(){
        System.out.println("Slide...");
    }


}
