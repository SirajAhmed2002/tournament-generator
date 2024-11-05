package com.zhaw.it.pm3.tournamentgenerator.Persons;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;


public class Administrator extends Person{

    private final UserRights userRights = UserRights.ADMIN;

    public Administrator(String name) {
        super(name);
    }

    @Override
    public String getName(){
        return super.getName();
    }

    @Override
    public void setName(String name){
        super.setName(name);
    }

    @Override
    public String toString(){
        return super.toString();
    }

    @Override
    public UserRights getUserRights(){
        return userRights;
    }

    public void registerParticipant(Player player, Team team){
        team.addPlayer(player);
        System.out.println("Player " + player.getName() + " has been registered to team " + team.getName()); // This Line is here to check if the method is called
    }

    public void changeMatchResult(int loserPoints, int winnerPoints, Match match){
        match.setTeam1Score(loserPoints);
        match.setTeam2Score(winnerPoints);
        match.setPlayed(true);
    }

    public Player getRegisteredPlayer(Team team, Player player){
        for (Player teamPlayer : team.getTeamMember()){
            if (teamPlayer.getName().equals(player.getName()) && teamPlayer.getId().equals(player.getId())){
                return player;
            }
        }
        return null;
    }

    public void removePlayer(Player player, Team team){
        team.removePlayer(player);
    }

    public void moveParticipant(Player player, Team team1, Team team2){
        team1.removePlayer(player);
        team2.addPlayer(player);
    }

    public void changePlayerName(Player player, String newName){
        player.setName(newName);
    }
}