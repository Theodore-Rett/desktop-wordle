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
import java.util.HashSet;
import java.util.Random;

/**
 * Class that stores all word data and logic
 */
public class Dictionary {

    /**
     * To randomly generate numbers
     */
    public static final Random RANDOM = new Random();

    private static HashSet<String> validWords;
    private static HashSet<String> keyWords;


    private Dictionary() {

    }

    /**
     * Changes the list of valid words to a different list of words.
     * @param words an array of words to set to the current dictionary
     */
    public static void changeVocab(ArrayList<String> words) {
        validWords = arrayToHash(words);
    }

    /**
     * Changes the list of words used for the daily play
     * @param words an array of words to set to the current dictionary
     */
    public static void changeKeyWords(ArrayList<String> words) {
        keyWords = arrayToHash(words);
    }

    /**
     * Gets the key word for the next game
     * @return the key word
     */
    public static String getKeyWord() {
        int randomIndex = RANDOM.nextInt(keyWords.size());
        return (String) keyWords.toArray()[randomIndex];
    }

    /**
     * Checks if a given word is valid.
     * @param word the guess word
     * @return true if the word is valid
     */
    public static boolean isWordValid(String word) {
        return validWords.contains(word);
    }

    /**
     * Method used for admins to print out the current dictionary list
     */
    public static void printCurrentList(){
        validWords.forEach(System.out::println);
    }

    public static HashSet<String> getKeyWords(){
        return keyWords;
    }

    private static HashSet<String> arrayToHash(ArrayList<String> words){
        return new HashSet<>(words);
    }
}