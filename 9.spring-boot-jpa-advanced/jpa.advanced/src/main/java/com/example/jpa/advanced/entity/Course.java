package com.example.jpa.advanced.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    @ManyToOne(cascade = {CascadeType.DETACH,CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH})
    @JoinColumn(name = "instructor_id") // สร้าง FK column ชี้ไปยังคอลัมน์ PK ของ instructor
    @JsonIgnore
    private Instructor instructor;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "course_id") // สร้าง FK column ที่ Many ชี้ไปยังคอลัมน์ PK ของ course
    private List<Review> reviews;

    @ManyToMany(fetch = FetchType.LAZY, // LAZY จะไม่ดึงนักเรียนทั้งหมดพร้อมกัน
            cascade = {CascadeType.DETACH,CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH})
    @JoinTable(name = "course_student",
               joinColumns = @JoinColumn(name = "course_id"), // FK ของ “เจ้าของความสัมพันธ์” Owner
               inverseJoinColumns = @JoinColumn(name = "student_id")) // FK ของ entity คนละฝั่ง
    @JsonManagedReference
    private List<Student> students;

    public Course() {
    }

    public Course(String title) {
        this.title = title;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    // helper method
    public void add(Student theStudent) {
        if (students == null){
            students = new ArrayList<>();
        }
        students.add(theStudent);
    }

    public void add(Review theReview) {
        if (reviews == null){
            reviews = new ArrayList<>();
        }
        reviews.add(theReview);
    }

    public void addStudent(Student student) {
        if (students == null) {
            students = new ArrayList<>();
        }
        if (!students.contains(student)) {
            students.add(student);
        }

        if (!student.getCourses().contains(this)) {
            student.getCourses().add(this);
        }
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", title='" + title + '\'' +
                '}';
    }
}
