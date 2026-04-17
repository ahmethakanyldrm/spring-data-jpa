package com.ahmethakan.repository;

import com.ahmethakan.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    // HQL className ve değişken isimleri kullanılır
   // @Query(value = "from Student", nativeQuery = false)
    // SQL  where first_name=?
   // @Query(value = "select * from student.student", nativeQuery = true)
    @Query(value = "from Student", nativeQuery = false)
    List<Student> findAllStudents();

    @Query(value = "from Student s where s.id= : studentId")
    Student findStudentByIdd(Integer studentId);

}
