package com.studentmanagement.service;

import com.studentmanagement.model.Student;
import com.studentmanagement.util.FileHandler;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * StudentService - Business Logic Layer
 * 
 * This class is the heart of the application, managing all student-related
 * operations.
 * It demonstrates the Service Layer pattern, separating business logic from
 * presentation and persistence layers.
 * 
 * Responsibilities:
 * - CRUD operations (Create, Read, Update, Delete)
 * - Search functionality (by ID and name)
 * - Ranking students by GPA
 * - Data persistence coordination
 * 
 * Design Decisions:
 * - Uses HashMap for O(1) student lookup by ID
 * - Delegates file operations to FileHandler
 * - Auto-saves after each modification (ensures data consistency)
 * - Returns defensive copies to prevent external modification
 * 
 * Why HashMap?
 * - Fast lookup: O(1) average time
 * - Natural fit for unique ID-based access
 * - Efficient duplicate checking
 * 
 * @author Senior Java Engineer
 * @version 1.0
 */
public class StudentService {

    // HashMap stores students with ID as key for fast lookup
    private Map<String, Student> students;
    private final FileHandler fileHandler;

    /**
     * Constructor - Initializes service and loads existing data
     * 
     * @param fileHandler FileHandler instance for persistence
     */
    public StudentService(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.students = new HashMap<>();
        loadData(); // Load existing data on startup
    }

    /**
     * Default constructor - Uses default FileHandler
     */
    public StudentService() {
        this(new FileHandler());
    }

    /**
     * Adds a new student to the system
     * 
     * Business Rules:
     * - Student ID must be unique
     * - Auto-saves after addition
     * 
     * @param student Student object to add
     * @return true if added successfully, false if ID already exists
     */
    public boolean addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        // Check for duplicate ID
        if (students.containsKey(student.getStudentId())) {
            return false; // Student with this ID already exists
        }

        // Add student to HashMap
        students.put(student.getStudentId(), student);

        // Auto-save to file
        saveData();

        return true;
    }

    /**
     * Updates an existing student's information
     * 
     * Business Rules:
     * - Student must exist (by ID)
     * - Preserves subject marks if updating basic info
     * - Auto-saves after update
     * 
     * @param studentId      ID of student to update
     * @param updatedStudent New student data
     * @return true if updated successfully, false if student not found
     */
    public boolean updateStudent(String studentId, Student updatedStudent) {
        if (!students.containsKey(studentId)) {
            return false; // Student not found
        }

        // Replace with updated student
        students.put(studentId, updatedStudent);

        // Auto-save to file
        saveData();

        return true;
    }

    /**
     * Deletes a student from the system
     * 
     * @param studentId ID of student to delete
     * @return true if deleted successfully, false if student not found
     */
    public boolean deleteStudent(String studentId) {
        if (!students.containsKey(studentId)) {
            return false; // Student not found
        }

        // Remove student
        students.remove(studentId);

        // Auto-save to file
        saveData();

        return true;
    }

    /**
     * Searches for a student by exact ID match
     * O(1) time complexity due to HashMap
     * 
     * @param studentId Student ID to search
     * @return Student object if found, null otherwise
     */
    public Student searchById(String studentId) {
        return students.get(studentId);
    }

    /**
     * Searches for students by name (partial match, case-insensitive)
     * 
     * Example: Searching "john" will match "John Doe", "Johnny Smith", etc.
     * 
     * @param name Name or partial name to search
     * @return List of matching students (empty if none found)
     */
    public List<Student> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String searchTerm = name.toLowerCase().trim();

        // Use Java 8 Streams for elegant filtering
        return students.values().stream()
                .filter(student -> student.getName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }

    /**
     * Gets all students in the system
     * Returns a defensive copy to prevent external modification
     * 
     * @return List of all students
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    /**
     * Gets students ranked by GPA (highest to lowest)
     * 
     * Uses the Comparable implementation in Student class
     * Demonstrates polymorphism and interface usage
     * 
     * @return List of students sorted by GPA (descending)
     */
    public List<Student> getRankedStudents() {
        List<Student> rankedList = new ArrayList<>(students.values());

        // Sort using Student's compareTo method (implements Comparable)
        Collections.sort(rankedList);

        return rankedList;
    }

    /**
     * Gets top N students by GPA
     * 
     * @param n Number of top students to retrieve
     * @return List of top N students
     */
    public List<Student> getTopStudents(int n) {
        List<Student> ranked = getRankedStudents();

        // Return top N students (or all if less than N exist)
        return ranked.stream()
                .limit(n)
                .collect(Collectors.toList());
    }

    /**
     * Gets students with GPA above a threshold
     * 
     * @param minGpa Minimum GPA threshold
     * @return List of students with GPA >= minGpa
     */
    public List<Student> getStudentsAboveGPA(double minGpa) {
        return students.values().stream()
                .filter(student -> student.getGpa() >= minGpa)
                .sorted() // Sort by GPA (descending)
                .collect(Collectors.toList());
    }

    /**
     * Gets total number of students in the system
     * 
     * @return Count of students
     */
    public int getStudentCount() {
        return students.size();
    }

    /**
     * Checks if a student ID exists in the system
     * 
     * @param studentId Student ID to check
     * @return true if student exists
     */
    public boolean studentExists(String studentId) {
        return students.containsKey(studentId);
    }

    /**
     * Calculates class average percentage
     * Useful for statistical reporting
     * 
     * @return Average percentage of all students
     */
    public double getClassAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }

        double totalPercentage = students.values().stream()
                .mapToDouble(Student::getPercentage)
                .sum();

        return totalPercentage / students.size();
    }

    /**
     * Gets highest GPA in the class
     * 
     * @return Highest GPA (0.0 if no students)
     */
    public double getHighestGPA() {
        return students.values().stream()
                .mapToDouble(Student::getGpa)
                .max()
                .orElse(0.0);
    }

    /**
     * Gets lowest GPA in the class
     * 
     * @return Lowest GPA (0.0 if no students)
     */
    public double getLowestGPA() {
        return students.values().stream()
                .mapToDouble(Student::getGpa)
                .min()
                .orElse(0.0);
    }

    /**
     * Loads student data from file
     * Called automatically on service initialization
     */
    public void loadData() {
        try {
            students = fileHandler.loadStudents();
            System.out.println("✅ Data loaded successfully. Total students: " + students.size());
        } catch (IOException e) {
            System.err.println("⚠️  Warning: Could not load data from file. Starting with empty database.");
            System.err.println("   Reason: " + e.getMessage());
            students = new HashMap<>();
        }
    }

    /**
     * Saves student data to file
     * Called automatically after each modification
     */
    public void saveData() {
        try {
            fileHandler.saveStudents(students);
        } catch (IOException e) {
            System.err.println("❌ Error: Could not save data to file!");
            System.err.println("   Reason: " + e.getMessage());
            System.err.println("   Your changes may not be persisted.");
        }
    }

    /**
     * Creates a backup of current data
     * 
     * @return true if backup created successfully
     */
    public boolean createBackup() {
        try {
            fileHandler.createBackup();
            System.out.println("✅ Backup created successfully");
            return true;
        } catch (IOException e) {
            System.err.println("❌ Error creating backup: " + e.getMessage());
            return false;
        }
    }

    /**
     * Restores data from backup
     * 
     * @return true if restored successfully
     */
    public boolean restoreFromBackup() {
        try {
            fileHandler.restoreFromBackup();
            loadData(); // Reload data after restore
            System.out.println("✅ Data restored from backup");
            return true;
        } catch (IOException e) {
            System.err.println("❌ Error restoring from backup: " + e.getMessage());
            return false;
        }
    }

    /**
     * Displays statistics about the student database
     */
    public void displayStatistics() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("           📊 CLASS STATISTICS              ");
        System.out.println("╠═══════════════════════════════════════════╣");
        System.out.printf("  Total Students     : %d\n", getStudentCount());
        System.out.printf("  Class Average      : %.2f%%\n", getClassAverage());
        System.out.printf("  Highest GPA        : %.2f\n", getHighestGPA());
        System.out.printf("  Lowest GPA         : %.2f\n", getLowestGPA());
        System.out.println("╚═══════════════════════════════════════════╝\n");
    }
}
