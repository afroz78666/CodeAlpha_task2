package com.studentmanagement.service;

/**
 * GradeCalculator Utility Class
 * 
 * Provides static utility methods for academic calculations.
 * This class demonstrates the Single Responsibility Principle - it only handles
 * grade and GPA calculations.
 * 
 * Design Decisions:
 * - All methods are static (no need for instance creation)
 * - Private constructor prevents instantiation (utility class pattern)
 * - Centralized grading logic (easy to modify scale)
 * 
 * Grading Scale (Indian/International Hybrid):
 * 90-100% → A+ (Outstanding) [GPA: 4.0]
 * 80-89% → A (Excellent) [GPA: 3.7]
 * 70-79% → B+ (Very Good) [GPA: 3.3]
 * 60-69% → B (Good) [GPA: 3.0]
 * 50-59% → C+ (Above Average) [GPA: 2.7]
 * 40-49% → C (Average) [GPA: 2.0]
 * 30-39% → D (Below Average) [GPA: 1.0]
 * 0-29% → F (Fail) [GPA: 0.0]
 * 
 * @author Senior Java Engineer
 * @version 1.0
 */
public class GradeCalculator {

    // Private constructor prevents instantiation
    // This is a best practice for utility classes
    private GradeCalculator() {
        throw new AssertionError("Utility class - do not instantiate");
    }

    /**
     * Calculates percentage from total marks and subject count
     * 
     * Formula: (Total Marks / (Subject Count × 100)) × 100
     * 
     * @param totalMarks   Sum of all subject marks
     * @param subjectCount Number of subjects
     * @return Percentage (0-100)
     */
    public static double calculatePercentage(double totalMarks, int subjectCount) {
        if (subjectCount == 0) {
            return 0.0;
        }

        double maxPossibleMarks = subjectCount * 100.0;
        double percentage = (totalMarks / maxPossibleMarks) * 100.0;

        // Round to 2 decimal places
        return Math.round(percentage * 100.0) / 100.0;
    }

    /**
     * Determines letter grade based on percentage
     * 
     * Uses industry-standard grading scale with clear thresholds
     * 
     * @param percentage Student's percentage (0-100)
     * @return Letter grade (A+, A, B+, B, C+, C, D, F)
     */
    public static String calculateGrade(double percentage) {
        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B+";
        } else if (percentage >= 60) {
            return "B";
        } else if (percentage >= 50) {
            return "C+";
        } else if (percentage >= 40) {
            return "C";
        } else if (percentage >= 30) {
            return "D";
        } else {
            return "F";
        }
    }

    /**
     * Calculates GPA on 4.0 scale based on percentage
     * 
     * GPA Scale:
     * - 4.0: A+ (90-100%)
     * - 3.7: A (80-89%)
     * - 3.3: B+ (70-79%)
     * - 3.0: B (60-69%)
     * - 2.7: C+ (50-59%)
     * - 2.0: C (40-49%)
     * - 1.0: D (30-39%)
     * - 0.0: F (0-29%)
     * 
     * @param percentage Student's percentage (0-100)
     * @return GPA on 4.0 scale
     */
    public static double calculateGPA(double percentage) {
        if (percentage >= 90) {
            return 4.0;
        } else if (percentage >= 80) {
            return 3.7;
        } else if (percentage >= 70) {
            return 3.3;
        } else if (percentage >= 60) {
            return 3.0;
        } else if (percentage >= 50) {
            return 2.7;
        } else if (percentage >= 40) {
            return 2.0;
        } else if (percentage >= 30) {
            return 1.0;
        } else {
            return 0.0;
        }
    }

    /**
     * Returns descriptive performance level based on GPA
     * Useful for reports and feedback
     * 
     * @param gpa Student's GPA (0-4.0)
     * @return Performance description
     */
    public static String getPerformanceLevel(double gpa) {
        if (gpa >= 3.7) {
            return "Outstanding Performance";
        } else if (gpa >= 3.0) {
            return "Excellent Performance";
        } else if (gpa >= 2.5) {
            return "Good Performance";
        } else if (gpa >= 2.0) {
            return "Satisfactory Performance";
        } else if (gpa >= 1.0) {
            return "Needs Improvement";
        } else {
            return "Unsatisfactory - Requires Attention";
        }
    }

    /**
     * Validates if marks are in acceptable range
     * 
     * @param marks Marks to validate
     * @return true if marks are between 0 and 100
     */
    public static boolean isValidMarks(double marks) {
        return marks >= 0 && marks <= 100;
    }
}
