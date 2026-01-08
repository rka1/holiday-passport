package com.example.holidaypassport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.holidaypassport.entity.Passport;

public interface PassportRepository extends JpaRepository<Passport, Long> {
}