package HomeWork2;

public class Cat extends Pet {
    public Cat() {
        super();
    }
    
    public Cat(String name, int age, double weight) {
        super(name, age, weight);
    }
    
    @Override
    public String speak() {
        return "Cat is meowing";
    }
    
    public void chaseMouse() {
        System.out.println("Cat is chasing a mouse!");
    }
}
