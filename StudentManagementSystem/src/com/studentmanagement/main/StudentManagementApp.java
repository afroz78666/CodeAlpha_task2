package com.studentmanagement.main;

import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.service.GradeCalculator;
import com.studentmanagement.util.InputValidator;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * StudentManagementApp - Main Application Class
 * 
 * This is the entry point and presentation layer of the application.
 * Provides a menu-driven CLI (Command Line Interface) for user interaction.
 * 
 * Design Decisions:
 * - Clean separation: This class only handles UI, no business logic
 * - All operations delegated to StudentService
 * - Comprehensive error handling for robust user experience
 * - Input validation before processing
 * - Formatted output for better readability
 * 
 * Menu Options:
 * 1. Add Student
 * 2. Update Student
 * 3. Delete Student
 * 4. Search by ID
 * 5. Search by Name
 * 6. Display All Students
 * 7. Display Ranked Students
 * 8. Display Statistics
 * 9. Backup/Restore Data
 * 0. Exit
 * 
 * @author Senior Java Engineer
 * @version 1.0
 */
public class StudentManagementApp {

    private final StudentService studentService;
    private final Scanner scanner;

    /**
     * Constructor - Initializes service and scanner
     */
    public StudentManagementApp() {
        this.studentService = new StudentService();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Main method - Application entry point
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        StudentManagementApp app = new StudentManagementApp();
        app.run();
    }

    /**
     * Main application loop
     * Displays menu and handles user choices until exit
     */
    public void run() {
        displayWelcomeBanner();

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getMenuChoice();

            switch (choice) {
                case 1:
                    handleAddStudent();
                    break;
                case 2:
                    handleUpdateStudent();
                    break;
                case 3:
                    handleDeleteStudent();
                    break;
                case 4:
                    handleSearchById();
                    break;
                case 5:
                    handleSearchByName();
                    break;
                case 6:
                    handleDisplayAll();
                    break;
                case 7:
                    handleDisplayRanked();
                    break;
                case 8:
                    handleDisplayStatistics();
                    break;
                case 9:
                    handleBackupRestore();
                    break;
                case 0:
                    running = false;
                    displayExitMessage();
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }

            if (running) {
                pressEnterToContinue();
            }
        }

        scanner.close();
    }

    /**
     * Displays welcome banner
     */
    private void displayWelcomeBanner() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║        🎓 STUDENT RESULT & PERFORMANCE MANAGEMENT 🎓       ║");
        System.out.println("║                                                            ║");
        System.out.println("║              Industry-Quality Java Application             ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n✅ System initialized successfully!");
        System.out.println("📁 Data file: students_data.csv\n");
    }

    /**
     * Displays main menu
     */
    private void displayMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                        MAIN MENU                           ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. ➕ Add New Student                                     ║");
        System.out.println("║  2. ✏️  Update Student Information                         ║");
        System.out.println("║  3. ❌ Delete Student                                      ║");
        System.out.println("║  4. 🔍 Search Student by ID                                ║");
        System.out.println("║  5. 🔎 Search Students by Name                             ║");
        System.out.println("║  6. 📋 Display All Students                                ║");
        System.out.println("║  7. 🏆 Display Ranked Students (by GPA)                    ║");
        System.out.println("║  8. 📊 Display Class Statistics                            ║");
        System.out.println("║  9. 💾 Backup/Restore Data                                 ║");
        System.out.println("║  0. 🚪 Exit Application                                    ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.print("\n👉 Enter your choice: ");
    }

    /**
     * Gets and validates menu choice from user
     * 
     * @return Valid menu choice (0-9)
     */
    private int getMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1; // Invalid choice
        }
    }

    /**
     * Handles adding a new student
     * Collects all information and subject marks
     */
    private void handleAddStudent() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    ➕ ADD NEW STUDENT                       ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // Get and validate Student ID
        String studentId;
        while (true) {
            System.out.print("Enter Student ID (format: STU001): ");
            studentId = scanner.nextLine().trim();

            if (!InputValidator.isValidStudentId(studentId)) {
                System.out.println("❌ " + InputValidator.getStudentIdErrorMessage(studentId));
                continue;
            }

            if (studentService.studentExists(studentId)) {
                System.out.println("❌ Student with ID " + studentId + " already exists!");
                return;
            }

            break;
        }

        // Get and validate Name
        String name;
        while (true) {
            System.out.print("Enter Student Name: ");
            name = scanner.nextLine().trim();

            if (!InputValidator.isValidName(name)) {
                System.out.println("❌ " + InputValidator.getNameErrorMessage(name));
                continue;
            }

            break;
        }

        // Get and validate Email
        String email;
        while (true) {
            System.out.print("Enter Email: ");
            email = scanner.nextLine().trim();

            if (!InputValidator.isValidEmail(email)) {
                System.out.println("❌ " + InputValidator.getEmailErrorMessage(email));
                continue;
            }

            break;
        }

        // Get and validate Age
        int age;
        while (true) {
            System.out.print("Enter Age: ");
            try {
                age = Integer.parseInt(scanner.nextLine().trim());

                if (!InputValidator.isValidAge(age)) {
                    System.out.println("❌ " + InputValidator.getAgeErrorMessage(age));
                    continue;
                }

                break;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid age format. Please enter a number.");
            }
        }

        // Create student object
        Student student = new Student(studentId, name, email, age);

        // Add subject marks
        System.out.print("\nHow many subjects? ");
        int subjectCount;
        try {
            subjectCount = Integer.parseInt(scanner.nextLine().trim());
            if (subjectCount < 1 || subjectCount > 20) {
                System.out.println("❌ Subject count must be between 1 and 20");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid number format");
            return;
        }

        System.out.println("\n📚 Enter marks for each subject:");
        for (int i = 1; i <= subjectCount; i++) {
            String subject;
            while (true) {
                System.out.print("  Subject " + i + " name: ");
                subject = scanner.nextLine().trim();

                if (!InputValidator.isValidSubjectName(subject)) {
                    System.out.println("  ❌ Subject name must be 2-30 characters");
                    continue;
                }

                break;
            }

            double marks;
            while (true) {
                System.out.print("  Marks for " + subject + " (0-100): ");
                try {
                    marks = Double.parseDouble(scanner.nextLine().trim());

                    if (!InputValidator.isValidMarks(marks)) {
                        System.out.println("  ❌ " + InputValidator.getMarksErrorMessage(marks));
                        continue;
                    }

                    break;
                } catch (NumberFormatException e) {
                    System.out.println("  ❌ Invalid marks format");
                }
            }

            student.addSubjectMark(subject, marks);
        }

        // Add student to service
        if (studentService.addStudent(student)) {
            System.out.println("\n✅ Student added successfully!");
            System.out.println(student);
        } else {
            System.out.println("\n❌ Failed to add student");
        }
    }

    /**
     * Handles updating existing student
     */
    private void handleUpdateStudent() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                 ✏️  UPDATE STUDENT                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        System.out.print("Enter Student ID to update: ");
        String studentId = scanner.nextLine().trim();

        Student existingStudent = studentService.searchById(studentId);
        if (existingStudent == null) {
            System.out.println("❌ Student not found with ID: " + studentId);
            return;
        }

        System.out.println("\n📄 Current Information:");
        System.out.println(existingStudent);

        System.out.println("\n🔄 What would you like to update?");
        System.out.println("1. Basic Information (Name, Email, Age)");
        System.out.println("2. Subject Marks");
        System.out.println("3. Add New Subject");
        System.out.println("4. Remove Subject");
        System.out.print("\nChoice: ");

        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid choice");
            return;
        }

        switch (choice) {
            case 1:
                updateBasicInfo(existingStudent);
                break;
            case 2:
                updateSubjectMarks(existingStudent);
                break;
            case 3:
                addNewSubject(existingStudent);
                break;
            case 4:
                removeSubject(existingStudent);
                break;
            default:
                System.out.println("❌ Invalid choice");
                return;
        }

        if (studentService.updateStudent(studentId, existingStudent)) {
            System.out.println("\n✅ Student updated successfully!");
            System.out.println(existingStudent);
        } else {
            System.out.println("\n❌ Failed to update student");
        }
    }

    /**
     * Updates basic information of a student
     */
    private void updateBasicInfo(Student student) {
        System.out.print("\nUpdate Name? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            String name;
            while (true) {
                System.out.print("New Name: ");
                name = scanner.nextLine().trim();
                if (InputValidator.isValidName(name)) {
                    student.setName(name);
                    break;
                }
                System.out.println("❌ " + InputValidator.getNameErrorMessage(name));
            }
        }

        System.out.print("Update Email? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            String email;
            while (true) {
                System.out.print("New Email: ");
                email = scanner.nextLine().trim();
                if (InputValidator.isValidEmail(email)) {
                    student.setEmail(email);
                    break;
                }
                System.out.println("❌ " + InputValidator.getEmailErrorMessage(email));
            }
        }

        System.out.print("Update Age? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            int age;
            while (true) {
                System.out.print("New Age: ");
                try {
                    age = Integer.parseInt(scanner.nextLine().trim());
                    if (InputValidator.isValidAge(age)) {
                        student.setAge(age);
                        break;
                    }
                    System.out.println("❌ " + InputValidator.getAgeErrorMessage(age));
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid age format");
                }
            }
        }
    }

    /**
     * Updates marks for existing subjects
     */
    private void updateSubjectMarks(Student student) {
        Map<String, Double> subjects = student.getSubjectMarks();

        if (subjects.isEmpty()) {
            System.out.println("❌ No subjects to update");
            return;
        }

        System.out.println("\n📚 Current Subjects:");
        int index = 1;
        for (String subject : subjects.keySet()) {
            System.out.printf("%d. %s: %.2f\n", index++, subject, subjects.get(subject));
        }

        System.out.print("\nEnter subject name to update: ");
        String subjectName = scanner.nextLine().trim();

        if (!subjects.containsKey(subjectName)) {
            System.out.println("❌ Subject not found");
            return;
        }

        double marks;
        while (true) {
            System.out.print("New marks for " + subjectName + ": ");
            try {
                marks = Double.parseDouble(scanner.nextLine().trim());
                if (InputValidator.isValidMarks(marks)) {
                    student.addSubjectMark(subjectName, marks);
                    break;
                }
                System.out.println("❌ " + InputValidator.getMarksErrorMessage(marks));
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid marks format");
            }
        }
    }

    /**
     * Adds a new subject to existing student
     */
    private void addNewSubject(Student student) {
        String subject;
        while (true) {
            System.out.print("\nNew Subject Name: ");
            subject = scanner.nextLine().trim();

            if (!InputValidator.isValidSubjectName(subject)) {
                System.out.println("❌ Subject name must be 2-30 characters");
                continue;
            }

            if (student.getSubjectMarks().containsKey(subject)) {
                System.out.println("❌ Subject already exists. Use update option instead.");
                return;
            }

            break;
        }

        double marks;
        while (true) {
            System.out.print("Marks for " + subject + ": ");
            try {
                marks = Double.parseDouble(scanner.nextLine().trim());
                if (InputValidator.isValidMarks(marks)) {
                    student.addSubjectMark(subject, marks);
                    break;
                }
                System.out.println("❌ " + InputValidator.getMarksErrorMessage(marks));
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid marks format");
            }
        }
    }

    /**
     * Removes a subject from student
     */
    private void removeSubject(Student student) {
        Map<String, Double> subjects = student.getSubjectMarks();

        if (subjects.isEmpty()) {
            System.out.println("❌ No subjects to remove");
            return;
        }

        System.out.println("\n📚 Current Subjects:");
        for (String subject : subjects.keySet()) {
            System.out.println("  - " + subject);
        }

        System.out.print("\nEnter subject name to remove: ");
        String subjectName = scanner.nextLine().trim();

        if (!subjects.containsKey(subjectName)) {
            System.out.println("❌ Subject not found");
            return;
        }

        student.removeSubject(subjectName);
        System.out.println("✅ Subject removed successfully");
    }

    /**
     * Handles deleting a student
     */
    private void handleDeleteStudent() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    ❌ DELETE STUDENT                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        System.out.print("Enter Student ID to delete: ");
        String studentId = scanner.nextLine().trim();

        Student student = studentService.searchById(studentId);
        if (student == null) {
            System.out.println("❌ Student not found with ID: " + studentId);
            return;
        }

        System.out.println("\n📄 Student to be deleted:");
        System.out.println(student);

        System.out.print("\n⚠️  Are you sure you want to delete this student? (yes/no): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("yes")) {
            if (studentService.deleteStudent(studentId)) {
                System.out.println("✅ Student deleted successfully");
            } else {
                System.out.println("❌ Failed to delete student");
            }
        } else {
            System.out.println("❌ Deletion cancelled");
        }
    }

    /**
     * Handles searching student by ID
     */
    private void handleSearchById() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                 🔍 SEARCH BY STUDENT ID                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();

        Student student = studentService.searchById(studentId);
        if (student != null) {
            System.out.println("\n✅ Student Found:");
            System.out.println(student);
        } else {
            System.out.println("\n❌ No student found with ID: " + studentId);
        }
    }

    /**
     * Handles searching students by name
     */
    private void handleSearchByName() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                  🔎 SEARCH BY NAME                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        System.out.print("Enter name (or partial name): ");
        String name = scanner.nextLine().trim();

        List<Student> results = studentService.searchByName(name);

        if (results.isEmpty()) {
            System.out.println("\n❌ No students found matching: " + name);
        } else {
            System.out.println("\n✅ Found " + results.size() + " student(s):");
            for (Student student : results) {
                System.out.println(student);
            }
        }
    }

    /**
     * Handles displaying all students
     */
    private void handleDisplayAll() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                   📋 ALL STUDENTS                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        List<Student> allStudents = studentService.getAllStudents();

        if (allStudents.isEmpty()) {
            System.out.println("📭 No students in the system yet.");
        } else {
            System.out.println("Total Students: " + allStudents.size());
            System.out.println("\n" + "=".repeat(80));
            System.out.printf("%-10s | %-20s | %-8s | %-4s | %s\n",
                    "ID", "Name", "Percent", "Grade", "GPA");
            System.out.println("=".repeat(80));

            for (Student student : allStudents) {
                System.out.println(student.toCompactString());
            }
            System.out.println("=".repeat(80));
        }
    }

    /**
     * Handles displaying ranked students
     */
    private void handleDisplayRanked() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              🏆 STUDENTS RANKED BY GPA                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        List<Student> rankedStudents = studentService.getRankedStudents();

        if (rankedStudents.isEmpty()) {
            System.out.println("📭 No students to rank yet.");
        } else {
            System.out.println("Total Students: " + rankedStudents.size());
            System.out.println("\n" + "=".repeat(85));
            System.out.printf("%-6s | %-10s | %-20s | %-8s | %-4s | %s\n",
                    "Rank", "ID", "Name", "Percent", "Grade", "GPA");
            System.out.println("=".repeat(85));

            int rank = 1;
            for (Student student : rankedStudents) {
                String medal = "";
                if (rank == 1)
                    medal = "🥇";
                else if (rank == 2)
                    medal = "🥈";
                else if (rank == 3)
                    medal = "🥉";

                System.out.printf("%-6s | %s\n", rank + " " + medal, student.toCompactString());
                rank++;
            }
            System.out.println("=".repeat(85));
        }
    }

    /**
     * Handles displaying class statistics
     */
    private void handleDisplayStatistics() {
        studentService.displayStatistics();
    }

    /**
     * Handles backup and restore operations
     */
    private void handleBackupRestore() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                 💾 BACKUP/RESTORE DATA                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        System.out.println("1. Create Backup");
        System.out.println("2. Restore from Backup");
        System.out.print("\nChoice: ");

        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid choice");
            return;
        }

        switch (choice) {
            case 1:
                studentService.createBackup();
                break;
            case 2:
                System.out.print("⚠️  This will replace current data. Continue? (yes/no): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                    studentService.restoreFromBackup();
                } else {
                    System.out.println("❌ Restore cancelled");
                }
                break;
            default:
                System.out.println("❌ Invalid choice");
        }
    }

    /**
     * Displays exit message
     */
    private void displayExitMessage() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║              👋 Thank you for using the system!             ║");
        System.out.println("║                                                            ║");
        System.out.println("║              All data has been saved automatically.        ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
    }

    /**
     * Pauses execution until user presses Enter
     */
    private void pressEnterToContinue() {
        System.out.print("\n⏎ Press Enter to continue...");
        scanner.nextLine();

        // Clear screen effect (print multiple blank lines)
        for (int i = 0; i < 3; i++) {
            System.out.println();
        }
    }
}
