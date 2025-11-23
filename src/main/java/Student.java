import java.util.Arrays;

public class Student {
    private String name;
    private String studentId;
    private double[] grades;
    
    public Student(String name, String studentId, double[] grades) {
        this.name = name;
        this.studentId = studentId;
        this.grades = grades;
    }
    
    public double calculateAverage() {
        return Arrays.stream(grades).average().orElse(0.0);
    }
    
    public void displayGrades() {
        System.out.println(name + " (" + studentId + ") grades: " + Arrays.toString(grades));
    }
    
    public boolean hasPassed() {
        return calculateAverage() >= 60.0;
    }
    
    public String getName() { return name; }
    public String getStudentId() { return studentId; }
    public double[] getGrades() { return grades; }
}