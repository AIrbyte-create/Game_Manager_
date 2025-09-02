package com.example.game_manager;

import com.example.game_manager.pojos.Game;
import com.example.game_manager.pojos.Multiplayer_Game;
import com.example.game_manager.pojos.SinglePlayer_Game;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class Controller {

    @FXML
    private Button btDelete;
    @FXML
    private ListView<Game> lvGames;
    @FXML
    private Button btLoadCSV;
    @FXML
    private TextField tfType;
    @FXML
    private TextField tfTitle;
    @FXML
    private Label Online_Popular_text;
    @FXML
    private TextField examplessold_tf;
    @FXML
    private TextField playercount_tf;
    @FXML
    private TextField Online_Pupular_tf;
    @FXML
    private TextField issoldout_tf;
    @FXML
    private TextField describtion_tf;
    @FXML
    private Button btSaveEdit;
    @FXML
    private Button btClearForm;


    private DataController dataController;

    public void initialize() {
        dataController = new DataController();

        lvGames.setItems(dataController.getShownGames());

        ContextMenu contextMenu = new ContextMenu();
        Menu filterMenu = new Menu("Filter");
        Menu sortMenu = new Menu("Sort");

        MenuItem itemFilterMultiplayer = new MenuItem("Multiplayer");
        MenuItem itemFilterSinglePlayer = new MenuItem("Singleplayer");

        filterMenu.getItems().addAll(itemFilterMultiplayer, itemFilterSinglePlayer);


        MenuItem itemSortAsc = new MenuItem("ASC (Title)");
        MenuItem itemSortDesc = new MenuItem("DESC (Title)");
        sortMenu.getItems().addAll(itemSortAsc, itemSortDesc);

        contextMenu.getItems().addAll(filterMenu, sortMenu);

        lvGames.setOnMouseReleased(mouseEvent -> {
            if (mouseEvent.isPopupTrigger()) {
                contextMenu.show(lvGames, mouseEvent.getScreenX(), mouseEvent.getScreenY());
            } else {
                contextMenu.hide();
            }
        });
        itemFilterMultiplayer.setOnAction(actionEvent -> {
            dataController.filterGames("Multiplayer");
        });

        itemFilterSinglePlayer.setOnAction(actionEvent -> {
            dataController.filterGames("Singleplayer");
        });

        itemSortAsc.setOnAction(actionEvent ->
                        dataController.sortGames("ASCENDING")
                // TODO Problem mit Sortieren (Behoben)
        );

        itemSortDesc.setOnAction(actionEvent ->
                dataController.sortGames(("Descending")));

        btLoadCSV.setOnAction(actionEvent -> {
            dataController.update();
        });

        lvGames.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Game>() {

            @Override
            public void changed(ObservableValue<? extends Game> observableValue, Game game, Game t1) {
                // Todo Vertauschung von t1 und game beheben    (Behoben)
                // Todo erst beim zweiten Element wird erst die Textfielder aktualisiert
                if (game != null) {
                    tfTitle.setText(t1.getTitle());
                    describtion_tf.setText(t1.getDescription());
                    issoldout_tf.setText(String.valueOf(t1.getisSoldOut()));
                    examplessold_tf.setText(String.valueOf(t1.getExemplaresSold()));
                    playercount_tf.setText(String.valueOf(t1.getPlayerCount()));
                    String type;

                    if (t1 instanceof Multiplayer_Game) {
                        type = "Multiplayer";
                        Online_Popular_text.setText("Player currently online:");
                    } else {
                        type = "Singleplayer";
                        Online_Popular_text.setText("Is popular?");
                        //Online_Pupular_tf.setText();  Wie bekomme ich das getISPopular her?
                    }
                    tfType.setText(type);

                }
            }


        });

        btClearForm.setOnAction(actionEvent -> {
            clearAll();
        });

        btSaveEdit.setOnAction(actionEvent -> {
            onAdd();
        });


        btDelete.setOnAction(actionEvent -> {
            onDelete();
        });

        tfType.textProperty().addListener((obs, old, nw) -> {
            if (tfType.getText().startsWith("Multi")) {
                Online_Popular_text.setText("Player online");
            } else if (tfType.getText().startsWith("Single")) {
                Online_Popular_text.setText("Is popular");
            }
        });

    }


    public void clearAll() {
        tfTitle.setText("");
        describtion_tf.setText("");
        tfType.setText("");
        issoldout_tf.setText("");
        examplessold_tf.setText("");
        playercount_tf.setText("");
    }



    private void onDelete() {
        Game selected = lvGames.getSelectionModel().getSelectedItem(); // TODO warum bekomme ich hier ein Object und kein Game (Behoben)
        if(selected == null){
            Error("Please click on a thing","Please click on a thing");
        }
        dataController.removeGame(selected);
    }

    private void Error(String title, String message) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
        errorAlert.setTitle(title);
        errorAlert.setHeaderText(message);
        errorAlert.showAndWait();


    }


    public void onAdd() {
        try {
            String type = tfType.getText().trim();
            String title = tfTitle.getText().trim();
            String describtion = describtion_tf.getText().trim();
            Boolean isSoldout = Boolean.valueOf(issoldout_tf.getText().trim());
            int examplessold = Integer.parseInt(examplessold_tf.getText().trim());
            int playercount = Integer.parseInt(playercount_tf.getText().trim());
            int playeronline = 0;
            boolean ispopular = false;

            if (Online_Popular_text.getText().equals("Player currently online:")) {
                playeronline = Integer.parseInt(Online_Pupular_tf.getText().trim());

            } else {
                ispopular = Boolean.parseBoolean(Online_Pupular_tf.getText().trim());
            }


            if (type.startsWith("Multi")) {
                Multiplayer_Game multiplayerGame = new Multiplayer_Game(title, describtion, isSoldout, examplessold, playercount, playeronline);
                dataController.addGame(multiplayerGame);
            }

            if (type.startsWith("Single")) {
                SinglePlayer_Game singlePlayerGame = new SinglePlayer_Game(title, describtion, isSoldout, examplessold, playercount, ispopular); // TODO    (Behoben)
                dataController.addGame(singlePlayerGame);
            }
        } catch (NumberFormatException e) {
            Error("Please fill out all fields correctly", "Please fill out all Fields correctly!");
        }

    }


}