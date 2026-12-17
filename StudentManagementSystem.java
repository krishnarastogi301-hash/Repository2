package StudentManagementSystem;

public class StudentManagementSystem {
    public static void main(String[] args) {
       Student s1 = new Student("Krishna", 55, 19, "CSE", 75);

s1.displayInfo();

System.out.println("Passed: " + s1.isPassed());
System.out.println("Grade: " + s1.getGrade());
    }
}