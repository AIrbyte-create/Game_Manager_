package com.example.game_manager.pojos;

public class SinglePlayer_Game extends Game{


    private boolean isPopular;

    public SinglePlayer_Game(String title, String description, boolean isSoldOut, int exemplaresSold, int playerCount, boolean isPopular) {
        super(title, description, isSoldOut, exemplaresSold, playerCount);
        this.isPopular = isPopular;
    }
    
    public SinglePlayer_Game(String csv) {
        super(csv);
        //Gametype;Title;Description;IsSoldOut;PlayerCount;ExemplaresSold;playersCurrentlyOnline;isPopular
        String words[] = csv.split(";");
        this.isPopular = Boolean.parseBoolean(words[7]);
    }

    public boolean getisPopular() {
        return isPopular;
    }

    // TODO toString

    @Override
    public String toString() {
        return String.format("%s  (today %s)", super.toString(), isPopular ? "very populare":"not pupulare"); // Erstes mal das ? verstanden
    }
}
