package main.java.com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import java.util.ArrayList;

public class KO extends com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode {

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
        winners.clear();
        for (Match match : parties) {
            if (match.getParticipant1Score() > match.getParticipant2Score()) {
                winners.add(match.getParticipant1());
            } else {
                winners.add(match.getParticipant2());
            }
        }
        createMatches(winners, matchesWinners);
    }
}
