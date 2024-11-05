package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import java.util.ArrayList;
import java.util.Comparator;

public class Swiss implements TournamentMode {

    @Override public String toString(){
        return "Swiss";
    }


//merged

//    @Override
//    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
//        winners.clear();
//        losers.clear();
//        tie.clear();
//        for (Match match : parties) {
//            if (match.getParticipant1Score() == match.getParticipant2Score()) {
//                updateMatch(match, match.getParticipant1Score(), match.getParticipant2Score());
//                tie.add(match.getParticipant1());
//                tie.add(match.getParticipant2());
//            } else if (match.getParticipant1Score() > match.getParticipant2Score()) {
//                updateMatch(match, match.getParticipant1Score() + 1, match.getParticipant2Score());
//                winners.add(match.getParticipant1());
//                losers.add(match.getParticipant2());
//            } else {
//                updateMatch(match, match.getParticipant1Score(), match.getParticipant2Score() + 1);
//                winners.add(match.getParticipant2());
//                losers.add(match.getParticipant1());
//            }
//        }
//
//        matchesWinners.clear();
//        createMatches(winners, matchesWinners);
//        matchesLosers.clear();
//        createMatches(losers, matchesLosers);
//        matchesTie.clear();
//        createMatches(tie, matchesTie);
//    }

//    private void afterNumberOfNextRoundsSingleElimination(ArrayList<Participant> participants, ArrayList<Match> matches) {
//        KO koMode = new KO();
//
//        while (winners.size() > 1) {
//            koMode.playNextRound(participants, matches);
//        }
//    }
}
