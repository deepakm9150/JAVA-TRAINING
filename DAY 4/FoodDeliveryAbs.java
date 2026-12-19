
abstract class Delivery {

    String customerName = "Deepak";
    String food = "Chicken Biriyani";
    double price = 150;

    // Concrete method
    void orderDetails() {
        System.out.println("Customer: " + customerName);
        System.out.println("Food: " + food);
        System.out.println("Price: " + price);
    }

    // Abstract method
    abstract void deliverFood();
}

// Child class 1
class SwiggyDelivery extends Delivery {

    @Override
    void deliverFood() {
        System.out.println("Swiggy delivery assigned");
        System.out.println("Your food is on the way!");
    }
}

// Child class 2
class ZomatoDelivery extends Delivery {

    @Override
    void deliverFood() {
        System.out.println("Zomato delivery assigned");
        System.out.println("Your order will arrive soon!");
    }
}

// Main class
class FoodDeliveryAbs {

    public static void main(String[] args) {

        Delivery d;

        System.out.println("----- SWIGGY ORDER -----");

        d = new SwiggyDelivery();
        d.orderDetails();
        d.deliverFood();

        System.out.println();

        System.out.println("----- ZOMATO ORDER -----");

        d = new ZomatoDelivery();
        d.orderDetails();
        d.deliverFood();
    }
}
