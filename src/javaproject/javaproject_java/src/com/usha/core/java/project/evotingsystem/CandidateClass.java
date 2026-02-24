package com.usha.core.java.project.evotingsystem;

public class CandidateClass {
	 private int id;
	    private String name;
	    private int voteCount;

	    public CandidateClass(int id, String name) {
	        this.id = id;
	        this.name = name;
	        this.voteCount = 0;
	    }

		public int getId() {
			return id;
		}

		public String getName() {
			return name;
		}

		public int getVoteCount() {
			return voteCount;
		}
		public void addVote() {
	        voteCount++;
	    }

}
