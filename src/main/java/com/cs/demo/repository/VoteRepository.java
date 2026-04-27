package com.cs.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cs.demo.entity.Vote;

public interface VoteRepository extends JpaRepository<Vote, Long>{

}
