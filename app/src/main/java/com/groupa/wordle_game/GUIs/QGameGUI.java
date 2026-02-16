/*
 * Course: SWE 2710 - 111
 * Term: Fall 2023
 * Wordle Game
 * Team: A
 * Created: 9/19/23
 *
 *  * Copyright 2023 Zach Rutkiewicz, Theodore Rett, Cody Steinmetz
 *
 *        Licensed under the Apache License, Version 2.0 (the "License");
 *        you may not use this file except in compliance with the License.
 *        You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *         Unless required by applicable law or agreed to in writing, software
 *        distributed under the License is distributed on an "AS IS" BASIS,
 *        WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *        See the License for the specific language governing permissions and
 *        limitations under the License.
 */

package com.groupa.wordle_game.GUIs;

import com.groupa.wordle_game.Controller;
import com.groupa.wordle_game.FileHandler;
import com.groupa.wordle_game.Guess;
import com.groupa.wordle_game.Letter;
import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.*;
import javafx.util.Duration;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/**
 * GUI set up for the game board
 */
public class QGameGUI {

    /**
     * Shake animation amount
     */
    public static final float SHAKE_AMOUNT = 10f;

    /**
     * Shake time
     */
    public static final int SHAKE_TIME = 50;

    /**
     * Animation time
     */
    public static final int ANIMATION_TIME = 200;

    /**
     * Angle
     */
    public static final int ANGLE = 90;

    /**
     * Scene of the QGAME
     */
    public static final int SCENE = 5;

    /**
     * Width of Box
     */
    public static final int WIDTH = 50;

    /**
     * Width of game
     */
    public static final int GAME_WIDTH = 140;

    /**
     * VBOX data
     */
    public static final int VBOX = 10;

    /**
     * Number of rows in a game
     */
    private static final int ROW_NUM = 6;

    /**
     * Number of rows displayed in a game
     */
    private static final int ROW_NUM_DISPLAY = 7;

    private static final ArrayList<Label> LETTER_BOXES_G_1 = new ArrayList<>();
    private static final ArrayList<Label> LETTER_BOXES_G_2 = new ArrayList<>();
    private static final ArrayList<Label> LETTER_BOXES_G_3 = new ArrayList<>();
    private static final ArrayList<Label> LETTER_BOXES_G_4 = new ArrayList<>();
    private static final ArrayList<ArrayList<Label>> LETTER_BOXES_BY_ROW = new ArrayList<>(
            Arrays.asList(LETTER_BOXES_G_1, LETTER_BOXES_G_2, LETTER_BOXES_G_3, LETTER_BOXES_G_4));

    private Controller controller;

    @FXML
    protected TextField seedField1;
    @FXML
    protected TextField seedField2;
    @FXML
    protected TextField seedField3;
    @FXML
    protected TextField seedField4;

    /**
     * Initializes the game GUI
     */
    public QGameGUI() {
    }

    /**
     * Gives an action to a virtual button press.
     * @param event pressing the key
     */
    public void pressKey(ActionEvent event){
        Button calledButton = (Button) event.getTarget();
        controller.qEnterLetter(calledButton.getText());
    }

    /**
     * Gives action to physical keys
     * @param event pressing physical key
     */
    public void physKeyPressed(KeyEvent event){
        KeyCode key = event.getCode();
        if(key.isLetterKey()) {
            controller.qEnterLetter(key.getChar());
        } else if (key == KeyCode.BACK_SPACE){
            controller.qEnterLetter("DEL");
        } else if (key == KeyCode.ENTER){
            controller.qEnterLetter("ENTER");
        }

    }

    public void setPrimaryController(Controller primaryController) {
        controller = primaryController;
    }

    /**
     * Creates the letter boxes as labels
     * @param wordLength Number of boxes per line
     */
    private void generateLetterBoxes(int wordLength){
        for (ArrayList<Label> letterBoxes : LETTER_BOXES_BY_ROW) {
            for (int i = 0; i < ROW_NUM; i++) {
                for (int j = 0; j < wordLength; j++) {
                    Label tempLetter = new Label();
                    tempLetter.getStyleClass().add("letterBox");
                    letterBoxes.add(tempLetter);
                }
            }
        }
    }

    /**
     * Displays all the letter entry boxes
     * @param wordLength Number of boxes per line
     * @param gameScene which scene to put them in
     */
    public void displayLetterBoxes(int wordLength, Scene gameScene) {
        generateLetterBoxes(wordLength);
        int game = 1;
        for (ArrayList<Label> letterBoxes : LETTER_BOXES_BY_ROW) {
            ArrayList<HBox> rows = new ArrayList<>();
            for (int i = 1; i < ROW_NUM_DISPLAY; i++) {
                rows.add((HBox) gameScene.lookup("#G" + game + "letterRow" + i));
            }

            for (int i = 0; i < letterBoxes.size(); i++) {
                rows.get(i / wordLength).getChildren().add(letterBoxes.get(i));
            }
            game++;
        }
    }

    /**
     * Shakes a word box on the screen with horizontal translation
     * @param row HBox to animate with shake
     */
    private void shakeRow(HBox row) {
        TranslateTransition shake = new TranslateTransition(Duration.millis(SHAKE_TIME), row);
        shake.setFromX(0f);
        shake.setByX(SHAKE_AMOUNT);
        shake.setCycleCount(4);
        shake.setAutoReverse(true);
        shake.setOnFinished(event -> row.setTranslateX(0)); // Reset to original position
        shake.play();
    }

    /**
     * Displays the active word
     * @param activeWord the current active word
     * @param row the row it's on
     * @param wordLength the length of the word
     * @param gameNum which game the active word is
     */
    public void displayActiveWord(String activeWord, int row, int wordLength, int gameNum){
        char[] chars = activeWord.toCharArray();
        ArrayList<Label> letterBoxes = LETTER_BOXES_BY_ROW.get(gameNum);
        int startIndex = row * wordLength;
        int endIndex = startIndex + wordLength;

        for (int i = startIndex; i < endIndex; i++) {
            int offset = i - startIndex;

            if (offset < chars.length) {
                letterBoxes.get(i).setText(String.valueOf(chars[offset]));
            } else {
                letterBoxes.get(i).setText("");
            }
        }
    }

    /**
     * Displays the guess
     * @param guess the current guess
     * @param row the current row of the game
     * @param gameNum which game is being played
     */
    public void displayGuess(Guess guess, int row, int gameNum){
        ArrayList<Letter> structure = guess.getGuessLetters();
        int animationTimeMs = ANIMATION_TIME;
        ArrayList<Label> letterBoxes = LETTER_BOXES_BY_ROW.get(gameNum);
        for(int i = 0; i < structure.size(); i++){
            Label labelBox = letterBoxes.get(row * structure.size() + i);
            Duration rotateDuration = Duration.millis((double) animationTimeMs /2);
            RotateTransition rt = new RotateTransition(rotateDuration, labelBox);
            Letter letter = structure.get(i);

            rt.setAxis(Rotate.X_AXIS);
            rt.setFromAngle(0);
            rt.setToAngle(ANGLE);
            rt.setDelay(Duration.millis(animationTimeMs * i));
            rt.setOnFinished(event -> {
                labelBox.setText(letter.character() + "");


                switch (letter.color()) {
                    case "Grey" -> labelBox.setStyle("-fx-background-color: #3a3a3a");
                    case "Green" -> labelBox.setStyle("-fx-background-color: green");
                    case "Yellow" -> labelBox.setStyle("-fx-background-color: #E6C94A");
                }
                Duration rotateDuration2 = Duration.millis((double) animationTimeMs /2);
                RotateTransition rt2 = new RotateTransition(rotateDuration2, labelBox);
                rt2.setAxis(Rotate.X_AXIS);
                rt2.setFromAngle(ANGLE);
                rt2.setToAngle(0);
                rt2.play();
            });
            rt.play();
        }
    }

    /**
     * Shakes invalid word and displays error message
     * @param gameScene the scene from which to retrieve the letter row and display the window
     * @param row the index of the row of letters to be selected
     * @param gameNum which game being played
     */
    public void displayInvalidWord(Scene gameScene, int row, int gameNum){
        shakeRow((HBox) gameScene.lookup("#G" + gameNum + "letterRow" + row));
    }

    /**
     * Creates popup error window with 1 second duration
     * @param scene the scene to center the error message around
     * @param message error message to be displayed in the window
     */
    public void displayErrorWindow(Scene scene, String message) {
        Stage errorWindow = new Stage();
        errorWindow.initModality(Modality.APPLICATION_MODAL);
        errorWindow.initStyle(StageStyle.TRANSPARENT);
        errorWindow.setWidth(GAME_WIDTH);
        errorWindow.setHeight(WIDTH);

        VBox layout = new VBox(VBOX);
        layout.setStyle("-fx-background-color: #fff; -fx-padding: 20;");
        layout.setAlignment(Pos.CENTER);

        Text errorMessage = new Text(message);
        errorMessage.setStyle("-fx-fill: black; -fx-font-size: 16;");
        layout.getChildren().add(errorMessage);

        Scene errorScene = new Scene(layout);
        errorWindow.setScene(errorScene);

        double centerXPosition = scene.getWindow().getX() + scene.getWidth() / 2.0;
        double centerYPosition = scene.getWindow().getY() + scene.getHeight() / 2.0;

        errorWindow.setX(centerXPosition - errorWindow.getWidth() / 2.0);
        errorWindow.setY(centerYPosition - errorWindow.getHeight() / 2.0 - GAME_WIDTH);

        errorWindow.show();

        PauseTransition delay = new PauseTransition(Duration.seconds(1.0));
        delay.setOnFinished(e -> errorWindow.close());
        delay.play();
    }


    /**
     * Displays the menu bar and the user buttons
     * @param gameScene current scene
     */
    public void displayUserMenu(Scene gameScene) {
        displayAdminMenu(gameScene);
        gameScene.lookup("#vocabButton").setVisible(false);
        gameScene.lookup("#statsButton").setVisible(false);
    }

    /**
     * Displays the menu bar and the admin buttons
     * @param gameScene current scene
     */
    public void displayAdminMenu(Scene gameScene) {
        gameScene.lookup("#menuBar").setVisible(true);
        gameScene.lookup("#seedButton").setVisible(false);
        gameScene.lookup("#textTestButton").setVisible(false);
        gameScene.lookup("#aiButton").setVisible(false);
    }

    /**
     * Displays the menu bar and the tester buttons
     * @param gameScene current scene
     */
    public void displayTesterMenu(Scene gameScene) {
        gameScene.lookup("#menuBar").setVisible(true);

        gameScene.lookup("#vocabButton").setVisible(false);
        gameScene.lookup("#statsButton").setVisible(false);
    }

    /**
     * Displays the hint by setting the hint label
     */
    public void displayHint(){
        Scene gameScene = controller.getScenes()[SCENE];
        Label label = (Label) gameScene.lookup("#hintLabel");
        if(!label.getText().isEmpty()) {
            return; //Already has a hint
        }
        StringBuilder hint = new StringBuilder();
        ArrayList<String> seeds = controller.getSeedWords();
        for (String seed : seeds) {
            int index = (int) (Math.random() * seed.length());
            hint.append(index + 1).append(":").append(seed.charAt(index)).append("   ");
        }
        label.setText(hint.toString());
    }

    /**
     * Clears the hint by setting the hint label to empty
     * @param gameScene the scene of the hint
     */
    public void clearHint(Scene gameScene){
        Label label = (Label) gameScene.lookup("#hintLabel");
        label.setText("");
    }

    /**
     * Removes letter boxes
     * @param gameScene the scene the function is called for
     * @param wordLength the length of the words in game
     */
    public void nukeLetterBoxes(Scene gameScene, int wordLength){
        clearQLetterBoxes();
        int game = 1;
        for (ArrayList<Label> letterBoxes : LETTER_BOXES_BY_ROW) {
            ArrayList<HBox> rows = new ArrayList<>();
            for (int i = 1; i < ROW_NUM_DISPLAY; i++) {
                rows.add((HBox) gameScene.lookup("#G" + game + "letterRow" + i));
            }

            for (int i = 0; i < letterBoxes.size(); i++) {
                rows.get(i / wordLength).getChildren().remove(letterBoxes.get(i));
            }
            game++;
        }
    }

    /**
     * Sets the vocab from a selected file
     * @param event JavaFX ActionEvent for creating fileChooser
     */
    public void setVocabFile(ActionEvent event){
        FileChooser fileChooser = new FileChooser();
        Window parentWindow = ((MenuItem) event.getTarget()).getParentPopup().getOwnerWindow();
        File file = fileChooser.showOpenDialog(parentWindow);
        controller.changeQVocab(file);

        Alert askValidFile = new Alert(Alert.AlertType.CONFIRMATION,
                "Would you like to add a valid words file?", ButtonType.YES, ButtonType.NO);
        askValidFile.showAndWait();

        if(askValidFile.getResult() == ButtonType.YES){
            int keepGoing;
            do{
                File validFile = fileChooser.showOpenDialog(parentWindow);
                FileHandler fileHandler = new FileHandler();
                if(fileHandler.isFileValid(validFile)){
                    keepGoing = controller.changeValidWords(validFile);

                    if(keepGoing == -1){
                        Alert emptyAlert = new Alert(Alert.AlertType.ERROR,
                                "This file results in an empty dictionary.",
                                ButtonType.OK, ButtonType.CANCEL);
                        emptyAlert.showAndWait();
                        if(emptyAlert.getResult() == ButtonType.CANCEL){
                            keepGoing = 1;
                        }

                    } else if(keepGoing == 0){
                        Alert invalidAlert = new Alert(Alert.AlertType.ERROR,
                                "The key words are not contained in this file.",
                                ButtonType.OK, ButtonType.CANCEL);
                        invalidAlert.showAndWait();
                        if(invalidAlert.getResult() == ButtonType.CANCEL){
                            keepGoing = 1;
                        }

                    }
                } else{
                    keepGoing = 0;
                    Alert invalidAlert = new Alert(Alert.AlertType.ERROR,
                            "Please enter a .txt file.",
                            ButtonType.OK, ButtonType.CANCEL);
                    invalidAlert.showAndWait();
                    if(invalidAlert.getResult() == ButtonType.CANCEL){
                        keepGoing = 1;
                    }
                }
            } while (keepGoing != 1);
        }
    }

    /**
     * Changes the word length of the game using a default dictionary
     */
    public void changeWordLength(){
        controller.changeGameLength(Objects.requireNonNull(getClass().getClassLoader().
                getResourceAsStream("words_alpha.txt")));
    }

    /**
     * Displays the vocab by printing to console
     */
    public void viewVocabFile(){
        controller.viewVocabFile();
    }

    /**
     * Displays user stats
     */
    public void viewUserStats(){
        //controller.displayUserStats();
    }

    /**
     * Displays admin stats
     */
    public void viewGlobalStats(){
        controller.displayAdminStats();
    }

    /**
     * Sets the seed word to the value of the seed field
     */
    public void setSeedWord(){
        if (!seedField1.getText().isEmpty()){
            controller.setQSeedWord(seedField1.getText(), 1);
        }
        if (!seedField2.getText().isEmpty()){
            controller.setQSeedWord(seedField2.getText(), 2);
        }
        if (!seedField3.getText().isEmpty()){
            controller.setQSeedWord(seedField3.getText(), 3);
        }
        if (!seedField4.getText().isEmpty()){
            controller.setQSeedWord(seedField4.getText(), 4);
        }
    }

    /**
     * Displays seed word using an alert window
     */
    public void viewSeedWord(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        ArrayList<String> words = controller.getSeedWords();
        alert.setTitle("Seed Word");
        alert.setHeaderText("Seed Word");
        StringBuilder content = new StringBuilder();
        for (int i = 0; i < words.size(); i++) {
            content.append("Game ").append(i + 1).append(": ").append(words.get(i)).append("\n");
        }
        alert.setContentText(content.toString());
        alert.show();
    }

    /**
     * Wrapper method for calling controller enterTestFile
     */
    public void enterTestFile(){
        //controller.enterTestFile();
    }

    /**
     * Wrapper method for calling controller outputTestFile
     */
    public void outputTestFile(){
        //controller.setOutputTestFile();
    }

    /**
     * Wrapper method for calling controller playAIGame
     */
    public void playAIGame(){
        controller.playAIGame();
    }


    /**
     * Clears letter boxes by setting their text to empty
     */
    public void clearQLetterBoxes() {
        for (ArrayList<Label> letterBoxes : LETTER_BOXES_BY_ROW) {
            for (Label box: letterBoxes) {
                box.setText("");
                box.setStyle("-fx-background-color: #121213;");
            }
        }
    }

    /**
     * Updates the keyboard with colors
     * @param gameScene javafx scene to grab key buttons from
     * @param letters list of letters used in the current game to update
     * @param gameNum the game number
     */
    public void updateKeyboard(Scene gameScene, ArrayList<Letter> letters, int gameNum) {
        for (Letter letter: letters) {
            char c = letter.character();
            Pane key = (Pane) gameScene.lookup("#key" + c + "Pane" + gameNum);
            switch (letter.color()) {
                case "Grey" -> key.setStyle("-fx-background-color: #3a3a3a");
                case "Green" -> key.setStyle("-fx-background-color: green");
                case "Yellow" -> key.setStyle("-fx-background-color: #E6C94A");
            }
        }
    }

    /**
     * Resets the background to all keyboard keys to light gray
     * @param scene javafx scene to grab key buttons from
     * @param usedLetters list of letters used in the current game to reset
     */
    public void clearKeyboard(Scene scene, ArrayList<Letter> usedLetters) {
        for (Letter letter : usedLetters) {
            for (int i = 1; i <= 4; i++) {
                Pane key = (Pane) scene.lookup("#key" + letter.character() + "Pane" + i);
                key.setStyle("-fx-background-color: #818384;");
            }
        }
    }

    /**
     * Get length of the text file
     * @return the length
     */
    public int getWordFileLength(){

        boolean keepGoing = true;
        int length = -1;

        Alert error = new Alert(Alert.AlertType.ERROR);
        error.setContentText("Must be a positive integer value.");

        do{
            TextInputDialog lengthPrompt = new TextInputDialog();
            lengthPrompt.setTitle("Length Entry");
            lengthPrompt.setContentText("Enter Dictionary Word Length");

            lengthPrompt.showAndWait();

            String raw = lengthPrompt.getEditor().getText();

            try{
                int num = Integer.parseInt(raw);

                if(num > 0){
                    length = num;
                    keepGoing = false;
                } else{
                    error.showAndWait();
                }

            } catch (NumberFormatException e){
                error.showAndWait();
            }
        } while (keepGoing);

        return length;
    }

    /**
     * Resets the letter boxes
     */
    public void resetLetterBoxes(){
        LETTER_BOXES_BY_ROW.clear();
        LETTER_BOXES_G_1.clear();
        LETTER_BOXES_G_2.clear();
        LETTER_BOXES_G_3.clear();
        LETTER_BOXES_G_4.clear();
        LETTER_BOXES_BY_ROW.add(LETTER_BOXES_G_1);
        LETTER_BOXES_BY_ROW.add(LETTER_BOXES_G_2);
        LETTER_BOXES_BY_ROW.add(LETTER_BOXES_G_3);
        LETTER_BOXES_BY_ROW.add(LETTER_BOXES_G_4);
    }

    /**
     * Displays an error with the program
     * @param alert the message displayed
     */
    public void showAlert(String alert){
        Alert error = new Alert(Alert.AlertType.ERROR);
        error.setContentText(alert);
        error.showAndWait();
    }
}
