package HomeWork1;

public class Product {
    String id, name;
    double price, discount;

    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }
    
    public double getFinalPrice() {
        double finalPrice = this.price - (this.price * this.discount / 100);
        return finalPrice;
    }
    
    public static void storeInfo() {
        System.out.println("Cua hang FunnyCode - FPT University");
    }
}
