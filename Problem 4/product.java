public class product {

    static void filterProducts(String category) {
        System.out.println("Searching products in category: " + category);
    }

    static void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Searching products between $" + minPrice + " and $" + maxPrice);
    }

    static void filterProducts(String brand, int choice) {
        System.out.println("Searching products by brand: " + brand);
    }

    static void filterProducts(String category, double minPrice, double maxPrice) {
        System.out.println("Searching " + category + " products between $" + minPrice + " and $" + maxPrice);
    }

    static void filterProducts(String category, double minPrice, double maxPrice, String brand) {
        System.out.println("Searching " + category + " products between $" + minPrice + " and $" + maxPrice + " by " + brand);
    }

    public static void main(String[] args) {

        filterProducts("Electronics");

        filterProducts(100.0, 500.0);

        filterProducts("Apple", 1);

        filterProducts("Fashion", 100.0, 500.0);

        filterProducts("Electronics", 100.0, 500.0, "Apple");
    }
}