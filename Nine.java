class Order {

    private double price = 1000; 
    public void applyDiscount(double percent) throws Exception {

        if (percent > 50) {
            throw new Exception("Discount cannot exceed 50%");
        }

        double discountAmount = price * percent / 100;
        price -= discountAmount;

        System.out.println("Discount Applied!");
        System.out.println("Final Price: " + price);
    }

    public double getPrice() {
        return price;
    }
}

public class Nine {

    public static void main(String[] args) {

        Order order = new Order();

        try {
            order.applyDiscount(30); 
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}