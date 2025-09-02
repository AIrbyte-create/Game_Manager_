package com.example.game_manager;

import com.example.game_manager.io.FIleAccess;
import com.example.game_manager.pojos.Game;
import com.example.game_manager.pojos.Multiplayer_Game;
import com.example.game_manager.pojos.SinglePlayer_Game;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DataController {
    private List<Game> allgames;
    private ObservableList<Game> shownGames;
    private String lastFilter;
    public static final String FILTER_ALL = "ALL";
    public static final String FILTER_Multiplayer = "Multiplayer";
    public static final String FILTER_Singleplayer = "Singleplayer";

    public static final String SORT_ASCENDING = "ASCENDING";
    public static final String SORT_DESCENDING = "DESCENDING";


    public DataController() {
        this.allgames = new ArrayList<>();
        //this.allgames = FIleAccess.loadAllGames();
        this.shownGames = FXCollections.observableArrayList();
        this.lastFilter = FILTER_ALL;
        //this.shownGames.addAll(this.allgames);
        filterGames(lastFilter);

    }

    public void update(){
        // wurde von Datacontroller aud update übertragen um load CSV funktionalität zu geben
        this.shownGames.clear(); // Fehler behoben das unendlich viele games spawnen konnten (:
        this.allgames = FIleAccess.loadAllGames();
        this.shownGames.addAll(this.allgames);
    }

    public void addGame(Game game) {
        this.allgames.add(game);
        this.shownGames.add(game);
        this.filterGames(lastFilter);
    }

    public boolean gameExist(Game game) {
        return this.allgames.contains(game);
    }

    public void sortGames(String option) {
        // Sortieren funktioniert nicht
        if (option.equals(SORT_ASCENDING)) {
            Collections.sort(this.shownGames);
        } else {
            // TODO fix the problem with sortting (Behoben)
            this.shownGames.sort(new Comparator<Game>() {
                @Override
                public int compare(Game o1, Game o2) {
                    return o1.getPlayerCount() - o2.getPlayerCount();
                }
            });
        }
    }

    public void filterGames(String option) {
        this.lastFilter = option;
        this.shownGames.clear();

        if (option.equals(FILTER_ALL)) {
            this.shownGames.addAll(this.allgames);
        } else if (option.equals(FILTER_Singleplayer)) {
            for (Game game : this.allgames) {
                if (game instanceof SinglePlayer_Game) {
                    this.shownGames.add(game);
                }
            }

        } else if (option.equals(FILTER_Multiplayer)){
            for (Game game : this.allgames) {
                if (game instanceof Multiplayer_Game) {
                    this.shownGames.add(game);
                }
            }
        }

    }

    public void updateGame(Game game){
        int idx = this.allgames.indexOf(game);

        this.allgames.set(idx, game);

        this.filterGames(this.lastFilter);
    }

    public void removeGame(Game game){
        allgames.remove(game);
        filterGames(lastFilter);
    }

    public ObservableList<Game> getShownGames() {
        return shownGames;
    }
}
