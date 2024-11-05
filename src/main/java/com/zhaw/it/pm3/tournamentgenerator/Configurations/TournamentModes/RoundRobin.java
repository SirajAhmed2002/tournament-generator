package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import java.util.ArrayList;

public class RoundRobin extends TournamentMode {

    private int numberOfRounds = 0;

    public RoundRobin() {
        this.numberOfRounds = 0;
    }

//    @Override
//    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
//        rotateParticipants(participants);
//        numberOfRounds++;
//
//        if (numberOfRounds < participants.size() - 1) {
//            for (int i = 0; i < participants.size(); i++) {
//                for (int j = i + 1; j < participants.size(); j++) {
//                    parties.add(new Match(participants.get(i), participants.get(j)));
//                }
//            }
//        } else {
//            System.out.println("The tournament is over!");
//        }
//    }

    @Override
    public Match getMatchById(ArrayList<Match> matches, int matchId) {
        return matches.get(matchId);
    }

    private void rotateParticipants(ArrayList<Participant> participants) {
        Participant fixedParticipant = participants.get(0);
        for (int i = 1; i < participants.size(); i++) {
            Participant temp = participants.get(i);
            participants.set(i, participants.get(i + 1));
            participants.set(i + 1, temp);
        }
    }

    @Override public String toString(){
        return "Round Robin";
    }
}
