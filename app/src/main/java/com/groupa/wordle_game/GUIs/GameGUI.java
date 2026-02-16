/*
 * Course: SWE 2710 - 111
 * Term: Fall 2023
 * Wordle Game
 * Team: A
 * Created: 9/19/23
 *
 * Copyright 2023 Zach Rutkiewicz, Theodore Rett, Cody Steinmetz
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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.*;
import javafx.util.Duration;

import java.io.File;
import java.util.ArrayList;
import java.util.Objects;

/**
 * GUI set up for the game board
 */
public class GameGUI {

    /**
     * Number of rows in a game
     */
    public static final int ROW_NUM = 6;

    /**
     * Number of rows displayed in a game
     */
    public static final int ROW_NUM_DISPLAY = 7;

    /**
     * Animation Time for displaying letters
     */
    public static final int ANIMATION_TIME_MS = 200;

    /**
     * Shake animation time
     */
    public static final int SHAKE_ANIMATION_TIME_MS = 50;

    /**
     * Shake animation amount
     */
    public static final float SHAKE_AMOUNT = 10f;

    /**
     * Shake cycles
     */
    public static final int SHAKE_CYCLES = 4;

    /**
     * Right angle for animation
     */
    public static final int RIGHT_ANGLE = 90;

    /**
     * Error window height
     */
    public static final int ERROR_WINDOW_HEIGHT = 50;

    /**
     * Error window width
     */
    public static final int ERROR_WINDOW_WIDTH = 140;

    /**
     * Error window max amount
     */
    public static final int ERROR_WINDOW_MAX = 10;

    @FXML
    protected TextField seedField;

    private ArrayList<Label> letterBoxes = new ArrayList<>();

    private Controller controller;

    /**
     * Initializes the game GUI
     */
    public GameGUI() {

    }

    public void setPrimaryController(Controller primaryController) {
        controller = primaryController;
    }

    /**
     * Wrapper method for calling controller playAIGame
     */
    public void playAIGame(){
        controller.playAIGame();
    }

    /**
     * Wrapper method for calling controller enterTestFile
     */
    public void enterTestFile(ActionEvent event){
        FileChooser fileChooser = new FileChooser();
        Window parentWindow = ((MenuItem) event.getTarget()).getParentPopup().getOwnerWindow();
        File file = fileChooser.showOpenDialog(parentWindow);
        controller.enterTestFile(file);
    }

    /**
     * Wrapper method for calling controller outputTestFile
     */
    public void outputTestFile(){
        controller.setOutputTestFile();
    }

    /**
     * Changes the word length of the game using a default dictionary
     */
    public void changeWordLength(){
        controller.changeGameLength(Objects.requireNonNull(getClass().getClassLoader().
                getResourceAsStream("words_alpha.txt")));
    }

    /**
     * Gives an action to a virtual button press.
     * @param event pressing the key
     */
    public void pressKey(ActionEvent event){
        Button calledButton = (Button) event.getTarget();
        controller.enterLetter(calledButton.getText());
    }

    /**
     * Gives action to physical keys
     * @param event pressing physical key
     */
    public void physKeyPressed(KeyEvent event){
        KeyCode key = event.getCode();
        if(key.isLetterKey()) {
            controller.enterLetter(key.getChar());
        } else if (key == KeyCode.BACK_SPACE){
            controller.enterLetter("DEL");
        } else if (key == KeyCode.ENTER){
            controller.enterLetter("ENTER");
        }

    }

    /**
     * Creates the letter boxes as labels
     * @param wordLength Number of boxes per line
     */
    public void generateLetterBoxes(int wordLength){
        for (int i = 0; i < ROW_NUM; i++) {
            for (int j = 0; j < wordLength; j++) {
                Label tempLetter = new Label();
                tempLetter.getStyleClass().add("letterBox");
                letterBoxes.add(tempLetter);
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
        ArrayList<HBox> rows = new ArrayList<>();
        for (int i = 1; i < ROW_NUM_DISPLAY; i++) {
            rows.add((HBox) gameScene.lookup("#letterRow" + i));
        }

        for (int i = 0; i < letterBoxes.size(); i++){
            rows.get(i / wordLength).getChildren().add(letterBoxes.get(i));
        }
    }

    /**
     * Removes letter boxes from the display
     * @param gameScene the scene the function is called for
     * @param wordLength the length of the words in game
     */
    public void nukeLetterBoxes(Scene gameScene, int wordLength){
        clearLetterBoxes();
        ArrayList<HBox> rows = new ArrayList<>();
        for (int i = 1; i < ROW_NUM_DISPLAY; i++) {
            rows.add((HBox) gameScene.lookup("#letterRow" + i));
        }

        for (int i = 0; i < letterBoxes.size(); i++){
            rows.get(i / wordLength).getChildren().remove(letterBoxes.get(i));
        }
    }

    /**
     * Resets the letterboxes to an empty ArrayList
     */
    public void resetLetterBoxes(){
        letterBoxes = new ArrayList<>();
    }

    /**
     * Clears letter boxes by setting their text to empty
     */
    public void clearLetterBoxes() {
        for (Label box: letterBoxes) {
            box.setText("");
            box.setStyle("-fx-background-color: #121213;");
        }
    }

    /**
     * Displays the active word
     * @param activeWord the current active word
     * @param row the row it's on
     * @param wordLength the length of the word
     */
    public void displayActiveWord(String activeWord, int row, int wordLength){
        char[] chars = activeWord.toCharArray();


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
     * @param row the current row
     */
    public void displayGuess(Guess guess, int row){
        ArrayList<Letter> structure = guess.getGuessLetters();

        for(int i = 0; i < structure.size(); i++){
            Label labelBox = letterBoxes.get(row * structure.size() + i);
            Duration rotateDuration = Duration.millis(ANIMATION_TIME_MS/2.0);
            RotateTransition rt = new RotateTransition(rotateDuration, labelBox);
            Letter letter = structure.get(i);

            rt.setAxis(Rotate.X_AXIS);
            rt.setFromAngle(0);
            rt.setToAngle(RIGHT_ANGLE);
            rt.setDelay(Duration.millis(ANIMATION_TIME_MS * i));
            rt.setOnFinished(event -> {
                labelBox.setText(letter.character() + "");


                switch (letter.color()) {
                    case "Grey" -> labelBox.setStyle("-fx-background-color: #3a3a3a");
                    case "Green" -> labelBox.setStyle("-fx-background-color: green");
                    case "Yellow" -> labelBox.setStyle("-fx-background-color: #E6C94A");
                }
                Duration rotateDuration2 = Duration.millis(ANIMATION_TIME_MS/2.0);
                RotateTransition rt2 = new RotateTransition(rotateDuration2, labelBox);
                rt2.setAxis(Rotate.X_AXIS);
                rt2.setFromAngle(RIGHT_ANGLE);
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
     */
    public void displayInvalidWord(Scene gameScene, int row){
        shakeRow((HBox) gameScene.lookup("#letterRow" + row));
        displayErrorWindow(gameScene, "Invalid Entry");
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
        errorWindow.setWidth(ERROR_WINDOW_WIDTH);
        errorWindow.setHeight(ERROR_WINDOW_HEIGHT);

        VBox layout = new VBox(ERROR_WINDOW_MAX);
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
        errorWindow.setY(centerYPosition - errorWindow.getHeight() / 2.0 - ERROR_WINDOW_WIDTH);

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
        gameScene.lookup("#uncommonWordsButton").setVisible(false);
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
        gameScene.lookup("#uncommonWordsButton").setVisible(false);
        gameScene.lookup("#vocabButton").setVisible(false);
        gameScene.lookup("#statsButton").setVisible(false);
    }

    /**
     * Displays the hint by setting the hint label
     */
    public void displayHint(){
        Scene gameScene = controller.getScenes()[1];
        Label label = (Label) gameScene.lookup("#hintLabel");
        if(label.getText().length() > 0) {
            return; //Already has a hint
        }

        String seed = controller.getSeedWord();
        int index = (int) (Math.random() * seed.length());

        String hint = "Letter " + (index + 1) + " is a " + seed.charAt(index);

        label.setText(hint);

    }

    /**
     * Clears the hint by setting the hint label to empty
     * @param gameScene the scene of the game
     */
    public void clearHint(Scene gameScene){
        Label label = (Label) gameScene.lookup("#hintLabel");
        label.setText("");
    }

    /**
     * Sets the vocab from a selected file
     * @param event JavaFX ActionEvent for creating fileChooser
     */
    public void setVocabFile(ActionEvent event){
        FileChooser fileChooser = new FileChooser();
        Window parentWindow = ((MenuItem) event.getTarget()).getParentPopup().getOwnerWindow();
        File file = fileChooser.showOpenDialog(parentWindow);
        controller.changeVocab(file);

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
     * Prompts the user to enter the desired length of words from a text file
     * @return desired length of words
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
     * Displays an error with the program
     * @param alert the message displayed
     */
    public void showError(String alert){
        Alert error = new Alert(Alert.AlertType.ERROR);
        error.setContentText(alert);
        error.showAndWait();
    }

    /**
     * Displays an alert with the program
     * @param alert the message displayed
     */
    public void showAlert(String alert){
        Alert alertWindow = new Alert(Alert.AlertType.INFORMATION);
        alertWindow.setContentText(alert);
        alertWindow.showAndWait();
    }

    /**
     * Prints the vocab file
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
     * Displays uncommon words
     */
    public void viewUncommonWords() {
        controller.displayUncommonWords();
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
        controller.setSeedWord(seedField.getText());
    }

    /**
     * Displays seed word using an alert window
     */
    public void viewSeedWord(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Seed Word");
        alert.setHeaderText("Seed Word");
        alert.setContentText(controller.getSeedWord());
        alert.show();

    }

    /**
     * Updates the keyboard with colors
     * @param gameScene javafx scene to grab key buttons from
     * @param letters the list of used letters
     */
    public void updateKeyboard(Scene gameScene, ArrayList<Letter> letters) {
        for (Letter letter: letters) {
            char c = letter.character();
            Button key = (Button) gameScene.lookup("#key" + c);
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
            Button key = (Button) scene.lookup("#key" + letter.character());
            key.setStyle("-fx-background-color: #818384;");
        }
    }


    /**
     * Shakes a word box on the screen with horizontal translation
     * @param row HBox to animate with shake
     */
    private void shakeRow(HBox row) {
        TranslateTransition shake = new TranslateTransition(Duration.millis(
                SHAKE_ANIMATION_TIME_MS), row);
        shake.setFromX(0f);
        shake.setByX(SHAKE_AMOUNT);
        shake.setCycleCount(SHAKE_CYCLES);
        shake.setAutoReverse(true);
        shake.setOnFinished(event -> row.setTranslateX(0)); // Reset to original position
        shake.play();
    }
}