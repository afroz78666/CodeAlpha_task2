package com.studentmanagement.util;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * InputValidator Utility Class
 * 
 * Centralizes all input validation logic using regex and business rules.
 * This demonstrates the Single Responsibility Principle and makes validation
 * logic reusable across the application.
 * 
 * Design Decisions:
 * - Uses regex patterns for format validation
 * - Provides meaningful error messages
 * - All methods are static (utility class pattern)
 * - Validates both format and business rules
 * 
 * @author Senior Java Engineer
 * @version 1.0
 */
public class InputValidator {

    // Regex patterns for validation
    // Email pattern: Standard email format validation
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");

    // Student ID pattern: STU followed by 3+ digits (e.g., STU001, STU1234)
    private static final Pattern STUDENT_ID_PATTERN = Pattern.compile(
            "^STU\\d{3,}$");

    // Name pattern: Only letters and spaces, 2-50 characters
    private static final Pattern NAME_PATTERN = Pattern.compile(
            "^[A-Za-z\\s]{2,50}$");

    // Private constructor prevents instantiation
    private InputValidator() {
        throw new AssertionError("Utility class - do not instantiate");
    }

    /**
     * Validates student ID format
     * 
     * Rules:
     * - Must start with "STU"
     * - Followed by at least 3 digits
     * - Case sensitive
     * 
     * Valid examples: STU001, STU123, STU9999
     * Invalid examples: stu001, STU01, STUD001, 123STU
     * 
     * @param studentId Student ID to validate
     * @return true if valid format
     */
    public static boolean isValidStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return false;
        }
        return STUDENT_ID_PATTERN.matcher(studentId.trim()).matches();
    }

    /**
     * Validates email format using regex
     * 
     * Rules:
     * - Standard email format (user@domain.extension)
     * - Allows alphanumeric, dots, hyphens, underscores
     * - Domain extension must be 2-6 characters
     * 
     * Valid examples: john@email.com, student.name@university.edu.in
     * Invalid examples: john@com, @email.com, john.email.com
     * 
     * @param email Email address to validate
     * @return true if valid email format
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validates student name
     * 
     * Rules:
     * - Only letters and spaces allowed
     * - Length between 2 and 50 characters
     * - No numbers or special characters
     * 
     * Valid examples: John Doe, Mary Jane Smith
     * Invalid examples: John123, J, A-Very-Long-Name-That-Exceeds-Fifty-Characters
     * 
     * @param name Student name to validate
     * @return true if valid name format
     */
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return NAME_PATTERN.matcher(name.trim()).matches();
    }

    /**
     * Validates student age
     * 
     * Rules:
     * - Must be between 15 and 100 years
     * - Reasonable range for students
     * 
     * @param age Student age to validate
     * @return true if age is in valid range
     */
    public static boolean isValidAge(int age) {
        return age >= 15 && age <= 100;
    }

    /**
     * Validates marks for a subject
     * 
     * Rules:
     * - Must be between 0 and 100 (inclusive)
     * - Allows decimal values (e.g., 85.5)
     * 
     * @param marks Marks to validate
     * @return true if marks are in valid range
     */
    public static boolean isValidMarks(double marks) {
        return marks >= 0.0 && marks <= 100.0;
    }

    /**
     * Validates subject name
     * 
     * Rules:
     * - Not null or empty
     * - Between 2 and 30 characters
     * - Can contain letters, numbers, and spaces
     * 
     * Valid examples: Mathematics, Computer Science 101, Physics-II
     * Invalid examples: M, null, empty string
     * 
     * @param subject Subject name to validate
     * @return true if valid subject name
     */
    public static boolean isValidSubjectName(String subject) {
        if (subject == null || subject.trim().isEmpty()) {
            return false;
        }
        int length = subject.trim().length();
        return length >= 2 && length <= 30;
    }

    /**
     * Validates if a string is not null or empty
     * General-purpose validation method
     * 
     * @param value String to validate
     * @return true if string is not null and not empty
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Provides detailed error message for student ID validation failure
     * 
     * @param studentId Invalid student ID
     * @return Descriptive error message
     */
    public static String getStudentIdErrorMessage(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return "Student ID cannot be empty";
        }
        return "Invalid Student ID format. Expected format: STU followed by at least 3 digits (e.g., STU001)";
    }

    /**
     * Provides detailed error message for email validation failure
     * 
     * @param email Invalid email
     * @return Descriptive error message
     */
    public static String getEmailErrorMessage(String email) {
        if (email == null || email.trim().isEmpty()) {
            return "Email cannot be empty";
        }
        return "Invalid email format. Expected format: user@domain.extension";
    }

    /**
     * Provides detailed error message for name validation failure
     * 
     * @param name Invalid name
     * @return Descriptive error message
     */
    public static String getNameErrorMessage(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Name cannot be empty";
        }
        if (name.trim().length() < 2) {
            return "Name must be at least 2 characters long";
        }
        if (name.trim().length() > 50) {
            return "Name must not exceed 50 characters";
        }
        return "Name can only contain letters and spaces";
    }

    /**
     * Provides detailed error message for age validation failure
     * 
     * @param age Invalid age
     * @return Descriptive error message
     */
    public static String getAgeErrorMessage(int age) {
        if (age < 15) {
            return "Age must be at least 15 years";
        }
        return "Age must not exceed 100 years";
    }

    /**
     * Provides detailed error message for marks validation failure
     * 
     * @param marks Invalid marks
     * @return Descriptive error message
     */
    public static String getMarksErrorMessage(double marks) {
        if (marks < 0) {
            return "Marks cannot be negative";
        }
        return "Marks cannot exceed 100";
    }
}
