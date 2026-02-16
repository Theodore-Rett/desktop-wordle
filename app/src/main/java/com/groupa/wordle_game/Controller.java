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

package com.groupa.wordle_game;

import com.groupa.wordle_game.GUIs.GameGUI;
import com.groupa.wordle_game.GUIs.HomeGUI;
import com.groupa.wordle_game.GUIs.LoseGUI;
import com.groupa.wordle_game.GUIs.QGameGUI;
import com.groupa.wordle_game.GUIs.StatsGUI;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.HashSet;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Objects;

/**
 * Controls and connects all the parts of the wordle game
 */
public class Controller {

    private static final int DEFAULT_WORD_LENGTH = 5;
    private static final int MAX_GUESSES = 6;
    private static final int QGAME_SCENE = 5;
    private static final int GAME_SCENE = 1;
    private final HomeGUI homeGUI = new HomeGUI();
    private final GameGUI gameGUI = new GameGUI();
    private final LoseGUI loseGUI = new LoseGUI();
    private final QGameGUI qGameGUI = new QGameGUI();
    private final StatsGUI statsGUI = new StatsGUI();
    private Stats stats = null;
    private String activeWord;
    private boolean generatesTestFile;
    private int activeRow;
    private WordleGame wordleGame;
    private ArrayList<WordleGame> qWordleGames = new ArrayList<>();
    private final Users users;
    private User user;
    private final FileHandler fileHandler = new FileHandler();
    private Scene[] scenes;
    private Stage primaryStage;

    private int wordLength = DEFAULT_WORD_LENGTH;

    /**
     * Creates a controller to manage usage, sets GUI elements
     *
     * @param scenes       all available scenes
     * @param primaryStage main stage used
     */
    public Controller(Scene[] scenes, Stage primaryStage) {
        Dictionary.changeVocab(fileHandler.parseVocabText(
                Objects.requireNonNull(getClass().getClassLoader().
                        getResourceAsStream("wordle-full.txt")), DEFAULT_WORD_LENGTH));
        users = new Users();

        Dictionary.changeKeyWords(fileHandler.parseVocabText(
                Objects.requireNonNull(getClass().getClassLoader().
                        getResourceAsStream("wordle-official.txt")), DEFAULT_WORD_LENGTH));
        this.scenes = scenes;
        this.primaryStage = primaryStage;
        activeWord = "";
        activeRow = 0;
        stats = new Stats(users);
    }

    /**
     * This is a parameterless constructor for testing purposes.
     */
    public Controller(){
        Dictionary.changeVocab(fileHandler.parseVocabText(
                Objects.requireNonNull(getClass().getClassLoader().
                        getResourceAsStream("wordle-full.txt")), DEFAULT_WORD_LENGTH));
        users = new Users();

        Dictionary.changeKeyWords(fileHandler.parseVocabText(
                Objects.requireNonNull(getClass().getClassLoader().
                        getResourceAsStream("wordle-official.txt")), DEFAULT_WORD_LENGTH));
        activeWord = "";
        activeRow = 0;
    }

    /**
     * Starts the game
     */
    public void startGame() {
        activeRow = 0;
        if (user == null){
            user = new User("default", User.UserType.basic);
        }
        qWordleGames = null;
        wordleGame = new WordleGame(user, wordLength);
        displayLetterBoxes(wordLength);
        displayMenu();
    }

    /**
     * Starts the Qgame
     */
    public void qStartGame() {
        if (user == null){
            user = new User("default", User.UserType.basic);
        }
        populateQWordleGames();
        qDisplayLetterBoxes(wordLength);
        qDisplayMenu();
    }

    /**
     * Plays the game again. Resets the active word, row, hint,
     * keyboard, and letter boxes.
     */
    public void playAgain() {
        activeWord = "";
        activeRow = 0;
        clearKeyboard();
        clearLetterBoxes();
        updateScene("game");
        if (qWordleGames != null) {
            qWordleGames.clear();
            populateQWordleGames();
            clearQLetterBoxes();
            clearHint(scenes[QGAME_SCENE]);
            updateScene("qgame");
        } else {
            wordleGame = new WordleGame(user, wordLength);
            clearLetterBoxes();
            clearHint(scenes[GAME_SCENE]);
            updateScene("game");
        }
    }

    /**
     * Enter an individual letter
     * @param character the letter being entered
     */
    public void enterLetter(String character) {
        switch (character) {
            case "DEL" -> activeWord = activeWord.substring(0,
                    Math.max(0, activeWord.length() - 1));
            case "ENTER" -> {
                Guess guess = enterGuess(activeWord);
                if (guess != null) {
                    gameGUI.displayGuess(guess, activeRow);
                    if (wordleGame.isTargetWord(activeWord)) {
                        user.addGamePlayed();
                        if (generatesTestFile){
                            outputTestFile(wordleGame.getGuesses(), wordleGame.getWordOfDay());
                        }
                        win();
                        return;
                    } else if (wordleGame.getNumGuesses() == MAX_GUESSES) {
                        user.addGamePlayed();
                        user.addCurrentNumGuesses();
                        if (generatesTestFile){
                            outputTestFile(wordleGame.getGuesses(), wordleGame.getWordOfDay());
                        }
                        lose();
                        loseGUI.updateWord(wordleGame.getWordOfDay(), scenes[3]);
                        return;
                    }
                    activeRow++;
                    activeWord = "";
                    return;
                }
                gameGUI.displayInvalidWord(scenes[GAME_SCENE], activeRow + 1);
                return;
            }
            default -> activeWord += character;
        }

        activeWord = activeWord.substring(0, Math.min(activeWord.length(),
                wordleGame.getWordLength()));
        gameGUI.displayActiveWord(activeWord, activeRow, wordleGame.getWordLength());
    }

    /**
     * Enter an individual letter
     * @param character the letter being entered
     */
    public void qEnterLetter(String character) {
        switch (character) {
            case "DEL" -> activeWord = activeWord.substring(0,
                    Math.max(0, activeWord.length() - 1));
            case "ENTER" -> {
                int gameNum = 0;
                for(WordleGame game : qWordleGames) {
                    if (game.getSolved()) {
                        gameNum++;
                        continue;
                    }
                    Guess guess = qEnterGuess(activeWord, game, gameNum + 1);
                    if (guess != null) {
                        qGameGUI.displayGuess(guess, activeRow, gameNum);
                        gameNum++;
                        if (game.isTargetWord(activeWord)) {
                            game.setSolved(true);
                            if (qWordleGames.get(0).getSolved() && qWordleGames.get(1).getSolved()
                                    && qWordleGames.get(2).getSolved() && qWordleGames.get(3)
                                    .getSolved()) {
                                winQ();
                                return;
                            }
                        } else if (game.getNumGuesses() == MAX_GUESSES) {
                            loseQ();
                            String[] wordsOfDay = new String[4];
                            for(int i = 0; i < 4; i++) {
                                wordsOfDay[i] = qWordleGames.get(i).getWordOfDay();
                            }
                            loseGUI.updateWord(wordsOfDay, scenes[3]);
                            return;
                        }
                    } else {
                        for (int i = 0; i < 4; i++) {
                            if (!qWordleGames.get(i).getSolved()) {
                                qGameGUI.displayInvalidWord(
                                        scenes[QGAME_SCENE], activeRow + 1, i + 1);
                            }
                        }
                        qGameGUI.displayErrorWindow(scenes[QGAME_SCENE], "Invalid Entry");
                        return;
                    }
                }
                activeRow++;
                activeWord = "";
                return;
            }
            default -> activeWord += character;
        }

        activeWord = activeWord.substring(0, Math.min(activeWord.length(),
                qWordleGames.get(0).getWordLength()));
        for (int i = 0; i < 4; i++) {
            if (!qWordleGames.get(i).getSolved()) {
                qGameGUI.displayActiveWord(activeWord, activeRow,
                        qWordleGames.get(i).getWordLength(), i);
            }
        }
    }


    /**
     * Allows the user to enter their guess
     *
     * @param word the user's guess
     * @return the users guess word, or empty if invalid
     */
    public Guess enterGuess(String word) {
        if (Dictionary.isWordValid(word)) {
            Guess guess = wordleGame.enterGuess(word);
            updateKeyboard();
            user.addGuess(guess);
            if(users.retrieveUser("GLOBAL") == null){
                users.addUser(new User("GLOBAL"));
            }
            users.retrieveUser("GLOBAL").addGuess(guess);
            return guess;
        } else {
            return null;
        }
    }

    /**
     * Allows the user to enter their guess
     *
     * @param word the user's guess
     * @param game the current game
     * @param gameNum what number game being referred to
     * @return the users guess word, or empty if invalid
     */
    public Guess qEnterGuess(String word, WordleGame game, int gameNum) {
        if (Dictionary.isWordValid(word)) {
            Guess guess = game.enterGuess(word);
            qUpdateKeyboard(game, gameNum);
            return guess;
        } else {
            return null;
        }
    }



    /**
     * Changes both the words of day list and the valid words list.
     *
     * @param vocabFile the new vocab file
     * @throws RuntimeException when issue handling the input stream
     */
    public void changeVocab(File vocabFile) {
        if(fileHandler.isFileValid(vocabFile)){
            try {
                changeGameLength(new FileInputStream(vocabFile));
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        } else{
            gameGUI.showError("Please enter a .txt file");
        }
    }

    /**
     * Changes both the words of day list and the valid words list.
     *
     * @param vocabFile the new vocab file
     */
    public void changeQVocab(File vocabFile) {
        if(fileHandler.isFileValid(vocabFile)){

            int oldWordLength = wordLength;
            boolean keepGoing = true;

            do{
                wordLength = qGameGUI.getWordFileLength();

                ArrayList<String> words = fileHandler.parseVocabText(vocabFile, wordLength);

                if(!words.isEmpty()){
                    qGameGUI.nukeLetterBoxes(scenes[QGAME_SCENE], oldWordLength);
                    qGameGUI.resetLetterBoxes();

                    clearKeyboard();

                    qWordleGames.clear();
                    clearQLetterBoxes();
                    qStartGame();

                    Dictionary.changeVocab(words);
                    Dictionary.changeKeyWords(words);

                    for (WordleGame game : qWordleGames) {
                        game.setWordOfDay(Dictionary.getKeyWord().toUpperCase());
                    }
                    clearHint(scenes[QGAME_SCENE]);
                    keepGoing = false;
                } else{
                    qGameGUI.showAlert("That word length results in an empty dictionary.");
                }
            } while (keepGoing);
        } else{
            qGameGUI.showAlert("Please enter a .txt file");
        }
    }

    /**
     * Changes the length of the game
     *
     * @param vocabFile the new vocab file
     */
    public void changeGameLength(InputStream vocabFile){
        activeWord = "";
        int oldWordLength = wordLength;
        boolean keepGoing = true;

        do{
            wordLength = gameGUI.getWordFileLength();

            ArrayList<String> words = fileHandler.parseVocabText(vocabFile, wordLength);

            if(!words.isEmpty()){
                gameGUI.nukeLetterBoxes(scenes[GAME_SCENE], oldWordLength);
                gameGUI.resetLetterBoxes();

                clearKeyboard();
                startGame();

                Dictionary.changeVocab(words);
                Dictionary.changeKeyWords(words);

                wordleGame.setWordOfDay(Dictionary.getKeyWord().toUpperCase());
                clearHint(scenes[GAME_SCENE]);
                keepGoing = false;
            } else{
                gameGUI.showAlert("That word length results in an empty dictionary.");
            }
        } while(keepGoing);
    }

    /**
     * Changes the length of the game for quordle
     *
     * @param vocabFile the new vocab file
     */
    public void changeQGameLength(InputStream vocabFile){
        activeWord = "";
        int oldWordLength = wordLength;
        boolean keepGoing = true;

        do{
            wordLength = qGameGUI.getWordFileLength();

            System.out.println("LENGTH: " + wordLength);

            ArrayList<String> words = fileHandler.parseVocabText(vocabFile, wordLength);

            if(!words.isEmpty()){
                qGameGUI.nukeLetterBoxes(scenes[QGAME_SCENE], oldWordLength);
                qGameGUI.resetLetterBoxes();

                clearKeyboard();

                qWordleGames.clear();
                qStartGame();
                activeRow = 0;

                Dictionary.changeVocab(words);
                Dictionary.changeKeyWords(words);

                for(WordleGame g: qWordleGames) {
                    g.setWordLength(wordLength);
                }

                for(WordleGame g: qWordleGames) {
                    g.setWordOfDay(Dictionary.getKeyWord().toUpperCase());
                }

                clearHint(scenes[QGAME_SCENE]);
                keepGoing = false;
            } else{
                qGameGUI.showAlert("That word length results in an empty dictionary.");
            }
        } while(keepGoing);
    }

    /**
     * changes the valid word list
     * @param validFile the new valid wordFile
     * @return -1 if the file is empty, 0 if keywords are not in the valid file, 1 if valid
     */
    public int changeValidWords(File validFile){
        ArrayList<String> words = fileHandler.parseVocabText(validFile, wordLength);
        if(words.isEmpty()){
            return -1;
        }
        HashSet<String> keyWords = Dictionary.getKeyWords();
        for(String s:keyWords) {
            if(!words.contains(s)){
                return 0;
            }
        }
        Dictionary.changeVocab(words);
        return 1;
    }

    public Scene[] getScenes() {
        return scenes;
    }

    /**
     * Displays statistics to the admin
     */
    public void displayAdminStats() {
        updateScene("stats");

        User global = users.retrieveUser("GLOBAL");
        statsGUI.displayStats(global);

    }

    /**
     * Gives stats of the controller's user
     */
    public void displayUserStats() {
        statsGUI.displayStats(user);
    }

    /**
     * Displays the debug file for testers
     */
    public void setOutputTestFile() {
        generatesTestFile = true;
    }

    /**
     * Sets a seed file to test the wordle game
     *
     * @param seedFile the desired file
     */
    public void setSeedWord(File seedFile) {
        //TODO: Part of AC
    }

    /**
     * Sets a seed word to test the wordle game
     *
     * @param seedWord the desired word
     */
    public void setSeedWord(String seedWord){
        if (Dictionary.isWordValid(seedWord)){
            wordleGame.setWordOfDay(seedWord);
        } else {
            gameGUI.displayErrorWindow(scenes[GAME_SCENE], "Invalid Seed Word");
        }
    }

    /**
     * Sets a seed word to test the wordle game
     *
     * @param seedWord the desired word
     * @param gameNum the current game number
     */
    public void setQSeedWord(String seedWord, int gameNum){
        if (Dictionary.isWordValid(seedWord)){
            qWordleGames.get(gameNum-1).setWordOfDay(seedWord);
        } else {
            qGameGUI.displayErrorWindow(scenes[QGAME_SCENE], "Invalid Seed Word");
        }
    }

    /**
     * Updates the current scene.
     *
     * @param scene the new scene
     */
    public void updateScene(String scene) {
        switch (scene) {
            case "game" -> primaryStage.setScene(scenes[GAME_SCENE]);
            case "home" -> primaryStage.setScene(scenes[0]);
            case "win" -> primaryStage.setScene(scenes[2]);
            case "lose" -> primaryStage.setScene(scenes[3]);
            case "stats" -> {
                primaryStage.setScene(scenes[4]);
                displayUserStats();
            }
            case "qgame" -> primaryStage.setScene(scenes[QGAME_SCENE]);
        }
    }

    /**
     * Displays the additional home buttons
     */
    public void displayAdditionalButton(){
        switch (user.getUserType()) {
            case admin -> homeGUI.displayAdminButton(scenes[0]);
            case tester -> homeGUI.displayTesterButton(scenes[0]);
        }
    }

    /**
     * Displays the menus for the different user types in the game scene
     */
    public void displayMenu(){
        switch (user.getUserType()) {
            case admin -> gameGUI.displayAdminMenu(scenes[GAME_SCENE]);
            case tester -> gameGUI.displayTesterMenu(scenes[GAME_SCENE]);
            default -> gameGUI.displayUserMenu(scenes[GAME_SCENE]);
        }
    }

    /**
     * Displays the menus for the different user types in the game scene
     */
    public void qDisplayMenu(){
        switch (user.getUserType()) {
            case admin -> qGameGUI.displayAdminMenu(scenes[QGAME_SCENE]);
            case tester -> qGameGUI.displayTesterMenu(scenes[QGAME_SCENE]);
            default -> qGameGUI.displayUserMenu(scenes[QGAME_SCENE]);
        }
    }

    /**
     * Do not use in regular game play. Used for testing purposes.
     * @return the users list
     */
    public Users getUsers() {
        return users;
    }


    /**
     * Updates the user
     * @param uid the desired user
     */
    public void setUser(String uid){
        String[] uidTerms = uid.split("\\W+");
        if (uidTerms[0].equals("GLOBAL")){
            user = new User("DEFAULT");
        }
        if (users.retrieveUser(uidTerms[0]) != null){
            user = users.retrieveUser(uid);
            displayAdditionalButton();
        } else {
            user = new User(uidTerms[0]);
            users.addUser(user);
        }
    }

    /**
     * Gets the word of the day
     * @return the word of the day
     */
    public String getSeedWord() {
        return wordleGame.getWordOfDay();
    }


    /**
     * Gets the active word
     * @return the word of the day
     */
    public ArrayList<String> getSeedWords() {
        ArrayList<String> words = new ArrayList<>();
        for (WordleGame game : qWordleGames) {
            words.add(game.getWordOfDay());
        }
        return words;
    }

    /**
     * Lets the user input a test file
     */
    public void enterTestFile(File file) {
        if (fileHandler.isFileValid(file)) {
            ArrayList<Guess> guesses = fileHandler.parseTestFile(file, wordleGame.getWordOfDay());
            ArrayList<String> guessStrings = new ArrayList<>();
            for (Guess guess : guesses) {
                StringBuilder guessString = new StringBuilder();
                for (Letter letter : guess.getGuessLetters()) {
                    guessString.append(letter.character());
                }
                guessStrings.add(guessString.toString());
            }
            int i = 0;
            for (String guess : guessStrings) {
                wordleGame.enterGuess(guess);
                gameGUI.displayGuess(guesses.get(i), activeRow);
                activeRow++;
                i++;
            }
            outputTestFile(guesses, wordleGame.getWordOfDay());
            if (wordleGame.isTargetWord(guessStrings.get(guessStrings.size() - 1))) {
                win();
            } else {
                lose();
                loseGUI.updateWord(wordleGame.getWordOfDay(), scenes[3]);
            }
        } else {
            gameGUI.showError("Invalid Test File");
        }

    }

    /**
     * Plays a game using an AI
     */
    public void playAIGame() {
    }

    /**
     * Prints the current list of valid words to the console for testing
     * purposes.
     */
    public void viewVocabFile() {
        Dictionary.printCurrentList();
    }

    /**
     * Displays the uncommon words to the admin
     */
    public void displayUncommonWords() {
        String uncommonWords = "Super Uncommon Words: ";
        if(users.retrieveUser("GLOBAL").getCommonWords().isEmpty()){
            gameGUI.showError("No games played. Please play then try again.");
        } else {
            for (String word : stats.getUncommonWords()) {
                uncommonWords += word + ", ";
            }
            gameGUI.showAlert(uncommonWords);
        }

    }

    private void outputTestFile(ArrayList<Guess> guesses, String wordOfDay) {
        fileHandler.outputTestFile(guesses, wordOfDay);
    }

    private void updateKeyboard() {
        gameGUI.updateKeyboard(scenes[GAME_SCENE], wordleGame.getUsedLetters());
    }

    private void qUpdateKeyboard(WordleGame game, int gameNum) {
        qGameGUI.updateKeyboard(scenes[QGAME_SCENE], game.getUsedLetters(), gameNum);
    }

    private void clearKeyboard() {
        if (qWordleGames != null) {
            ArrayList<Letter> letters = new ArrayList<>();
            for (WordleGame game : qWordleGames) {
                letters.addAll(game.getUsedLetters());
            }
            qGameGUI.clearKeyboard(scenes[QGAME_SCENE], letters);
        } else {
            gameGUI.clearKeyboard(scenes[GAME_SCENE], wordleGame.getUsedLetters());
        }
    }

    private void win(){
        updateScene("win");
        updateStats();
    }

    private void lose(){
        updateScene("lose");
        updateStats();
    }

    private void winQ(){
        updateScene("win");
    }

    private void loseQ(){
        updateScene("lose");
    }

    private void updateStats(){
        user.updateStreak(wordleGame.isTargetWord(activeWord));
        users.updateStatsDatabase();
    }

    private void populateQWordleGames() {
        WordleGame wg1 = new WordleGame(user, wordLength);
        WordleGame wg2 = new WordleGame(user, wordLength);
        WordleGame wg3 = new WordleGame(user, wordLength);
        WordleGame wg4 = new WordleGame(user, wordLength);
        qWordleGames.add(wg1);
        qWordleGames.add(wg2);
        qWordleGames.add(wg3);
        qWordleGames.add(wg4);
    }

    private void displayLetterBoxes(int wordLength) {
        gameGUI.displayLetterBoxes(wordLength, scenes[GAME_SCENE]);
    }

    private void qDisplayLetterBoxes(int wordLength) {
        qGameGUI.displayLetterBoxes(wordLength, scenes[QGAME_SCENE]);
    }

    private void clearLetterBoxes() {
        gameGUI.clearLetterBoxes();
    }
    private void clearQLetterBoxes() {
        qGameGUI.clearQLetterBoxes();
    }

    private void clearHint(Scene gameScene) {
        if (gameScene == scenes[GAME_SCENE]) {
            gameGUI.clearHint(gameScene);
        } else {
            qGameGUI.clearHint(gameScene);
        }
    }

}