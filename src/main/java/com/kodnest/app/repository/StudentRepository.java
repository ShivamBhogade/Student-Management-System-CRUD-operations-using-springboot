package com.kodnest.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kodnest.app.entity.Students;

@Repository
public interface StudentRepository extends JpaRepository<Students, Integer>{

}
