class Box {
    int value;   // one field
}
public class Task6 {
    // Method receives object and modifies it
    public static void modifyBox(Box b) {
        b.value = 200;
    }
    public static void main(String[] args) {
        Box box1 = new Box();
        box1.value = 50;

        modifyBox(box1);

        System.out.println("After method call: " + box1.value);
    }
}
