package pr5_sorting;

public class Student implements Comparable<Student> {
    private String iDNumber;
    private double gpa;

    public Student(String iDNumber, double gpa) {
        this.iDNumber = iDNumber;
        this.gpa = gpa;
    }

    public String getIDNumber() { return iDNumber; }
    public double getGPA() { return gpa; }

    @Override
    public int compareTo(Student other) {
        return this.iDNumber.compareTo(other.iDNumber);
    }

    @Override
    public String toString() {
        return "Student{id=" + iDNumber + ", gpa=" + gpa + '}';
    }
}
