package com.ahmethakan.controller;

import com.ahmethakan.dto.DtoStudent;
import com.ahmethakan.dto.DtoStudentIU;
import com.ahmethakan.entities.Student;

import java.util.List;

public interface IStudentController {
    public DtoStudent saveStudent(DtoStudentIU dtoStudentIU);

    public List<DtoStudent> getAllStudents();

    public DtoStudent getStudentById(Integer id);

    public void deleteStudent(Integer id);

    public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU);

}
