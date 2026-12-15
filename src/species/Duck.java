package species;

import abilities.Flyable;
import abilities.Swimmable;
import abilities.Walkable;
import base.Bird;


public class Duck extends Bird implements Walkable, Flyable, Swimmable {

    private final boolean isMigratory;

    public Duck(String name, int age, double weight, double wingspan, boolean isMigratory) {
        super(name, age, weight, wingspan);
        this.isMigratory = isMigratory;
    }

    @Override
    public void eat() {

    }
    @Override
    public void sleep() {

    }
    @Override
    public void fly() {

    }
    @Override
    public void plane() {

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
    @Override
    public void cleanFeather() {

    }
    public boolean isMigratory() {
        return isMigratory;
    }

    public void krya(){
        System.out.println("Krya");
    }
    public void krya(int count){
        for (int i = 0; i < count; i++) {
            System.out.print("Krya ");
        }
    }

}
