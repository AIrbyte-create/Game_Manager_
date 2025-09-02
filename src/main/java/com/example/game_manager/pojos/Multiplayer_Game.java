package com.example.game_manager.pojos;

public class Multiplayer_Game extends  Game{
    private int playersCurrentlyOnline;

    public Multiplayer_Game(String title, String description, boolean isSoldOut, int exemplaresSold, int playerCount, int playersCurrentlyOnline) {
        super(title, description, isSoldOut, exemplaresSold, playerCount);
        this.playersCurrentlyOnline = playersCurrentlyOnline;
    }

    public int getPlayersCurrentlyOnline() {
        return playersCurrentlyOnline;
    }

    public Multiplayer_Game(String csv) {
        super(csv);
        //Gametype;Title;Description;IsSoldOut;PlayerCount;ExemplaresSold;playersCurrentlyOnline;isPopular
        String words[] = csv.split(";");
        this.playersCurrentlyOnline = Integer.parseInt(words[6]);
    }

    // TODO toString (Behoben)


    @Override
    public String toString() {
        return String.format("%s with over %s Online Players", super.toString(), playersCurrentlyOnline);
    }
}
