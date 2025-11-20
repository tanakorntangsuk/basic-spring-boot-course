package com.example.jpa.advanced.Service;

import com.example.jpa.advanced.dto.StudentDto;
import com.example.jpa.advanced.entity.Course;
import com.example.jpa.advanced.entity.Student;
import com.example.jpa.advanced.repository.CourseRepository;
import com.example.jpa.advanced.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    CourseRepository courseRepository;
    @Autowired
    StudentRepository studentRepository;

    public List<Student> getAllCourse (){
        return studentRepository.findAll();
    }

    public Optional<Student> findStudentById(Integer id){
        return studentRepository.findById(id);
    }

    // สร้าง Student + List Course
    public Student createStudentAddCourse(StudentDto studentDto) {

        // สร้างนักเรียนใหม่่
        Student student = new Student();
        student.setFirstName(studentDto.getFirstName());
        student.setLastName(studentDto.getLastName());
        student.setEmail(studentDto.getEmail());

        // เพิ่มครอสในนักเรียน โดยใช้ CourseId
        // ถ้ามีส่ง courseIds มา → ผูกความสัมพันธ์
        if (studentDto.getCourseIds() != null && !studentDto.getCourseIds().isEmpty()) {

            List<Course> courses = courseRepository.findAllById(studentDto.getCourseIds());

            for (Course course : courses) {
                student.add(course);  // helper sync สองฝั่ง
            }
        }
        return studentRepository.save(student); // owner save
    }

    public void deleteStudentById(Integer id){
        // เช็คว่ามี Student จริงไหม
        Student student = studentRepository.findById(id) // เรียก student
                .orElseThrow(() -> new RuntimeException("student not found"));

        // เอา course ทั้งหมดที่นักเรียนคนนี้ลงไว้ออก
        List<Course> courses = student.getCourses();

        for (Course course : courses) {
            course.getStudents().remove(student);   // ตัดความสัมพันธ์
            courseRepository.save(course);          // save owner
        }
        studentRepository.deleteById(id);
    }
}
