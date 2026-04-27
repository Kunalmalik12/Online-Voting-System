package com.cs.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cs.demo.entity.Candidate;
import com.cs.demo.entity.Vote;
import com.cs.demo.exception.ResourceNotFoundException;
import com.cs.demo.repository.CandidateRepository;

@Service
public class CandidateService {

	private CandidateRepository candidateRepository;
@Autowired
	public CandidateService(CandidateRepository candidateRepository) {
		this.candidateRepository = candidateRepository;
	}
	
  public Candidate addCandidate(Candidate candidate) {
	return candidateRepository.save(candidate);
}

public List<Candidate>getAllCandidates(){
	return candidateRepository.findAll();
}

public Candidate getCandidateById(Long id) {
	Candidate candidate=candidateRepository.findById(id).orElse(null);
	if(candidate==null) {
		throw new ResourceNotFoundException("Candidate with id: "+id+ "not found");
	}
	return candidate;
}

public Candidate updateCandidate(Long id, Candidate updateCandidate) {
	Candidate candidate=getCandidateById(id);
	if(updateCandidate.getName()!=null) {
		candidate.setName(updateCandidate.getName());
	}
	
	if(updateCandidate.getParty()!=null) {
		candidate.setParty(updateCandidate.getParty());
	}
	return candidateRepository.save(candidate);
}

public void deleteCandidate(Long id) {
	Candidate  candidate = getCandidateById(id);
	List<Vote>votes=candidate.getVote();
	for(Vote v:votes) {
		v.setCandidate(null);
	}
	candidate.getVote().clear();
	candidateRepository.delete(candidate);
}

















}
