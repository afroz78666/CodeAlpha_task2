package com.studentmanagement.util;

import com.studentmanagement.model.Student;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * FileHandler Utility Class
 * 
 * Handles data persistence using CSV file format.
 * This class abstracts file I/O operations from the service layer,
 * demonstrating the Separation of Concerns principle.
 * 
 * CSV Format Design:
 * Line 1 per student: StudentID|Name|Email|Age|SubjectCount
 * Following lines: StudentID|SubjectName|Marks
 * 
 * Example:
 * STU001|John Doe|john@email.com|20|3
 * STU001|Mathematics|85.5
 * STU001|Physics|78.0
 * STU001|Chemistry|92.0
 * 
 * Why CSV over Serialization?
 * - Human-readable (easy to debug)
 * - No version compatibility issues
 * - Can be edited manually if needed
 * - Easy migration to database later
 * 
 * @author Senior Java Engineer
 * @version 1.0
 */
public class FileHandler {

    private final String filePath;
    private static final String DELIMITER = "|";

    /**
     * Constructor with custom file path
     * 
     * @param filePath Path to the data file
     */
    public FileHandler(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Default constructor - uses default file path
     */
    public FileHandler() {
        this.filePath = "students_data.csv";
    }

    /**
     * Saves all students to CSV file
     * 
     * Format:
     * - Student info line: ID|Name|Email|Age|SubjectCount
     * - Subject lines: ID|SubjectName|Marks
     * 
     * @param students HashMap of students to save
     * @throws IOException if file writing fails
     */
    public void saveStudents(Map<String, Student> students) throws IOException {
        // Use try-with-resources for automatic resource management
        // This ensures the file is properly closed even if exception occurs
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            // Iterate through all students
            for (Student student : students.values()) {

                // Write student basic info line
                String studentLine = String.format("%s%s%s%s%s%s%d%s%d",
                        student.getStudentId(), DELIMITER,
                        student.getName(), DELIMITER,
                        student.getEmail(), DELIMITER,
                        student.getAge(), DELIMITER,
                        student.getSubjectMarks().size());
                writer.write(studentLine);
                writer.newLine();

                // Write each subject mark on separate line
                for (Map.Entry<String, Double> entry : student.getSubjectMarks().entrySet()) {
                    String subjectLine = String.format("%s%s%s%s%.2f",
                            student.getStudentId(), DELIMITER,
                            entry.getKey(), DELIMITER,
                            entry.getValue());
                    writer.write(subjectLine);
                    writer.newLine();
                }
            }

            writer.flush(); // Ensure all data is written to disk
        }
        // File is automatically closed by try-with-resources
    }

    /**
     * Loads all students from CSV file
     * 
     * Reads the file and reconstructs Student objects with all their data
     * 
     * @return HashMap of students (key: studentId, value: Student object)
     * @throws IOException if file reading fails
     */
    public Map<String, Student> loadStudents() throws IOException {
        Map<String, Student> students = new HashMap<>();

        // Check if file exists
        File file = new File(filePath);
        if (!file.exists()) {
            // Return empty map if file doesn't exist (first time run)
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            Student currentStudent = null;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\" + DELIMITER); // Escape pipe character

                if (parts.length == 5) {
                    // This is a student info line
                    String studentId = parts[0];
                    String name = parts[1];
                    String email = parts[2];
                    int age = Integer.parseInt(parts[3]);
                    // int subjectCount = Integer.parseInt(parts[4]); // Not needed for loading

                    // Create new student
                    currentStudent = new Student(studentId, name, email, age);
                    students.put(studentId, currentStudent);

                } else if (parts.length == 3 && currentStudent != null) {
                    // This is a subject marks line
                    // parts[0] is studentId (for validation, not used here)
                    String subjectName = parts[1];
                    double marks = Double.parseDouble(parts[2]);

                    // Add subject marks to current student
                    currentStudent.addSubjectMark(subjectName, marks);
                }
            }
        }

        return students;
    }

    /**
     * Checks if the data file exists
     * 
     * @return true if file exists
     */
    public boolean fileExists() {
        File file = new File(filePath);
        return file.exists();
    }

    /**
     * Deletes the data file
     * Useful for testing or complete data reset
     * 
     * @return true if file was deleted successfully
     */
    public boolean deleteFile() {
        File file = new File(filePath);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    /**
     * Gets the file path being used
     * 
     * @return File path
     */
    public String getFilePath() {
        return filePath;
    }

    /**
     * Backs up the current data file
     * Creates a copy with .backup extension
     * 
     * @throws IOException if backup creation fails
     */
    public void createBackup() throws IOException {
        File sourceFile = new File(filePath);
        if (!sourceFile.exists()) {
            throw new FileNotFoundException("No data file to backup");
        }

        String backupPath = filePath + ".backup";
        File backupFile = new File(backupPath);

        // Copy file using streams
        try (FileInputStream fis = new FileInputStream(sourceFile);
                FileOutputStream fos = new FileOutputStream(backupFile)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, length);
            }
        }
    }

    /**
     * Restores data from backup file
     * 
     * @throws IOException if restore fails
     */
    public void restoreFromBackup() throws IOException {
        String backupPath = filePath + ".backup";
        File backupFile = new File(backupPath);

        if (!backupFile.exists()) {
            throw new FileNotFoundException("No backup file found");
        }

        File targetFile = new File(filePath);

        // Copy backup to main file
        try (FileInputStream fis = new FileInputStream(backupFile);
                FileOutputStream fos = new FileOutputStream(targetFile)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, length);
            }
        }
    }
}
