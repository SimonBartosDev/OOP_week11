package com.example.soccermanager;

import java.util.List;

public class TeamRepository extends Repository<Team> {

    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equalsIgnoreCase(league));
    }

    public List<Team> filterByCountry(String country) {
        return filter(team -> team.getCountry().equalsIgnoreCase(country));
    }
}