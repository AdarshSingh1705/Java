package dev.lpa;

import java.util.ArrayList;
import java.util.List;

record Affiliation(String name, String type, String countryCode){

    @Override
    public String toString(){
        return name + " (" + type + " in" + countryCode + " )";
    }
}

public class Team<T extends Player, S> {

    private String teamName;
    private List<T> teamMembers = new ArrayList<>();
    private int totalWins = 0;
    private int totalLosses = 0;
    private int totaTies = 0;
    private S affiliation;

    public Team(String teamName) {
        this.teamName = teamName;
    }

    public Team(String teamName, S affiliation){
        this.teamName = teamName;
        this.affiliation = affiliation;
    }

    public void addTeamMembers(T t){

        if(!teamMembers.contains(t)){
            teamMembers.add(t);
        }
    }

    public void listTeamMembers(){

        System.out.printf(teamName + " Roaster: ");
        System.out.println(affiliation == null ? "" : "AFFILIATION: "+ affiliation);
        for(T t : teamMembers){
            System.out.println(t.name());
        }
    }

    public int ranking(){
        return (totalLosses * 2) + totaTies + 1;
    }

    public String setScore(int ourScore, int theirScore){

        String message = "lost to";
        if(ourScore > theirScore){
            totalWins++;
            message = "beat";
        }else if(ourScore == theirScore){
            message = "tied";
        }else {
            totalLosses++;
        }
        return message;
    }

    @Override
    public String toString(){
        return teamName + " (Ranked " + ranking() + ")" ;
    }

}