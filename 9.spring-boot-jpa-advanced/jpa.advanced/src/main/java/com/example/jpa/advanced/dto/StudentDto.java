package com.example.jpa.advanced.dto;

import lombok.Data;

import java.util.List;

@Data
public class StudentDto {
    private String firstName;
    private String lastName;
    private String email;
    private List<Integer> courseIds;  // optional
}
