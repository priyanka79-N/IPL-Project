package com.ipl.service;

import java.util.List;

import com.ipl.dao.playerDao;
import com.ipl.entity.players;

public class playerSerivice {

private playerDao dao= new playerDao();
	public int addplayers(players p) {
		
		return dao.insertplayer(p);
		
	}

	public List<players> getAllplayers() {
		
		return dao.getAllPlayers();
	}

	public List<players> getplayersByTeam(String string) {
		
		return dao.getPlayersByTeam(string);
	}
	

}
