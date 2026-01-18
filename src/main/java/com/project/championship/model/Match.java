package com.project.championship.model;

public class Match {
    private final Team team1;
    private final Team team2;
    private final Team winner;

    private final int goalsTeam1;
    private final int goalsTeam2;

    private String redCard = "" ;
    private String autogoal = "" ;

    public Match(Team team1, Team team2, int goalsTeam1, int goalsTeam2 , Team winner) {
        this.team1 = team1;
        this.team2 = team2;
        this.goalsTeam1 = goalsTeam1;
        this.goalsTeam2 = goalsTeam2;
        this.winner = winner;
    }

    public void addRedCard(String playerName, Team team) {
      redCard = playerName + " ( " + team.getName() + " ) ";
    }
    public void addAutogoal(String playerName, Team team) {
        autogoal = playerName + " (" + team.getName() + ")";
    }

    public void showResult() {
        System.out.println(team1.getName() + " vs " + team2.getName() +
                " : " + goalsTeam1 + " - " + goalsTeam2);

        System.out.println(" Winner is " + winner.getName());
        if (!redCard.isEmpty()) {
            System.out.println(" Red card : " + redCard);
        }
        if (!autogoal.isEmpty()) {
            System.out.println(" Autogoal : " + autogoal);
        }
    }

    public Team getWinner() {
        return winner;
    }
}

