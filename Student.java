public class Student {
    int marks;   /* Field */
    // Constructor
    Student(int m) {
        marks = m;
    }
    // Instance method
    public String getGrade() {
        if (marks >= 70)
            return "A";
        else if (marks >= 60)
            return "B";
        else if (marks >= 50)
            return "C";
        else if (marks >= 40)
            return "D";
        else
            return "F";
    }
    public static void main(String[] args) {
        Student s1 = new Student(51);   // Object created
        System.out.println("Grade: " + s1.getGrade());
    }
}
