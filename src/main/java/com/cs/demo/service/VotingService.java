package com.cs.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cs.demo.entity.Candidate;
import com.cs.demo.entity.Vote;
import com.cs.demo.entity.Voter;
import com.cs.demo.exception.ResourceNotFoundException;
import com.cs.demo.exception.VoteNotAllowedException;
import com.cs.demo.repository.CandidateRepository;
import com.cs.demo.repository.VoteRepository;
import com.cs.demo.repository.VoterRepository;
@Service
public class VotingService {

	private VoteRepository voterepo;
	private CandidateRepository candidaterepo;
	private VoterRepository voterrepo;
	
	public VotingService(VoteRepository voterepo, CandidateRepository candidaterepo,VoterRepository voterrepo) {
		this.voterepo = voterepo;
		this.candidaterepo = candidaterepo;
		this.voterrepo = voterrepo;
	}
	
	@Transactional
	public Vote castVote(Long voterId, Long candidateId ) {
		if(!voterrepo.existsById(voterId)) {
			throw new ResourceNotFoundException("Voter not found with Id; "+voterId);
		}
		if(!candidaterepo.existsById(candidateId)) {
			throw new ResourceNotFoundException("Candidate not found with Id; "+candidateId);
		}
		Voter voter = voterrepo.findById(voterId).get();
		if(voter.isHasVoted()) {
			throw new VoteNotAllowedException("Voter Id: " +voterId+ "has already casted vote");
		}
		Candidate candidate=candidaterepo.findById(candidateId).get();		
		Vote vote = new Vote();
		vote.setVoter(voter);
		vote.setCandidate(candidate);
	//	voterepo.save(vote);
		
		candidate.setVoteCount(candidate.getVoteCount()+1);
		candidaterepo.save(candidate);
		voter.setVote(vote);
		voter.setHasVoted(true);
		voterrepo.save(voter);
		return vote;
		
	}

	
	public List<Vote>getAllVotes(){
		return voterepo.findAll();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
