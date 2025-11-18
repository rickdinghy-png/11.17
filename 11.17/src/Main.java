import java.util.Scanner;
public class Main {
    private static final String[] MENU_ITEMS = {"burger", "pizza", "pasta", "salad", "drink"};
    private static final double[] MENU_PRICES = {99999.99, 99.99, 9.99, 95.99, 0.99};
    private static int[] itemQuantities = new int[5];
    private static double totalCost = 0.0;
    private static int[] numbers = new int[5];
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("HI");
        System.out.println("1. online order");
        System.out.println("2. largest number");
        System.out.print("choose 1 or 2: ");
        int choice = scanner.nextInt();
        switch(choice) {
            case 1:
                runOnlineOrderSystem(scanner);
                break;
            case 2:
                runLargestNumberFinder(scanner);
                break;
            default:
                System.out.println("invalid choice");
        }
        scanner.close();
    }
    public static void runOnlineOrderSystem(Scanner scanner) {
        System.out.println("\nonline order");
        displayMenu();
        for(int i = 0; i < MENU_ITEMS.length; i++) {
            System.out.print("how many" + MENU_ITEMS[i] + " (0 if none): ");
            itemQuantities[i] = scanner.nextInt();
        }
        calculateTotalCost();
        printReceipt();
    }
    public static void displayMenu() {
        System.out.println("\n menu");
        System.out.println("No.  name    price");
        System.out.println("。。。。。。。。。。。。。。。");
        for(int i = 0; i < MENU_ITEMS.length; i++) {
            System.out.printf("%-9d %-11s $%.2f\n", (i+1), MENU_ITEMS[i], MENU_PRICES[i]);
        }
        System.out.println("。。。。。。。。。。。。。。。\n");
    }
    public static void calculateTotalCost() {
        totalCost = 0.0;
        for(int i = 0; i < MENU_ITEMS.length; i++) {
            totalCost += itemQuantities[i] * MENU_PRICES[i];
        }}
    public static void printReceipt() {
        System.out.println("\nreceipt");
        System.out.println("ttem name  price total");
        System.out.println("。。。。。。。。。。。。。。。");

        for(int i = 0; i < MENU_ITEMS.length; i++) {
            if(itemQuantities[i] > 0) {
                double itemTotal = itemQuantities[i] * MENU_PRICES[i];
                System.out.printf("%-11s %-4d $%-5.2f $%.2f\n",
                        MENU_ITEMS[i], itemQuantities[i], MENU_PRICES[i], itemTotal);
            }}
        System.out.println("。。。。。。。。。。。。。。。");
        System.out.printf("cost: $%.2f\n", totalCost);
        System.out.println("thanks!\n");
    }
    public static void runLargestNumberFinder(Scanner scanner) {
        System.out.println("\nLARGEST NUMBER");
        getNumbers(scanner);
        int largest = findLargest(numbers);
        printLargestNumber(largest);
    }
    public static void getNumbers(Scanner scanner) {
        System.out.println("5 numbers:");
        for(int i = 0; i < 5; i++) {
            System.out.print("enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }}
    public static int findLargest(int[] numbers) {
        int largest = numbers[0];
        for(int i = 1; i < numbers.length; i++) {
            if(numbers[i] > largest) {
                largest = numbers[i];
            }}
        return largest;
    }
    public static void printLargestNumber(int largest) {
        System.out.println("\n=== RESULTS ===");
        System.out.print("Input numbers: ");
        for(int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if(i < numbers.length - 1) {
                System.out.print(", ");
            }}
        System.out.println("\nLargest number: " + largest);
    }}