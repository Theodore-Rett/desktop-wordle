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

import org.junit.jupiter.api.*;

import java.io.File;
import java.util.ArrayList;

public class WordleGameTests {

    WordleGame wordleGame;
    static FileHandler fileHandler = new FileHandler();

    @BeforeAll
    static void setupAll() {
        Dictionary.changeVocab(fileHandler.parseVocabText
                (new File(System.getProperty("user.dir") + "/src/main/resources/wordle-full.txt"), 5));
        Dictionary.changeKeyWords(fileHandler.parseVocabText
                (new File(System.getProperty("user.dir") + "/src/main/resources/wordle-official.txt"), 5));
    }
    @BeforeEach
    void setup(){
        wordleGame = new WordleGame(new User("test"));
    }

    @Test
    @DisplayName("Default Word Length")
    public void wordLength(){
        Assertions.assertEquals(5, wordleGame.getWordLength(), "The default word length should be 5.");
        wordleGame.setWordLength(6);
        Assertions.assertEquals(6, wordleGame.getWordLength(), "The word length should be 6.");
        Assertions.assertNotEquals(5, wordleGame.getWordLength(), "The word length should not be 5.");
    }

    @Test
    @DisplayName("Guess Enter")
    public void guessEnter(){
        Guess guess1 = wordleGame.enterGuess("TESTS");
        Guess testGuess1 = new Guess("TESTS", wordleGame.getWordOfDay());
        Assertions.assertEquals(1, wordleGame.getNumGuesses(), "The number of guesses should be 1.");
        Assertions.assertEquals(guess1, testGuess1, "The guess should be TESTS.");

        Guess guess2 = wordleGame.enterGuess("APPLE");
        Guess testGuess2 = new Guess("APPLE", wordleGame.getWordOfDay());
        Assertions.assertEquals(2, wordleGame.getNumGuesses(), "The number of guesses should be 2.");
        Assertions.assertEquals(guess2, testGuess2, "The guess should be APPLE.");

        Guess guess3 = wordleGame.enterGuess("TOAST");
        Guess testGuess3 = new Guess("TOAST", wordleGame.getWordOfDay());
        Assertions.assertEquals(3, wordleGame.getNumGuesses(), "The number of guesses should be 3.");
        Assertions.assertEquals(guess3, testGuess3, "The guess should be TOAST.");

        Guess guess4 = wordleGame.enterGuess("GOATS");
        Guess testGuess4 = new Guess("GOATS", wordleGame.getWordOfDay());
        Assertions.assertEquals(4, wordleGame.getNumGuesses(), "The number of guesses should be 4.");
        Assertions.assertEquals(guess4, testGuess4, "The guess should be GOATS.");

        Guess guess5 = wordleGame.enterGuess("BARKS");
        Guess testGuess5 = new Guess("BARKS", wordleGame.getWordOfDay());
        Assertions.assertEquals(5, wordleGame.getNumGuesses(), "The number of guesses should be 5.");
        Assertions.assertEquals(guess5, testGuess5, "The guess should be BARKS.");

        Guess guess6 = wordleGame.enterGuess("TOKEN");
        Guess testGuess6 = new Guess("TOKEN", wordleGame.getWordOfDay());
        Assertions.assertEquals(6, wordleGame.getNumGuesses(), "The number of guesses should be 6.");
        Assertions.assertEquals(guess6, testGuess6, "The guess should be TOKEN.");
    }

    @Test
    @DisplayName("Target Word")
    public void targetWord(){
        wordleGame.setWordOfDay("TESTS");
        Assertions.assertTrue(wordleGame.isTargetWord("TESTS"), "The target word should be TESTS.");
        Assertions.assertFalse(wordleGame.isTargetWord("APPLE"), "The target word should not be APPLE.");
        Assertions.assertFalse(wordleGame.isTargetWord(""), "The target word should not be blank.");
    }

    @Test
    @DisplayName("Parse Used Letters")
    public void parseUsedLetters(){
        Guess guess = new Guess("TESTS", wordleGame.getWordOfDay());
        String letters = "TESTS";
        char[] chars = letters.toCharArray();
        Assertions.assertArrayEquals(chars, wordleGame.parseUsedLetters(guess), "The used letters should be T, E, S, T, S.");

        guess = new Guess("APPLE", wordleGame.getWordOfDay());
        letters = "APPLE";
        chars = letters.toCharArray();
        Assertions.assertArrayEquals(chars, wordleGame.parseUsedLetters(guess), "The used letters should be A, P, P, L, E.");

    }

    @Test
    @DisplayName("Update Used Letters")
    public void updateUsedLetters(){
        wordleGame.setWordOfDay("TESTS");
        Guess guess1 = new Guess("TESTS", wordleGame.getWordOfDay());
        wordleGame.updateUsedLetters(guess1);
        ArrayList<Letter> letters = new ArrayList<>();
        letters.add(new Letter('T', "Green"));
        letters.add(new Letter('E', "Green"));
        letters.add(new Letter('S', "Green"));
        letters.add(new Letter('T', "Green"));
        letters.add(new Letter('S', "Green"));
        Assertions.assertEquals(letters, wordleGame.getUsedLetters(), "The used letters should be T, E, S, T, S.");
        Guess guess2 = new Guess("APPLE", wordleGame.getWordOfDay());
        wordleGame.updateUsedLetters(guess2);
        letters.add(new Letter('A', "Grey"));
        letters.add(new Letter('P', "Grey"));
        letters.add(new Letter('P', "Grey"));
        letters.add(new Letter('L', "Grey"));
        letters.add(new Letter('E', "Yellow"));
        Assertions.assertEquals(letters, wordleGame.getUsedLetters(), "The used letters should be T, E, S, T, S, A, P, P, L, E.");
        Guess guess3 = new Guess("TOKEN", wordleGame.getWordOfDay());
        wordleGame.updateUsedLetters(guess3);
        letters.add(new Letter('T', "Green"));
        letters.add(new Letter('O', "Grey"));
        letters.add(new Letter('K', "Grey"));
        letters.add(new Letter('E', "Yellow"));
        letters.add(new Letter('N', "Grey"));
        Assertions.assertEquals(letters, wordleGame.getUsedLetters(), "The used letters should be T, E, S, T, S, A, P, P, L, E.");

    }
}
