package com.ahmethakan.services.impl;

import com.ahmethakan.dto.DtoStudent;
import com.ahmethakan.dto.DtoStudentIU;
import com.ahmethakan.entities.Student;
import com.ahmethakan.repository.StudentRepository;
import com.ahmethakan.services.IStudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements IStudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public DtoStudent saveStudent(DtoStudentIU dtoStudentIU) {
        DtoStudent response = new DtoStudent();
        Student student = new Student();

        BeanUtils.copyProperties(dtoStudentIU, student);
        Student dbStudent = studentRepository.save(student);
        BeanUtils.copyProperties(dbStudent, response);
        return response;
    }

    @Override
    public List<DtoStudent> getAllStudents() {
        List<DtoStudent> dtoList = new ArrayList<>();

       // List<Student> studentList = studentRepository.findAll();
        List<Student> studentList = studentRepository.findAllStudents();

        for(Student student: studentList) {
            DtoStudent dto = new DtoStudent();
            BeanUtils.copyProperties(student, dto);
            dtoList.add(dto);
        }

        return dtoList;

    }

    @Override
    public DtoStudent getStudentById(Integer id) {
        DtoStudent dto = new DtoStudent();
        Optional<Student> optional = studentRepository.findById(id);
        if(optional.isPresent()) { // kaydı bulduysan (veri varsa)
            Student dbStudent = optional.get();
            BeanUtils.copyProperties(dbStudent, dto);
        }

        return dto;
    }

    @Override
    public void deleteStudent(Integer id) {
      // DtoStudent dtoStudent = getStudentById(id);
       Optional<Student> optional = studentRepository.findById(id);

       if (optional.isPresent()) {
           studentRepository.delete(optional.get());
       }

    }

    @Override
    public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU) {
//       DtoStudent dtoStudent = getStudentById(id);
//
//       if(dtoStudent != null) {
//           dtoStudent.setFirstName(updateStudent.getFirstName());
//           dtoStudent.setLastName(updateStudent.getLastName());
//           dtoStudent.setBirthOfDate(updateStudent.getBirthOfDate());
//
//          return studentRepository.save(dbStudent);
//       }
//        return null;

       Optional<Student> optional = studentRepository.findById(id);
        DtoStudent dto = new DtoStudent();
       if (optional.isPresent()) {
           Student dbStudent = optional.get();

           dbStudent.setFirstName(dtoStudentIU.getFirstName());
           dbStudent.setLastName(dtoStudentIU.getLastName());
           dbStudent.setBirthOfDate(dtoStudentIU.getBirthOfDate());

           Student updatedStudent = studentRepository.save(dbStudent);
            BeanUtils.copyProperties(updatedStudent, dto);

            return dto;
       }

       return null;
    }


}
