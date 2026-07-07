package com.SMS.dtos;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeacherDTOs {

    private String id;
    private String firstname;
    private String lastname;
    private String email;
    private String phoneNo;
    private String designation;
    private String salary;
}
