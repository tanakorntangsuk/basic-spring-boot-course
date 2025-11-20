package com.example.jpa.advanced.Service;

import com.example.jpa.advanced.entity.Course;
import com.example.jpa.advanced.entity.Instructor;
import com.example.jpa.advanced.entity.InstructorDetail;
import com.example.jpa.advanced.repository.InstructorDetailRepository;
import com.example.jpa.advanced.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {
    @Autowired
    private InstructorRepository instructorRepository;
    @Autowired
    private InstructorDetailRepository instructorDetailRepository;


    public Instructor addInstructor(Instructor instructor) {
        if (instructor.getCourses() != null) {
            for (Course course : instructor.getCourses()) {
                course.setInstructor(instructor);  // สำคัญมาก → ทำให้ instructor_id ไม่เป็น NULL
            }
        }
        return instructorRepository.save(instructor);
    }

    public List<Instructor> getAllInstructor (){
        return instructorRepository.findAll();
    }

    public Optional<Instructor> findInstructorById(Integer id){
        return instructorRepository.findById(id);
    }

    public void deleteInstructorById(Integer id){
        Instructor instructor = instructorRepository.findById(id) // เรียกผู้สอน
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        // ตัดความสัมพันธ์ก่อน แยก PK
        for (Course course : instructor.getCourses()) {
            course.setInstructor(null); // instructor_id จะกลายเป็น NULL
        }

        instructorRepository.deleteById(id);
    }

    public Instructor updateInstructor(int id, Instructor instructor) {

        // ดึงตัวเดิมจาก DB
        Instructor dbInstructor = instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        // อัปเดต field ที่อยากเปลี่ยน
        dbInstructor.setFirstName(instructor.getFirstName());
        dbInstructor.setLastName(instructor.getLastName());
        dbInstructor.setEmail(instructor.getEmail());

        return instructorRepository.save(dbInstructor);
    }

    public Instructor updateInstructorAndDetail (int id, Instructor instructor) {

        // ดึงข้อมูลเดิม
        Instructor dbInstructor = instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        // อัปเดตเฉพาะฟิลด์ที่ส่งมา
        if (instructor.getFirstName() != null) {
            dbInstructor.setFirstName(instructor.getFirstName());
        }

        if (instructor.getLastName() != null) {
            dbInstructor.setLastName(instructor.getLastName());
        }

        if (instructor.getEmail() != null) {
            dbInstructor.setEmail(instructor.getEmail());
        }

        // ====== อัปเดต InstructorDetail ======
        if (instructor.getInstructorDetail() != null) {

            InstructorDetail reqDetail = instructor.getInstructorDetail();
            InstructorDetail dbDetail = dbInstructor.getInstructorDetail();

            // ถ้าเดิมยังไม่มี detail -> สร้างใหม่
            if (dbDetail == null) {
                dbDetail = new InstructorDetail();
                // ถ้าเป็น bi-directional
                dbDetail.setInstructor(dbInstructor);
                dbInstructor.setInstructorDetail(dbDetail);
            }

            if (instructor.getInstructorDetail().getHobby() != null) {
                dbInstructor.getInstructorDetail().setHobby(instructor.getInstructorDetail().getHobby());
            }

            if (instructor.getInstructorDetail().getYoutubeChannel() != null) {
                dbInstructor.getInstructorDetail().setYoutubeChannel(instructor.getInstructorDetail().getYoutubeChannel());
            }
        }
        return instructorRepository.save(dbInstructor);
    }

    //detail
    public Optional<InstructorDetail> findInstructorDetailById(Integer id){
        return instructorDetailRepository.findById(id);
    }

    public void deleteInstructorDetailById(Integer id) {
        InstructorDetail instructorDetail = instructorDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detail not found"));

        // 1. ดึง instructor ที่ชี้มาที่ detail นี้
        Instructor instructor = instructorDetail.getInstructor();
        // 2. ตัดความสัมพันธ์
        if (instructor != null) {
            instructor.setInstructorDetail(null);
        }
        // 3. ลบ detail ได้แบบปลอดภัยแล้ว
        instructorDetailRepository.delete(instructorDetail);
    }
}
