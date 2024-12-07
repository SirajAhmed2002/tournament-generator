package com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes;

public class DoubleElimination extends TournamentMode {
    @Override public String toString(){
        return "Double Elimination";
    }
//    @Override
//    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
//        winners.clear();
//        losers.clear();
//        for (Match match : parties) {
//            if (match.getParticipant1Score() > match.getParticipant2Score()) {
//                winners.add(match.getParticipant1());
//                losers.add(match.getParticipant2());
//            } else {
//                winners.add(match.getParticipant2());
//                losers.add(match.getParticipant1());
//            }
//        }
//        createMatches(winners, matchesWinners);
//        createMatches(losers, matchesLosers);
//    }
}
