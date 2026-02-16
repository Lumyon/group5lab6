public class SimpleCalculator {

    // Method that returns value
    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int result = add(13, 20);   // Store returned value
        System.out.println("Sum is: " + result);
    }
}
