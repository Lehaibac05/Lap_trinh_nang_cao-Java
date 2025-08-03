package com.cmcu.student.repository;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.cmcu.student.model.Student;

public interface StudentRepository extends PagingAndSortingRepository<Student, Integer> {
    Page<Student> findByNameContaining(String name, Pageable pageable);
}
