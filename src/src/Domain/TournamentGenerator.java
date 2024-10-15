package Domain;

import Configurations.TournamentModes.TournamentMode;
import Persons.Participant;

import java.util.ArrayList;

public class TournamentGenerator {
    private TournamentTree tournamentTree;
    private TournamentMode tournamentMode;
    private ArrayList<Participant> participants;
    private int numberOfParticipants;

    public TournamentGenerator(TournamentMode tournamentMode, ArrayList<Participant> participants) {
        this.tournamentMode = tournamentMode;
        this.participants = participants;
        this.numberOfParticipants = participants.size();
    }

    public TournamentTree createTournamentTree() {
        tournamentTree = new TournamentTree(participants, tournamentMode);
        return tournamentTree;
    }

}
