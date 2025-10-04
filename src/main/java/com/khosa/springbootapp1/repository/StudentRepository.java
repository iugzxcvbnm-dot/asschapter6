/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.khosa.springbootapp1.repository;



import com.khosa.springbootapp1.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // يحدد أن هذه الواجهة هي Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // JpaRepository توفر جميع عمليات CRUD الأساسية تلقائيًا
    // مثل: save(), findById(), findAll(), deleteById()
    // لا حاجة لكتابة أي كود هنا للعمليات الأساسية
}
