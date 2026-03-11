package com.rubish.Student_Teacher_Record.dummycreator;

import com.rubish.Student_Teacher_Record.dto.StudentDto;

import java.util.ArrayList;
import java.util.List;

public class DummyCreator {

    public static StudentDto createDummyStudentDto() {
        return new StudentDto("Suraj maharjan", "9843686051", "lightsuraj129@gmail.com", Boolean.TRUE);
    }

    public static List<StudentDto> createDummyStudentDtoList() {
        List<StudentDto> studentDtoList = new ArrayList<>();
        studentDtoList.add(new StudentDto("Suraj maharjan", "9843686051", "lightsuraj129@gmail.com", Boolean.TRUE));
        studentDtoList.add(new StudentDto("Ramesh maharjan", "9843686051", "lightsuraj129@gmail.com", Boolean.TRUE));
        studentDtoList.add(new StudentDto("Suresh maharjan", "9843686051", "lightsuraj129@gmail.com", Boolean.TRUE));
        studentDtoList.add(new StudentDto("Prakash maharjan", "9843686051", "lightsuraj129@gmail.com", Boolean.TRUE));
        return studentDtoList;
    }
}
