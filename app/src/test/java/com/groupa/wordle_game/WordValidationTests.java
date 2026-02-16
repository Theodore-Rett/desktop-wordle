/*
 * Course: SWE 2710 - 111
 * Term: Fall 2023
 * Wordle Game
 * Team: A
 * Created: 9/19/23
 */

/*
    Copyright 2023 Zach Rutkiewicz, Theodore Rett, Cody Steinmetz

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
*/

package com.groupa.wordle_game;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

/**
 * Validates methods for
 */
public class WordValidationTests {

    /**
     * Tests if the constructor for the guess method is functional when all correct
     */
    @Test
    @DisplayName("Testing Guess Constructor All Correct")
    public void constructorCorrect() {
        Guess guessOne = new Guess("testy", "testy");

        ArrayList<Letter> ref = new ArrayList<>();
        ref.add(new Letter('t', "Green"));
        ref.add(new Letter('e', "Green"));
        ref.add(new Letter('s', "Green"));
        ref.add(new Letter('t', "Green"));
        ref.add(new Letter('y', "Green"));

        Assertions.assertEquals(ref, guessOne.getGuessLetters(),
                "Constructor should have all characters as green.");
    }

    /**
     * Tests if the constructor for the guess method is functional when letters in wrong position
     */
    @Test
    @DisplayName("Testing Guess constructor when in wrong order")
    public void constructorScrambled() {
        Guess guessOne = new Guess("estyt", "testy");

        ArrayList<Letter> ref = new ArrayList<>();
        ref.add(new Letter('e', "Yellow"));
        ref.add(new Letter('s', "Yellow"));
        ref.add(new Letter('t', "Yellow"));
        ref.add(new Letter('y', "Yellow"));
        ref.add(new Letter('t', "Yellow"));

        Assertions.assertEquals(ref, guessOne.getGuessLetters(),
                "Constructor should have all characters as green.");
    }

    /**
     * Tests if the constructor for the guess method is functional when letters are all wrong
     */
    @Test
    @DisplayName("Testing Guess constructor when all wrong")
    public void constructorWrong(){
        Guess guessOne = new Guess("false", "brick");

        ArrayList<Letter> ref = new ArrayList<>();
        ref.add(new Letter('f', "Black"));
        ref.add(new Letter('a', "Black"));
        ref.add(new Letter('l', "Black"));
        ref.add(new Letter('s', "Black"));
        ref.add(new Letter('e', "Black"));

        Assertions.assertEquals(ref, guessOne.getGuessLetters(),
                    "Constructor should have all characters as green.");
    }

    /**
     * Tests if enter guess works
     */
    @Test
    @DisplayName("Testing if creates the correct guess")
    public void enterGuess(){
        WordleGame game = new WordleGame(new User("test"));
        game.setWordOfDay("testy");
        game.enterGuess("testy");
        Assertions.assertEquals(1, game.getNumGuesses());
    }

}
