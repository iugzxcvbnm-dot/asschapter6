/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.khosa.springbootapp1.model;

// المسار: src/main/java/com/khosa/springbootapp1/model/Student.java


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // يحدد أن هذا الكلاس هو كيان (Entity) مرتبط بجدول في قاعدة البيانات
public class Student {

    @Id // يحدد أن هذا الحقل هو المفتاح الأساسي (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // لجعل المفتاح الأساسي يزداد تلقائيًا (Auto Increment)
    private Long id;

    private String name;
    private String major;
    private Double grade;

    // 1. Constructor فارغ (مطلوب من قبل JPA)
    public Student() {
    }

    // 2. Constructor مع جميع الحقول (مفيد لإنشاء كائنات جديدة)
    public Student(String name, String major, Double grade) {
        this.name = name;
        this.major = major;
        this.grade = grade;
    }

    // 3. Getters and Setters لجميع الحقول

    // Getter for id
    public Long getId() {
        return id;
    }

    // Setter for id
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for major
    public String getMajor() {
        return major;
    }

    // Setter for major
    public void setMajor(String major) {
        this.major = major;
    }

    // Getter for grade
    public Double getGrade() {
        return grade;
    }

    // Setter for grade
    public void setGrade(Double grade) {
        this.grade = grade;
    }

    // 4. دالة toString (مفيدة لطباعة معلومات الكائن عند تصحيح الأخطاء)
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", major='" + major + '\'' +
                ", grade=" + grade +
                '}';
    }
}


