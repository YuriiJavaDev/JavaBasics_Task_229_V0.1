# Online School: Mandatory Initialization (JavaBasics_Task_229_V0.1)

## 📖 Description
Manually setting fields after object creation is error-prone and tedious. This project introduces **Constructors**—special methods that run at the moment of "birth" (instantiation). By defining a parameterized constructor in the `Student` class, we guarantee that no student can exist in the system without a name and a grade, enforcing data integrity from the very start.

## 📋 Requirements Compliance
- **Constructor Implementation**: Added a public constructor with `name` and `grade` parameters.
- **State Protection**: Fields are populated instantly during the `new` call.
- **Service Separation**: Used `StudentReporter` to handle console output, keeping the code pure.
- **Architecture**: Separated the model, the reporter, and the application orchestrator.

## 🚀 Architectural Stack
- Java 8+ (Constructors, Object Instantiation, SRP)

## 🏗️ Implementation Details
A constructor looks like a method but has no return type and shares the exact name of the class. When `new Student("Alice", 95)` is called, Java allocates memory and immediately executes the constructor code to set the internal fields.

## 📋 Expected result
```text
Student Registered - Name: Alice, Grade: 95
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── Student.java
                    ├── StudentReporter.java
                    └── SchoolRegistrationApp.java

Code
```java
package com.yurii.pavlenko;

public class SchoolRegistrationApp {

    public static void main(String[] args) {

        StudentReporter registrar = new StudentReporter();

        Student newStudent = new Student("Alice", 95);

        registrar.printStudentReporter(newStudent);
    }
}
```
```java
package com.yurii.pavlenko;

public class Student {
    public String studentName;
    public int studentGrade;

    public Student(String name, int grade) {
        this.studentName = name;
        this.studentGrade = grade;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
