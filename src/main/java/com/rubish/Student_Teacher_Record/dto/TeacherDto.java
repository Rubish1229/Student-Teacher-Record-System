package com.rubish.Student_Teacher_Record.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeacherDto {
    private String fullName;
    private String mobileNumber;
    private String email;
    private Boolean status;
    private String subject;
}

