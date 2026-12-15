public class Main {
    public static void main(String[] args) {
        ClassA classA = new ClassA("Name", 1);


        //classA.age +=1; err
        System.out.println(classA.getAge());
        classA.setAge(2); System.out.println("set age 2");
        System.out.println(classA.getAge());

    }
}