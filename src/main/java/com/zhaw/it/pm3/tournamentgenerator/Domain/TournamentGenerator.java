package Domain;


import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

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
