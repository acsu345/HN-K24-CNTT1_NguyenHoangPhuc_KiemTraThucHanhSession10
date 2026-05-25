package org.example.btkt_ss10.repository;

import org.example.btkt_ss10.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
