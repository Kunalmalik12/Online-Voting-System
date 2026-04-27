package com.cs.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cs.demo.entity.Voter;

public interface VoterRepository extends JpaRepository<Voter, Long>{
boolean existsByEmail(String email);
}
