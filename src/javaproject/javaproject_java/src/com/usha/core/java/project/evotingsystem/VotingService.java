package com.usha.core.java.project.evotingsystem;

import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;


public class VotingService {

	private Map<String, UserClass> users = new HashMap<>();
    private Map<Integer, CandidateClass> candidates = new HashMap<>();
    
    public VotingService() {
        candidates.put(1, new CandidateClass(1, "Candidate A"));
        candidates.put(2, new CandidateClass(2, "Candidate B"));
        candidates.put(3, new CandidateClass(3, "Candidate C"));
    }
    private String encrypt(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance(VotingConstants.SHA_256);
            byte[] hash = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return null;
        }
    }
    public boolean register(String username, String password) {
        if (users.containsKey(username)) {
            System.out.println(VotingConstants.REGISTERED_USER);
            return false;
        }
        String hashedPassword = encrypt(password);
        users.put(username, new UserClass(username, hashedPassword));
        System.out.println(VotingConstants.REGISTRATION);
        return true;
    }
    public UserClass login(String username, String password) {
    	UserClass user = users.get(username);
        if (user == null) {
            System.out.println(VotingConstants.NOT_GET_USER);
            return null;
        }
        if (user.getPassword().equals(encrypt(password))) {
            System.out.println(VotingConstants.LOGIN_SUCCESS);
            return user;
        } else {
            System.out.println(VotingConstants.INVALID_PASWWORD);
            return null;
        }
    }

    public void displayCandidates() {
        candidates.values().forEach(c ->
                System.out.println(c.getId() + ". " + c.getName()));
    }

    public void vote(UserClass user, int candidateId) {
        if (user.Hasvoted()) {
            System.out.println(VotingConstants.EXISTED_VOTE);
            return;
        }
        CandidateClass candidateclass = candidates.get(candidateId);
        if (candidateclass != null) {
        	candidateclass.addVote();
            user.setvoted(true);
            System.out.println(VotingConstants.VOTE_SUBMIT_SUCCESS);
        } else {
            System.out.println(VotingConstants.INVALID_CANDIDATE);
        }
    }

    public void displayResults() {
        System.out.println("\n"+VotingConstants.ELECTION_RESULT);
        candidates.values().forEach(c ->
                System.out.println(c.getName() + " -> " + c.getVoteCount() + " votes"));
    }
}

	


