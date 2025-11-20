package com.example.jpa.advanced.dto;

import com.example.jpa.advanced.entity.InstructorDetail;
import lombok.Data;

@Data
public class InstructorDetailDto {
    private Integer id;
    private String youtubeChannel;
    private String hobby;
    private InstructorDto instructor;   // << ใส่ทั้ง instructor

    public InstructorDetailDto(InstructorDetail detail) {
        this.id = detail.getId();
        this.youtubeChannel = detail.getYoutubeChannel();
        this.hobby = detail.getHobby();

        if (detail.getInstructor() != null) {
            this.instructor = new InstructorDto(detail.getInstructor());
        }
    }
}
