package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import java.util.ArrayList;

public class KO implements TournamentMode {

    @Override public String toString(){
        return "KO";
    }
//can we make ko a superclass of double elimination and single elimination? or can we just delete it?

//    @Override
//    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
//        winners.clear();
//        for (Match match : parties) {
//            if (match.getParticipant1Score() > match.getParticipant2Score()) {
//                winners.add(match.getParticipant1());
//            } else {
//                winners.add(match.getParticipant2());
//            }
//        }
//        createMatches(winners, matchesWinners);
//    }
}
