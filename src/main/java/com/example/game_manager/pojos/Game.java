package com.example.game_manager.pojos;

import java.util.Objects;

public class Game implements  Comparable<Game>{
    private String title;
    private String description;
    private boolean isSoldOut;
    private int  playerCount;
    private int exemplaresSold;

    public Game(String title, String description, boolean isSoldOut, int exemplaresSold, int playerCount) {
        this.title = title;
        this.description = description;
        this.isSoldOut = isSoldOut;
        this.exemplaresSold = exemplaresSold;
        this.playerCount = playerCount;
    }

    public Game(String csv) {
        //Gametype;Title;Description;IsSoldOut;PlayerCount;ExemplaresSold;playersCurrentlyOnline;isPopular
        String words[] = csv.split(";");
        this.title = words[1];
        this.description = words[2];
        this.isSoldOut = Boolean.parseBoolean(words[3]);
        this.exemplaresSold = Integer.parseInt(words[5]);
        this.playerCount =  Integer.parseInt(words[4]);

    }


    @Override
    public String toString() {
        return String.format("%s: %s",title,description);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;

    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean getisSoldOut() {
        return isSoldOut;
    }

    public void setSoldOut(boolean soldOut) {
        isSoldOut = soldOut;
    }


    public int getExemplaresSold() {
        return exemplaresSold;
    }

    public void setExemplaresSold(int exemplaresSold) {
        this.exemplaresSold = exemplaresSold;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    @Override
    public int compareTo(Game o) {
        return this.title.compareToIgnoreCase(o.title);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Game game = (Game) o;
        return Objects.equals(title, game.title) && Objects.equals(description, game.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, description);
    }

    public static void main(String[] args) {
        // Erste Probe
        // Game gtaV = new Game("GTAV", "Stunt Game",false,1200000);
        // System.out.println(gtaV);
    }



}
