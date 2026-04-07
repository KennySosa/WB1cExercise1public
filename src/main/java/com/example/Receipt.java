public class Reciept {
    public static void main(String[] args) {

        // 1. Item name and price variables
        String itemName = "ramenNoodle";
        double itemPrice = 1.99;

        // 2. Quantity variable
        int quantity = 3;

        // 3. Build and print the receipt message
        System.out.println("You bought " + quantity + " " + itemName + " for $" + itemPrice);
    }
}