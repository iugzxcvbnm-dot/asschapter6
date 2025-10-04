/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.khosa.springbootapp1.Controller;



import com.khosa.springbootapp1.model.Student;
import com.khosa.springbootapp1.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // يحدد أن هذا الكلاس هو REST Controller
@RequestMapping("/api/students" ) // يحدد المسار الأساسي لجميع الـ Endpoints في هذا الكلاس
public class StudentController {

    @Autowired // لحقن (Inject) كائن من StudentRepository تلقائيًا
    private StudentRepository studentRepository;

    // 1. Create (إنشاء طالب جديد)
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student savedStudent = studentRepository.save(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // 2. Read (قراءة جميع الطلاب)
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 2. Read (قراءة طالب واحد حسب الـ ID)
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentRepository.findById(id);
        return student.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 3. Update (تحديث بيانات طالب)
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        Optional<Student> optionalStudent = studentRepository.findById(id);

        if (optionalStudent.isPresent()) {
            Student existingStudent = optionalStudent.get();
            existingStudent.setName(studentDetails.getName());
            existingStudent.setMajor(studentDetails.getMajor());
            existingStudent.setGrade(studentDetails.getGrade());
            Student updatedStudent = studentRepository.save(existingStudent);
            return ResponseEntity.ok(updatedStudent);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. Delete (حذف طالب)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // تعني أن العملية تمت بنجاح ولا يوجد محتوى لعرضه
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
