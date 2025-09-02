package com.example.game_manager.io;

import com.example.game_manager.pojos.Game;
import com.example.game_manager.pojos.Multiplayer_Game;
import com.example.game_manager.pojos.SinglePlayer_Game;

import java.io.*;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FIleAccess {
    // Path.of
    private static final Path FILE_PATH = Path.of(
            System.getProperty("user.dir"),
            "src",
            "main",
            "resources",
            "data",
            "game.csv"
    );

    public static List<Game> loadAllGames() {
        List<Game> games = new ArrayList<>();
        try {

            FileReader fr = new FileReader(FILE_PATH.toFile());
            BufferedReader br = new BufferedReader(fr);
            br.readLine(); // Erste Line weg
            String line;
            while((line = br.readLine() ) != null){
                String words[] = line.split(";");
                if(words[0].startsWith("Multiplayer")){
                    Multiplayer_Game multiplayerGame = new Multiplayer_Game(line);
                    games.add(multiplayerGame);

                }
                if(words[0].startsWith("Singleplayer")){
                    SinglePlayer_Game singlePlayerGame = new SinglePlayer_Game(line);
                    games.add(singlePlayerGame);

                }

            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
            // TODO Error Handling
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return games;
    }


    public static void main(String[] args) {
        // Testen
        FIleAccess fIleAccess = new FIleAccess();
        List<Game> test = new ArrayList<>();
        test = FIleAccess.loadAllGames();

        System.out.println(test.get(0).toString());
        System.out.println(test.get(1).toString());

    }


}
