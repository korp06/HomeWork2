package HomeWork2;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Cho canh", 10, 14.5);
        Cat cat = new Cat("Meo nha", 5, 7.2);
    
        Dog dog2 = new Dog();
        dog2.setName("Cho dai");
        dog2.setAge(9);
        dog2.setWeight(15.3);
    
        Cat cat2 = new Cat();
        cat2.setName("Meo hoang");
        cat2.setAge(6);
        cat2.setWeight(8.4);
        
        System.out.println(dog.speak());
        dog.fetchBall();
        System.out.println(cat.speak());
        cat.chaseMouse();
        System.out.println(dog2.speak());
        dog2.fetchBall();
        System.out.println(cat2.speak());
        cat2.chaseMouse();
    }
}
