package com.yurii.pavlenko;

/**
 * Student model with mandatory field initialization.
 */
public class Student {
    public String studentName;
    public int studentGrade;

    /**
     * The Constructor: executes exactly at the "moment of birth".
     * @param name Name provided during registration.
     * @param grade Final grade achieved.
     */
    public Student(String name, int grade) {
        this.studentName = name;
        this.studentGrade = grade;
    }
}