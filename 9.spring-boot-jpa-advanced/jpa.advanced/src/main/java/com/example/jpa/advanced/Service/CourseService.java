package com.example.jpa.advanced.Service;

import com.example.jpa.advanced.dto.InstructorDto;
import com.example.jpa.advanced.entity.Course;
import com.example.jpa.advanced.entity.Instructor;
import com.example.jpa.advanced.entity.Review;
import com.example.jpa.advanced.entity.Student;
import com.example.jpa.advanced.repository.CourseRepository;
import com.example.jpa.advanced.repository.InstructorRepository;
import com.example.jpa.advanced.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private StudentRepository studentRepository;

    //Course
    public List<Course> getAllCourse (){
        return courseRepository.findAll();
    }

    public Optional<Course> findCourseById(Integer id){
        return courseRepository.findById(id);
    }

    public Course createCourseById(Integer instructorId,Course course) {
        // หา instructor ก่อน
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // ใช้ helper method ของ Course
        instructor.add(course);

        return courseRepository.save(course);
    }

    // Instructor คนนี้สอน Course ไหนบ้าง
    public List<Course> findCourseByIdInstructor (Integer instructorId){
        return courseRepository.findByInstructor_Id(instructorId);
    }

    // Course นี Instructor ไหนสอน
    public InstructorDto getInstructorByCourseId(int courseId) {
        Course course = courseRepository.findById(courseId) // ค้นหา course ใน db
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Instructor instructor = course.getInstructor(); //ดึง instructor ที่ สอนครอส id นี้
        return new InstructorDto(instructor);
    }

    public Course updateCourse (int id, Course course) {

        // ดึงข้อมูลเดิม
        Course dbCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // อัปเดตเฉพาะฟิลด์ที่ส่งมา
        if (course.getTitle() != null) {
            dbCourse.setTitle(course.getTitle());
        }
        return courseRepository.save(dbCourse);
    }

    public void deleteCourseById(Integer id){
        Course course = courseRepository.findById(id) // เรียกCourse
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Instructor instructor = course.getInstructor();
        if (instructor != null) {
            instructor.getCourses().remove(course); // ลบออกจาก list ของ instructor
        }
        courseRepository.deleteById(id);
    }

    // เพิ่ม Student เข้า Course
    public Course addStudentToCourse(Integer courseId, Integer studentId) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // helper method
        course.addStudent(student);
        // save owner (Course)
        return courseRepository.save(course);
    }

    //ReviewService
    /**
     * เพิ่ม Review ให้ Course ตาม courseId
     */
    public Review addReviewToCourseById(Integer courseId, Review review) {

        // 1) หา course ก่อน
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // 2) ใช้ helper method ของ Course
        course.add(review);

        // 3) save course (เพราะ cascade = ALL)
        courseRepository.save(course);

        // review จะถูก insert อัตโนมัติ
        return review;
    }
}
