package com.codingshuttel.youtube.springBootRESTapi.repository;

import com.codingshuttel.youtube.springBootRESTapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
}
