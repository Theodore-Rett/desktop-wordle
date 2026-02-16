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
import java.util.Objects;

/**
 * An object that keeps track of an individual guess and it's components
 */
public class Guess {

    private final ArrayList<Letter> guessLetters = new ArrayList<>();

    /**
     * Constructor for the guess class.
     * @param word the guess word
     * @param wordOfDay the target word
     */
    public Guess(String word, String wordOfDay) {

        word = word.toUpperCase();
        wordOfDay = wordOfDay.toUpperCase();

        //loops through every letter
        for (int i = 0; i < wordOfDay.length(); i++) {

            if(wordOfDay.indexOf(word.charAt(i)) == -1){
                //for when the letter is wrong
                guessLetters.add(new Letter(word.charAt(i), "Grey"));

            } else if(wordOfDay.charAt(i) == word.charAt(i)){
                //for when the letter is correct and in right spot
                guessLetters.add(new Letter(word.charAt(i), "Green"));
                wordOfDay = wordOfDay.substring(0, i) + "0" + wordOfDay.substring(i+1);

            } else {
                int correctSpot = wordOfDay.indexOf(word.charAt(i));
                if(wordOfDay.charAt(correctSpot) == word.charAt(correctSpot)){
                    //Double letters but wrong spot
                    guessLetters.add(new Letter(word.charAt(i), "Grey"));
                } else{
                    //for when the letter is correct and in wrong spot
                    guessLetters.add(new Letter(word.charAt(i), "Yellow"));
                    int spot = wordOfDay.indexOf(word.charAt(i));
                    wordOfDay = wordOfDay.substring(0, spot) + "0" + wordOfDay.substring(spot+1);
                }
            }
        }
    }

    public ArrayList<Letter> getGuessLetters() {
        return guessLetters;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Guess guess = (Guess) o;
        return Objects.equals(guessLetters, guess.guessLetters);
    }

    @Override
    public int hashCode() {
        return Objects.hash(guessLetters);
    }
}