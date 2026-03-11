package com.rubish.Student_Teacher_Record.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {
    private String fullName;
    private String mobileNumber;
    private String email;
    private Boolean status;
}
