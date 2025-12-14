package assignment;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 500000, 5);
        Product p2 = new Product("Smartphone", 300000, 12);

        Shopper s1 = new Shopper("Alihan", "ali@mail.kz");
        Shopper s2 = new Shopper("Aisha", "aisha@mail.kz");

        Order o1 = new Order(1, s1, p1, 1);
        Order o2 = new Order(2, s2, p2, 2);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(o1);
        System.out.println(o2);

        if (o1.getTotalPrice() > o2.getTotalPrice()) {
            System.out.println("order 1 is more expensive");
        } else {
            System.out.println("Order 2 is more expensive or equal");
        }
    }
}