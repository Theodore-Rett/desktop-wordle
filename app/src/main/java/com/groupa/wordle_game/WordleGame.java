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

import java.util.ArrayList;

/**
 * Handles all individual game logic
 */
public class WordleGame {

    private boolean solved;
    private ArrayList<Guess> guesses;
    private ArrayList<Letter> lettersUsed;
    private int numGuesses;
    private int wordLength;
    private String wordOfDay;
    private final User user;
    private Guess guess;

    /**
     * Constructs an instance of the wordle game
     * @param user the type of user for the game
     */
    public WordleGame(User user){
        this.user = user;
        this.guesses = new ArrayList<>();
        this.lettersUsed = new ArrayList<>();
        this.wordLength = 5;
        this.wordOfDay = Dictionary.getKeyWord().toUpperCase();
        this.solved = false;
        user.resetCurrentNumGuesses();
    }

    /**
     * Constructs an instance of the wordle game
     * @param user the type of user for the game
     * @param wordLength the length of the game
     */
    public WordleGame(User user, int wordLength){
        this.user = user;
        this.guesses = new ArrayList<>();
        this.lettersUsed = new ArrayList<>();
        this.wordLength = wordLength;
        this.wordOfDay = Dictionary.getKeyWord().toUpperCase();
        user.resetCurrentNumGuesses();
    }

    public boolean getSolved(){
        return solved;
    }

    public void setSolved(boolean solved){
        this.solved = solved;
    }

    /**
     * creates a new guess for the user's guess word
     * @param word the user's guess
     * @return Guess object of the user's guess
     */
    public Guess enterGuess(String word){
        numGuesses++;
        Guess g = new Guess(word, wordOfDay);
        guesses.add(g);
        updateUsedLetters(g);
        return g;
    }

    /**
     * Generates the file for output.
     */
    public void generateOutputFile(){

    }

    public int getNumGuesses(){
        return numGuesses;
    }

    /**
     * Gets all the individual characters from the guess
     * @param guess the guess being parsed
     * @return an array of characters from the guess
     */
    //Only public for testing purposes
    public char[] parseUsedLetters(Guess guess){
        ArrayList<Letter> letters = guess.getGuessLetters();
        char[] characters = new char[letters.size()];

        for(int i = 0; i < letters.size(); i++) {
            characters[i] = letters.get(i).character();
        }

        return characters;
    }

    /**
     * sets the length of words for the game
     * @param length desired length
     */
    public void setWordLength(int length){
        wordLength = length;
    }

    /**
     * gets the length of words for the game
     * @return the length of words
     */
    public int getWordLength(){
        return wordLength;
    }

    /**
     * Sets the word of the day
     * @param wordOfDay the desired word
     */
    public void setWordOfDay(String wordOfDay){
        this.wordOfDay = wordOfDay;
    }

    /**
     * Updates the user
     * @param user the desired user
     */
    public void updateUser(User user){

    }

    /**
     * Checks if the user has won the game
     * @param word the guess word
     * @return true if the user has won
     */
    public boolean isTargetWord(String word){
        return word.equals(wordOfDay);
    }

    /**
     * Gets the word of the day
     * @return the word of the day
     */
    public String getWordOfDay(){
        return wordOfDay;
    }

    /**
     * Updates the used letters
     * @param g the guess
     */
    void updateUsedLetters(Guess g){
        for (Letter l : g.getGuessLetters()) {
            Letter gGreen = new Letter(l.character(), "Green");
            Letter gYellow = new Letter(l.character(), "Yellow");
            Letter gGrey = new Letter(l.character(), "Grey");
            Letter inArray = null;
            if (lettersUsed.contains(gGreen)) {
                inArray = lettersUsed.get(lettersUsed.indexOf(gGreen));
            } else if (lettersUsed.contains(gYellow)) {
                inArray = lettersUsed.get(lettersUsed.indexOf(gYellow));
            } else if (lettersUsed.contains(gGrey)) {
                inArray = lettersUsed.get(lettersUsed.indexOf(gGrey));
            }
            if (inArray != null) {
                if (inArray.color().equals("Grey") && !l.color().equals("Grey")) {
                    lettersUsed.remove(inArray);
                    lettersUsed.add(l);
                } else if (inArray.color().equals("Yellow") && l.color().equals("Green")) {
                    lettersUsed.remove(inArray);
                    lettersUsed.add(l);
                }
            } else {
                lettersUsed.add(l);
            }
        }
    }

    /**
     * Gets the used letters
     * @return the used letters
     */
    public ArrayList<Letter> getUsedLetters() {
        return lettersUsed;
    }

    /**
     * Gets the guesses of the game
     * @return the guesses
     */
    public ArrayList<Guess> getGuesses() {
        return guesses;
    }

}