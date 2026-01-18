package com.project.championship.controller;

import java.util.List;
import com.project.championship.model.Match;
import com.project.championship.model.WorldCupTeam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

    public class ChampionshipController {

    @GetMapping("/championship")
    public String championship() {

    WorldCupTeam romania = new WorldCupTeam("Romania");
    WorldCupTeam england = new WorldCupTeam("England");
    WorldCupTeam france = new WorldCupTeam("France");
    WorldCupTeam argentina = new WorldCupTeam("Argentina");

    Match semi1 = new Match(romania, england, 3, 2, romania);
    Match semi2= new Match(france, argentina, 4 , 3 , france );
    Match finalMatch = new Match(romania, france, 2, 1, romania);

    finalMatch.addRedCard("Pintili", romania);
    finalMatch.addAutogoal("Mbappe", france);

    List<Match> matches = List.of(semi1, semi2, finalMatch);

    int winRomania = (int) matches.stream().filter(m -> m.getWinner().getName().equals("Romania")).count();

    return "Champion : Romania | Romania wins : " + winRomania
            + " | Romania's national team celebrates by singing and dancing along to Made in Romania!" ;

    }
}
