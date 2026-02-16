public class Task5 {

    // Method receiving primitive value
    public static void updateMarks(int marks) {
        marks = 100;   // Attempt to change value
        System.out.println("Inside method: " + marks);
    }

    public static void main(String[] args) {
        int studentMarks = 50;
        updateMarks(studentMarks);
        System.out.println("After method call: " + studentMarks);
    }
}
