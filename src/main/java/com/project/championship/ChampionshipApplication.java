package com.project.championship;

import com.project.championship.model.Match;
import com.project.championship.model.WorldCupTeam;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ChampionshipApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChampionshipApplication.class, args);
	}

	@Bean
	CommandLineRunner run() {
		return args -> {

			System.out.println("World Cup Champion");
			WorldCupTeam romania = new WorldCupTeam("Romania");
			WorldCupTeam england = new WorldCupTeam("England");
			WorldCupTeam france = new WorldCupTeam("France");
			WorldCupTeam argentina = new WorldCupTeam("Argentina");

			/* the semi-final */

			Match semi1= new Match(romania,england,3, 2, romania);
			Match semi2= new Match(france,argentina,4,3, france);

			semi1.showResult();
			semi2.showResult();

			/* the final */

			Match lastMatch= new Match(romania,france,2,1, romania);
			lastMatch.addRedCard ( "Pintili" , romania) ;
			lastMatch.addAutogoal( "Mbappe", france ) ;

			lastMatch.showResult();
			System.out.println("The champion is : " + romania.getName());
			System.out.println("Romania's national team celebrates by singing and dancing along to Made in Romania!");
		};
	}
}