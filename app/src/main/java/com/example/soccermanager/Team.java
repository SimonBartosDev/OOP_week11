package com.example.soccermanager;

public class Team implements SoccerEntity {
    private String name;
    private String country;
    private String league;
    private String stadium;
    private int foundedYear;

    public Team(String name, String country, String league, String stadium, int foundedYear) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be null or empty");
        }
        this.name = name;
        this.country = country;
        this.league = league;
        this.stadium = stadium;
        this.foundedYear = foundedYear;
    }

    @Override
    public String getId() { return name + "_" + country; }

    @Override
    public String getName() { return name; }

    public String getCountry() { return country; }
    public String getLeague() { return league; }
    public String getStadium() { return stadium; }
    public int getFoundedYear() { return foundedYear; }

    @Override
    public String toString() { return name + " (" + country + ", " + league + ")"; }
}