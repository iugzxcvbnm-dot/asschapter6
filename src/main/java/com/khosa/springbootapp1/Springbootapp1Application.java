package com.khosa.springbootapp1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.khosa.springbootapp1.model.Student;
import com.khosa.springbootapp1.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
@SpringBootApplication
public class Springbootapp1Application {

    public static void main(String[] args) {
        SpringApplication.run(Springbootapp1Application.class, args);
    }

    // هذا الجزء الجديد سيتم تنفيذه مباشرة بعد أن يبدأ التطبيق
    @Bean
    CommandLineRunner commandLineRunner(StudentRepository studentRepository) {
        return args -> {
            System.out.println("==================================================");
            System.out.println("=== بدء اختبار قاعدة البيانات عند التشغيل... ===");
            System.out.println("==================================================");

            try {
                // سنحاول جلب جميع الطلاب من قاعدة البيانات
                List<Student> students = studentRepository.findAll();

                // سنتحقق من عدد الطلاب الذين تم العثور عليهم
                if (students.isEmpty()) {
                    System.out.println("### نتيجة الاختبار: لم يتم العثور على أي طلاب في قاعدة البيانات.");
                } else {
                    System.out.println("### نتيجة الاختبار: تم العثور على " + students.size() + " طالب/طلاب.");
                    // سنقوم بطباعة أسماء الطلاب الذين تم العثور عليهم
                    for (Student student : students) {
                        System.out.println("- الطالب: " + student.getName());
                    }
                }
            } catch (Exception e) {
                System.err.println("!!! حدث خطأ فادح أثناء الاتصال بقاعدة البيانات !!!");
                e.printStackTrace();
            }

            System.out.println("==================================================");
            System.out.println("=== انتهاء اختبار قاعدة البيانات. ===");
            System.out.println("==================================================");
        };
    }
}

