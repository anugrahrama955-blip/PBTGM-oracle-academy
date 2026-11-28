import java.util.Date;

public class Student extends Person {
    private String nim;
    private double gpa;
    private String major;
    private String degreeLevel;
    private int graduationYear;

    public Student(String firstName, String middleName, String lastName, Date dateOfBirth,
                   String nim, String major, String degreeLevel, int graduationYear) {
        super(firstName, middleName, lastName, dateOfBirth);
        this.nim = nim;
        this.major = major;
        this.degreeLevel = degreeLevel;
        this.graduationYear = graduationYear;
        this.gpa = 0.0;
    }

    public String getNim() {
        return nim;
    }

    public double getGpa() {
        return gpa;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String newMajor) {
        this.major = newMajor;
    }

    public String getDegreeLevel() {
        return degreeLevel;
    }

    public void setDegreeLevel(String degreeLevel) {
        this.degreeLevel = degreeLevel;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }

    private double convertGradeToPoint(String grade) {
        if (grade == null) {
            return 0.0;
        }
        switch (grade.trim().toUpperCase()) {
            case "A":  return 4.0;
            case "A-": return 3.67;
            case "B+": return 3.33;
            case "B":  return 3.0;
            case "B-": return 2.67;
            case "C+": return 2.33;
            case "C":  return 2.0;
            case "D":  return 1.0;
            case "F":  return 0.0;
            default:   return 0.0;
        }
    }

    public double calculateGPA(String[] grades) {
        if (grades == null || grades.length == 0) {
            this.gpa = 0.0;
            return this.gpa;
        }
        double totalPoints = 0.0;
        for (String grade : grades) {
            totalPoints += convertGradeToPoint(grade);
        }
        this.gpa = totalPoints / grades.length;
        return this.gpa;
    }
}