package com.cs.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cs.demo.entity.Candidate;
import com.cs.demo.entity.ElectionResult;
import com.cs.demo.exception.ResourceNotFoundException;
import com.cs.demo.repository.CandidateRepository;
import com.cs.demo.repository.ElectionResultRepository;
import com.cs.demo.repository.VoteRepository;


@Service
public class ElectionResultService {
private CandidateRepository candidateRepository;
private ElectionResultRepository electionResultRepository;
private VoteRepository voteRepository;

@Autowired
public ElectionResultService(CandidateRepository candidateRepository, ElectionResultRepository electionResultRepository,
		VoteRepository voteRepository) {
	this.candidateRepository = candidateRepository;
	this.electionResultRepository = electionResultRepository;
	this.voteRepository = voteRepository;
}
	
public ElectionResult declareElectionResult(String electionName) {
	Optional<ElectionResult> existingResultOptional=this.electionResultRepository.findByElectionName(electionName);
	if(existingResultOptional.isPresent()) {
		return existingResultOptional.get();
	}
	
	if(voteRepository.count()==0) {
		throw new IllegalStateException("Cannot declare the result as no votes have been");
	}
	
List<Candidate> allCandidates=	candidateRepository.findAllByOrderByVoteDesc();
	if(allCandidates.isEmpty()) {
		throw new ResourceNotFoundException("No candidates available");
	}
	Candidate winner=allCandidates.get(0);
	int totalVotes=0;
	for(Candidate candidate:allCandidates) {
		totalVotes+=candidate.getVoteCount();
	}
	ElectionResult result = new ElectionResult();
	result.setElectionName(electionName);
	result.setWinner(winner);
	result.setTotalVotes(totalVotes);
	
	
	return electionResultRepository.save(result);	
}

public List<ElectionResult> getAllResults(){
	return electionResultRepository.findAll();
}
}
