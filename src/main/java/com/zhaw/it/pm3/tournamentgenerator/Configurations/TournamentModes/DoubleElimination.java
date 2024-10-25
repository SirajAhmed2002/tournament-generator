package main.java.com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import java.util.ArrayList;

public class DoubleElimination extends com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode {

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
        winners.clear();
        losers.clear();
        for (Match match : parties) {
            if (!match.isPlayed()) {
                match.playMatch();
            }
            winners.add(match.getWinner());
            losers.add(match.getLoser());
        }
        createMatches(winners, matchesWinners);
        createMatches(losers, matchesLosers);
    }
}
