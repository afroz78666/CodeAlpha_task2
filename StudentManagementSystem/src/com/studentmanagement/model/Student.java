package com.studentmanagement.model;

import com.studentmanagement.service.GradeCalculator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Student Model Class
 * 
 * Represents a student entity with personal information and academic performance.
 * This class demonstrates ENCAPSULATION by keeping all fields private and providing
 * controlled access through getters/setters.
 * 
 * Design Decisions:
 * - Uses HashMap for subject marks (flexible, allows dynamic subjects)
 * - Implements Comparable for ranking functionality
 * - Auto-calculates academic metrics when marks change
 * 
 * @author Senior Java Engineer
 * @version 1.0
 */
public class Student implements Comparable<Student> {
    
    // Private fields demonstrate ENCAPSULATION
    private String studentId;
    private String name;
    private String email;
    private int age;
    
    // HashMap allows dynamic subject addition without fixed array size
    private Map<String, Double> subjectMarks;
    
    // Calculated fields - automatically updated when marks change
    private double totalMarks;
    private double percentage;
    private String grade;
    private double gpa;
    
    /**
     * Default Constructor
     * Initializes the subjectMarks HashMap
     */
    public Student() {
        this.subjectMarks = new HashMap<>();
    }
    
    /**
     * Parameterized Constructor
     * 
     * @param studentId Unique identifier for the student
     * @param name Student's full name
     * @param email Student's email address
     * @param age Student's age
     */
    public Student(String studentId, String name, String email, int age) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.age = age;
        this.subjectMarks = new HashMap<>();
    }
    
    /**
     * Adds or updates a subject mark
     * Automatically recalculates all academic metrics
     * 
     * @param subject Subject name
     * @param marks Marks obtained (0-100)
     */
    public void addSubjectMark(String subject, double marks) {
        // Validation: Ensure marks are in valid range
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
        this.subjectMarks.put(subject, marks);
        // Trigger auto-calculation whenever marks change
        calculateResults();
    }
    
    /**
     * Removes a subject and its marks
     * Automatically recalculates metrics
     * 
     * @param subject Subject name to remove
     */
    public void removeSubject(String subject) {
        this.subjectMarks.remove(subject);
        calculateResults();
    }
    
    /**
     * Core business logic: Calculate all academic metrics
     * 
     * This method demonstrates the Single Responsibility Principle by
     * delegating grade/GPA calculation to GradeCalculator utility class
     */
    public void calculateResults() {
        if (subjectMarks.isEmpty()) {
            this.totalMarks = 0;
            this.percentage = 0;
            this.grade = "N/A";
            this.gpa = 0.0;
            return;
        }
        
        // Calculate total marks by summing all subject marks
        this.totalMarks = subjectMarks.values().stream()
                                     .mapToDouble(Double::doubleValue)
                                     .sum();
        
        // Calculate percentage based on number of subjects
        int subjectCount = subjectMarks.size();
        this.percentage = GradeCalculator.calculatePercentage(totalMarks, subjectCount);
        
        // Delegate grade and GPA calculation to utility class
        this.grade = GradeCalculator.calculateGrade(percentage);
        this.gpa = GradeCalculator.calculateGPA(percentage);
    }
    
    /**
     * Implements Comparable interface for ranking students by GPA
     * Higher GPA comes first (descending order)
     * 
     * @param other Another student to compare with
     * @return Negative if this student ranks higher, positive if lower
     */
    @Override
    public int compareTo(Student other) {
        // Descending order: Higher GPA first
        return Double.compare(other.gpa, this.gpa);
    }
    
    /**
     * Provides formatted string representation of student
     * Useful for displaying in CLI
     * 
     * @return Formatted student information
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔════════════════════════════════════════════════════════╗\n");
        sb.append(String.format("  Student ID    : %s\n", studentId));
        sb.append(String.format("  Name          : %s\n", name));
        sb.append(String.format("  Email         : %s\n", email));
        sb.append(String.format("  Age           : %d\n", age));
        sb.append("├────────────────────────────────────────────────────────┤\n");
        sb.append("  📚 SUBJECT MARKS:\n");
        
        if (!subjectMarks.isEmpty()) {
            subjectMarks.forEach((subject, marks) -> 
                sb.append(String.format("     %-20s : %.2f/100\n", subject, marks))
            );
        } else {
            sb.append("     No subjects added yet\n");
        }
        
        sb.append("├────────────────────────────────────────────────────────┤\n");
        sb.append(String.format("  📊 Total Marks  : %.2f / %.2f\n", totalMarks, subjectMarks.size() * 100.0));
        sb.append(String.format("  📈 Percentage   : %.2f%%\n", percentage));
        sb.append(String.format("  🎓 Grade        : %s\n", grade));
        sb.append(String.format("  ⭐ GPA          : %.2f / 4.0\n", gpa));
        sb.append("╚════════════════════════════════════════════════════════╝\n");
        
        return sb.toString();
    }
    
    /**
     * Returns a compact, single-line representation for list displays
     * 
     * @return Compact student information
     */
    public String toCompactString() {
        return String.format("%-10s | %-20s | %6.2f%% | %-3s | %.2f GPA", 
                            studentId, name, percentage, grade, gpa);
    }
    
    // ==================== GETTERS AND SETTERS ====================
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public Map<String, Double> getSubjectMarks() {
        // Return a copy to prevent external modification (Defensive copying)
        return new HashMap<>(subjectMarks);
    }
    
    public void setSubjectMarks(Map<String, Double> subjectMarks) {
        this.subjectMarks = new HashMap<>(subjectMarks);
        calculateResults(); // Recalculate when marks are set
    }
    
    public double getTotalMarks() {
        return totalMarks;
    }
    
    public double getPercentage() {
        return percentage;
    }
    
    public String getGrade() {
        return grade;
    }
    
    public double getGpa() {
        return gpa;
    }
    
    /**
     * Equals method for student comparison based on ID
     * Required for HashMap operations and collections
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }
    
    /**
     * HashCode based on student ID
     * Must be overridden when equals() is overridden
     */
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
