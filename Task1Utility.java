public class Task1Utility {

    // Static method
    public static int square(int number) {
        return number * number;
    }

    public static void main(String[] args) {
        int result = square(7);   /*Calling static method */
        System.out.println("Square is: " + result);
    }
}
