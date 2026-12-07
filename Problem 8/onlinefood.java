
class Restaurant {

    double calculateTotalBill(double foodPrice) {
        return foodPrice + (foodPrice * 0.10);
    }

    int estimateDeliveryTime() {
        return 40;
    }
}

class FastFoodRestaurant extends Restaurant {

    @Override
    double calculateTotalBill(double foodPrice) {
        return foodPrice + (foodPrice * 0.15);
    }

    @Override
    int estimateDeliveryTime() {
        return 20;
    }
}

class FineDiningRestaurant extends Restaurant {

    @Override
    int estimateDeliveryTime() {
        return 60;
    }
}

public class onlinefood {

    public static void main(String[] args) {

        Restaurant r1 = new Restaurant();
        Restaurant r2 = new FastFoodRestaurant();
        Restaurant r3 = new FineDiningRestaurant();

        double foodPrice = 1000;

        System.out.println("Normal Restaurant:");
        System.out.println("Total Bill: " + r1.calculateTotalBill(foodPrice));
        System.out.println("Delivery Time: " + r1.estimateDeliveryTime() + " minutes");

        System.out.println("\nFast Food Restaurant:");
        System.out.println("Total Bill: " + r2.calculateTotalBill(foodPrice));
        System.out.println("Delivery Time: " + r2.estimateDeliveryTime() + " minutes");

        System.out.println("\nFine Dining Restaurant:");
        System.out.println("Total Bill: " + r3.calculateTotalBill(foodPrice));
        System.out.println("Delivery Time: " + r3.estimateDeliveryTime() + " minutes");
    }
}
