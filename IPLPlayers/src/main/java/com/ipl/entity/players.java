package com.ipl.entity;

public class players {
	private String name;
	private int jrno;
	private String role;
	private int runs;
	private int wickets;
	private String team;
	public players() {
		super();
	}
	public players(String name, int jrno, String role, int runs, int wickets, String team) {
		super();
		this.name = name;
		this.jrno = jrno;
		this.role = role;
		this.runs = runs;
		this.wickets = wickets;
		this.team = team;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getJrno() {
		return jrno;
	}
	public void setJrno(int jrno) {
		this.jrno = jrno;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getRuns() {
		return runs;
	}
	public void setRuns(int runs) {
		this.runs = runs;
	}
	public int getWickets() {
		return wickets;
	}
	public void setWickets(int wickets) {
		this.wickets = wickets;
	}
	public String getTeam() {
		return team;
	}
	public void setTeam(String team) {
		this.team = team;
	}
	@Override
	public String toString() {
		return "players [name=" + name + ", jrno=" + jrno + ", role=" + role + ", runs=" + runs + ", wickets=" + wickets
				+ ", team=" + team + "]";
	}
	
	

}
