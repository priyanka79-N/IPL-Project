package com.ipl.controller;

import java.util.List;

import com.ipl.entity.players;
import com.ipl.service.playerSerivice;

public class playerController {

	public static void main(String[] args) {
		
		playerSerivice service=new playerSerivice();
		 players p1=new  players("Virat",19,"Batsman",8000,4,"RCB");

		 service.addplayers(p1);
		 
		 List<players>allplayers=service.getAllplayers();
		 System.out.println("All players");
		 allplayers.forEach(System.out::println);
		 
		 
		 List<players>cskplayers=service.getplayersByTeam("CSK");
		 System.out.println("CSK Players");
		 cskplayers.forEach(System.out::println);
		 
		 
	}

}
