import java.util.ArrayList;
import java.util.Scanner;

public class GradeCalculator {
    private ArrayList<Student> students = new ArrayList<>();
    
    public void addStudent(Student student) {
        students.add(student);
    }
    
    public double calculateClassAverage() {
        return students.stream()
                .mapToDouble(Student::calculateAverage)
                .average()
                .orElse(0.0);
    }
    
    public void displayAllStudents() {
        for (Student student : students) {
            student.displayGrades();
            System.out.println("Average: " + String.format("%.2f", student.calculateAverage()) + 
                             " - " + (student.hasPassed() ? "PASSED" : "FAILED"));
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        GradeCalculator calculator = new GradeCalculator();
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine();
        
        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter student ID: ");
            String id = scanner.nextLine();
            
            System.out.print("Enter number of grades: ");
            int numGrades = scanner.nextInt();
            
            double[] grades = new double[numGrades];
            for (int j = 0; j < numGrades; j++) {
                System.out.print("Enter grade " + (j + 1) + ": ");
                grades[j] = scanner.nextDouble();
            }
            scanner.nextLine();
            
            calculator.addStudent(new Student(name, id, grades));
        }
        
        System.out.println("\n--- RESULTS ---");
        calculator.displayAllStudents();
        System.out.println("Class Average: " + String.format("%.2f", calculator.calculateClassAverage()));
        
        scanner.close();
    }
}