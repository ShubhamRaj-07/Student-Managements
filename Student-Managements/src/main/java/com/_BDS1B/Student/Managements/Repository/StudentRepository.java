package com._BDS1B.Student.Managements.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com._BDS1B.Student.Managements.Model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
