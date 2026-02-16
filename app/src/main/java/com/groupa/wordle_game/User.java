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
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Class to keep track of users.
 */
public class User {

    /**
     * keeps track of user type
     */
    public enum UserType {
        /**
         * Basic: typical user
         * Tester: developer
         * Admin: Member of administration
         */
        basic, tester, admin
    }

    /**
     * Index of 5 for user data array
     */
    public static final int INDEX_FIVE = 5;
    /**
     * Index of 6 for user data array
     */
    public static final int INDEX_SIX = 6;
    /**
     * Index of 7 for user data array
     */
    public static final int INDEX_7 = 7;
    /**
     * Index of 8 for user data array
     */
    public static final int INDEX_8 = 8;

    private int avgNumGuesses;
    private int gamesPlayed;
    private int currentNumGuesses;
    private ArrayList<String> commonLetters;
    private ArrayList<String> commonWords;
    private ArrayList<Integer> frequencyOfLetters;
    private ArrayList<Integer> frequencyOfWords;
    private int streak;
    private final String uid;
    private UserType userType;

    /**
     * Initializes the user
     * @param uid the type of user
     */
    public User(String uid){
        this.userType = UserType.basic;
        this.gamesPlayed = 0;
        this.avgNumGuesses = 0;
        this.currentNumGuesses = 0;
        this.commonLetters = new ArrayList<>();
        this.commonWords = new ArrayList<>();
        this.frequencyOfLetters = new ArrayList<>();
        this.frequencyOfWords = new ArrayList<>();
        this.streak = 0;
        this.uid = uid;
    }

    /**
     * Initializes the user of a specific type
     * @param uid the type of user
     * @param userType the type of user
     */
    public User(String uid, UserType userType){
        this.userType = userType;
        this.gamesPlayed = 0;
        this.avgNumGuesses = 0;
        this.currentNumGuesses = 0;
        this.commonLetters = new ArrayList<>();
        this.commonWords = new ArrayList<>();
        this.frequencyOfLetters = new ArrayList<>();
        this.frequencyOfWords = new ArrayList<>();
        this.streak = 0;
        this.uid = uid;
    }

    /**
     * Updates the user data
     * @param user array containing data
     */
    public void updateUser(String[] user) {
        try {
            this.userType = UserType.valueOf(user[1]);
            this.streak = Integer.parseInt(user[2]);

            // Assuming user[3] contains the comma-separated values for commonLetters
            this.commonLetters = new ArrayList<>(Arrays.asList(user[3]
                    .replace(" ", "")
                    .replace("[", "")
                    .replace("]", "")
                    .split(",")));
            this.commonLetters.remove("");

            // Assuming user[4] contains the comma-separated values for commonWords
            this.commonWords = new ArrayList<>(Arrays.asList(user[4]
                    .replace(" ", "")
                    .replace("[", "")
                    .replace("]", "")
                    .split(",")));
            this.commonWords.remove("");

            // Assuming user[5] contains the comma-separated values for frequencyOfLetters
            this.frequencyOfLetters = parseIntegerList(user[INDEX_FIVE]);

            // Assuming user[6] contains the comma-separated values for frequencyOfWords
            this.frequencyOfWords = parseIntegerList(user[INDEX_SIX]);
            this.avgNumGuesses = Integer.parseInt(user[INDEX_7]);
            this.gamesPlayed = Integer.parseInt(user[INDEX_8]);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Stats Database Corrupted: Remaking Database");
            Users.remakeDatabase();
        }

    }

    private ArrayList<Integer> parseIntegerList(String jsonArray) {
        if (jsonArray == null || jsonArray.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return Arrays.stream(jsonArray
                        .replace(" ", "")  // Remove whitespace
                        .replace("[", "")  // Remove opening bracket
                        .replace("]", "")  // Remove closing bracket
                        .split(","))       // Split by comma
                .filter(s -> !s.isEmpty()) // Skip empty strings
                .map(Integer::parseInt).collect(Collectors
                        .toCollection(ArrayList::new)); // Collect results into a list
    }

    /**
     * Updates the users streak
     * @param isCorrect weather or not they won a game
     */
    public void updateStreak(boolean isCorrect){
        if (isCorrect){
            streak++;
        } else {
            streak = 0;
        }
    }

    /**
     * Adds a users guess to their data.
     * @param guess the guess of the user
     */
    public void addGuess(Guess guess) {

        currentNumGuesses++;

        StringBuilder wordBuilder = new StringBuilder();
        guess.getGuessLetters().forEach(letter -> {
            wordBuilder.append(letter.character());
            enterLetter(letter.character()+"");
        });

        String word = wordBuilder.toString();
        enterWord(word);

    }

    /**
     * Enters a letter and updates frequency data.
     * @param letter The letter to enter.
     */
    public void enterLetter(String letter) {
        int index = commonLetters.indexOf(letter);
        if (index != -1) {
            frequencyOfLetters.set(index, frequencyOfLetters.get(index) + 1);
        } else {
            commonLetters.add(letter);
            frequencyOfLetters.add(1);
            index = commonLetters.size() - 1;
        }
        sortFrequencyData(commonLetters, frequencyOfLetters, index);
    }

    /**
     * Enters a word and updates frequency data.
     * @param word The word to enter.
     */
    public void enterWord(String word) {
        int index = commonWords.indexOf(word);
        if (index != -1) {
            frequencyOfWords.set(index, frequencyOfWords.get(index) + 1);
        } else {
            commonWords.add(word);
            frequencyOfWords.add(1);
            index = frequencyOfWords.size() - 1;
        }
        sortFrequencyData(commonWords, frequencyOfWords, index);
    }

    /**
     * Sorts the frequency data while maintaining the correspondence
     * between the items and their frequencies.
     * @param items The list of items (letters or words).
     * @param frequencies The list of frequencies.
     */
    private void sortFrequencyData(ArrayList<String> items,
                                   ArrayList<Integer> frequencies, int updatedIndex) {
        // Get the recently updated frequency and corresponding item.
        int updatedFreq = frequencies.get(updatedIndex);
        String updatedItem = items.get(updatedIndex);

        // Move the updated element to its correct position.
        int i;
        for (i = updatedIndex; i > 0 && frequencies.get(i - 1) < updatedFreq; i--) {
            frequencies.set(i, frequencies.get(i - 1));
            items.set(i, items.get(i - 1));
        }

        // Place the updated frequency and item in the correct position.
        frequencies.set(i, updatedFreq);
        items.set(i, updatedItem);
    }

    public int getAvgNumGuesses() {
        return calculateAvgNumGuesses();
    }
    public int calculateAvgNumGuesses() {
        avgNumGuesses = (avgNumGuesses * (gamesPlayed - 1) + currentNumGuesses) / (gamesPlayed);
        return avgNumGuesses;
    }

    public void addGamePlayed() {
        gamesPlayed++;
    }

    public void addCurrentNumGuesses() {
        currentNumGuesses++;
    }
    public void resetCurrentNumGuesses() {
        currentNumGuesses = 0;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getCurrentNumGuesses() {
        return currentNumGuesses;
    }

    public ArrayList<String> getCommonLetters() {
        return commonLetters;
    }

    public ArrayList<String> getCommonWords() {
        return commonWords;
    }

    public ArrayList<Integer> getFrequencyOfLetters() {
        return frequencyOfLetters;
    }

    public ArrayList<Integer> getFrequencyOfWords() {
        return frequencyOfWords;
    }

    public int getStreak() {
        return streak;
    }

    public void setStreak(int streak) {
        this.streak = streak;
    }

    public String getUid() {
        return uid;
    }

    public UserType getUserType() {
        return userType;
    }

    @Override
    public String toString() {

        String stringBuilder = uid + "," +
                userType + "," +
                streak + "," +

                // Adding commonLetters
                commonLetters.toString() + "," +

                // Adding commonWords
                commonWords.toString() + "," +

                // Adding frequencyOfLetters
                frequencyOfLetters.toString() + "," +

                // Adding frequencyOfWords
                frequencyOfWords.toString() + "," +

                // Adding Average Number of Guesses
                avgNumGuesses + "," +
                // Adding Games Played
                gamesPlayed;

        return stringBuilder + "\n";
    }

}