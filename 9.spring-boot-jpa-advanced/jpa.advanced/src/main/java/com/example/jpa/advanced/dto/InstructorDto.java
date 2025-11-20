package com.example.jpa.advanced.dto;

import com.example.jpa.advanced.entity.Instructor;
import lombok.Data;

@Data
public class InstructorDto {
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;

    public InstructorDto(Instructor instructor) {
        this.id = instructor.getId();
        this.firstName = instructor.getFirstName();
        this.lastName = instructor.getLastName();
        this.email = instructor.getEmail();
    }
}
