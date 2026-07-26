package com.ipl.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ipl.entity.players;
import com.ipl.utility.DBConnection;

public class playerDao {

	public int insertplayer(players p) {
		int status=0;
		String sql="INSERT INTO players(name, jrno, role, runs, wickets, team) VALUES(?,?,?,?,?,?)";
try
		(Connection conn=DBConnection.getConnection();
		PreparedStatement pst = conn.prepareStatement(sql)){
			    pst.setString(1, p.getName());
	            pst.setInt(2, p.getJrno());
	            pst.setString(3, p.getRole());
	            pst.setInt(4, p.getRuns());
	            pst.setInt(5, p.getWickets());
	            pst.setString(6, p.getTeam());
	            
	            status=pst.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return status;
		
	}
	 public List<players> getAllPlayers() {
	        List<players> list = new ArrayList<>();
	        String sql = "SELECT * FROM players";

	        try (Connection conn = DBConnection.getConnection();
	             Statement st = conn.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {

	            while (rs.next()) {
	                players p = new players(
	                  
	                    rs.getString("name"),
	                    rs.getInt("jrno"),
	                    rs.getString("role"),
	                    rs.getInt("runs"),
	                    rs.getInt("wickets"),
	                    rs.getString("team")
	                );
	                list.add(p);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }

	    // Fetch Players by Team
	    public List<players> getPlayersByTeam(String teamName) {
	        List<players> list = new ArrayList<>();
	        String sql = "SELECT * FROM players WHERE team = ?";

	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement pst = conn.prepareStatement(sql)) {

	            pst.setString(1, teamName);
	            ResultSet rs = pst.executeQuery();

	            while (rs.next()) {
	            	players p = new players(
	                    rs.getString("name"),
	                    rs.getInt("jrno"),
	                    rs.getString("role"),
	                    rs.getInt("runs"),
	                    rs.getInt("wickets"),
	                    rs.getString("team")
	                );
	                list.add(p);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
		
	}
