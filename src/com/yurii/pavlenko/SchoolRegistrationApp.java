package com.yurii.pavlenko;

/**
 * Entry point for the Online School system.
 */
public class SchoolRegistrationApp {

    public static void main(String[] args) {
        // Initialize our registrar service
        StudentReporter registrar = new StudentReporter();

        // Enroll a student using the constructor
        Student newStudent = new Student("Alice", 95);

        // Solemnly announce the new student
        registrar.printStudentReporter(newStudent);
    }
}