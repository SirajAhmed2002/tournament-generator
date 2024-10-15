package Configurations.TournamentModes;

import Domain.Match;
import Persons.Participant;

import java.util.ArrayList;

public interface TournamentMode {
    void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches);
    void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties);
}