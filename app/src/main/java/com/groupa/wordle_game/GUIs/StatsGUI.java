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
import com.groupa.wordle_game.User;
import javafx.scene.Scene;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.List;

/**
 * Controls the GUI elements of the stats page
 */
public class StatsGUI {

    private static Controller controller;

    /**
     * Connects to the primary controller
     * @param primaryController the controller
     */
    public void setPrimaryController(Controller primaryController) {
        controller = primaryController;
    }

    /**
     * Action to start a new game from the stats page
     */
    public void playAgain(){
        controller.playAgain();
    }

    /**
     * Displays the users current stats
     * @param user the current user
     */
    public void displayStats(User user) {
        Scene statsScene = controller.getScenes()[4];
        int limit = 3;
        String UID = user.getUid();

        // Handling words
        List<String> commonWords = user.getCommonWords();
        List<Integer> wordFrequencies = user.getFrequencyOfWords();

        // For the first three words
        List<String> mostCommonWords = commonWords.stream()
                .limit(limit)
                .toList();
        List<Integer> mostCommonWordFrequencies = wordFrequencies.stream()
                .limit(limit)
                .toList();

        // For the last three words
        List<String> leastCommonWords;
        List<Integer> leastCommonWordFrequencies;
        if (commonWords.size() >= limit) {
            leastCommonWords = commonWords.subList(commonWords.size() - limit, commonWords.size());
            leastCommonWordFrequencies = wordFrequencies.subList(wordFrequencies.size() - limit, wordFrequencies.size());
        } else {
            leastCommonWords = new ArrayList<>(commonWords);
            leastCommonWordFrequencies = new ArrayList<>(wordFrequencies);
        }

        // Handling letters
        List<String> commonLetters = user.getCommonLetters();
        List<Integer> letterFrequencies = user.getFrequencyOfLetters();

        // For the first three letters
        List<String> mostCommonLetters = commonLetters.stream()
                .limit(limit)
                .toList();
        List<Integer> mostCommonLetterFrequencies = letterFrequencies.stream()
                .limit(limit)
                .toList();

        // For the last three letters
        List<String> leastCommonLetters;
        List<Integer> leastCommonLetterFrequencies;
        if (commonLetters.size() >= limit) {
            leastCommonLetters = commonLetters.subList(commonLetters.size() - limit, commonLetters.size());
            leastCommonLetterFrequencies = letterFrequencies.subList(letterFrequencies.size() - limit, letterFrequencies.size());
        } else {
            leastCommonLetters = new ArrayList<>(commonLetters);
            leastCommonLetterFrequencies = new ArrayList<>(letterFrequencies);
        }

        ((Label) statsScene.lookup("#commonWords")).setText("Most common words: "+mostCommonWords.toString());
        ((Label) statsScene.lookup("#wordFrequencies")).setText("Frequencies: "+mostCommonWordFrequencies.toString());
        ((Label) statsScene.lookup("#commonLetters")).setText("Most common letters: "+mostCommonLetters.toString());
        ((Label) statsScene.lookup("#letterFrequencies")).setText("Frequencies: "+mostCommonLetterFrequencies.toString());
        ((Label) statsScene.lookup("#avgGuesses")).setText("Average guesses per word: "+user.getAvgNumGuesses());

    }

    /**
     * Exits the game
     */
    public void exit(){
        System.exit(0);
    }

}
