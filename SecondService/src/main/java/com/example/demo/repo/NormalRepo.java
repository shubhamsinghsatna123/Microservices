package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Normal;

@Repository
public interface NormalRepo extends JpaRepository<Normal, Long> {

}
