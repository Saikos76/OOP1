package assignment;

class Order {
    private int orderId;
    private Shopper shopper;
    private Product product;
    private int quantity;

    public Order(int orderId, Shopper shopper, Product product, int quantity) {
        this.orderId = orderId;
        this.shopper = shopper;
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    public String toString() {
        return "Заказ " + orderId + ": " + shopper.getFullName() +
                " покупает " + quantity + " шт. " + product.getName() +
                " = " + getTotalPrice() + " тг";
    }
}