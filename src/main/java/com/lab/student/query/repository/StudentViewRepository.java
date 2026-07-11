package com.lab.student.query.repository;


import com.lab.student.business.model.Student;

import java.util.List;
import java.util.Optional;


public interface StudentViewRepository {

    List<Student> findAll();

    Optional<Student> findById(Long id);
}
