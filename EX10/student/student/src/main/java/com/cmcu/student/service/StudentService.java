package com.cmcu.student.service;

import com.cmcu.student.model.Student;
import com.cmcu.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repo;

    public Page<Student> listAll(int pageNum, int pageSize, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize);
        if (keyword != null && !keyword.isEmpty()) {
            return repo.findByNameContaining(keyword, pageable);
        }
        return repo.findAll(pageable);
    }
}

