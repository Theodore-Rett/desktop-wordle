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

import java.io.File;
import java.util.ArrayList;

/**
 * Class to test word validation and guess structure
 */
public class WordValidationTest {

    @Test
    @DisplayName("Testing Different Cases")
    public void caseSensitive(){
        String wordOfDay = "apple";
        Guess allCaps = new Guess("APPLE", wordOfDay);
        ArrayList<Letter> allCapsRef = new ArrayList<>();
        allCapsRef.add(new Letter('A', "Green"));
        allCapsRef.add(new Letter('P', "Green"));
        allCapsRef.add(new Letter('P', "Green"));
        allCapsRef.add(new Letter('L', "Green"));
        allCapsRef.add(new Letter('E', "Green"));

        Guess allLower = new Guess("apple", wordOfDay);
        ArrayList<Letter> allLowerRef = new ArrayList<>();
        allLowerRef.add(new Letter('A', "Green"));
        allLowerRef.add(new Letter('P', "Green"));
        allLowerRef.add(new Letter('P', "Green"));
        allLowerRef.add(new Letter('L', "Green"));
        allLowerRef.add(new Letter('E', "Green"));

        Guess mixed = new Guess("ApPLe", wordOfDay);
        ArrayList<Letter> mixedRef = new ArrayList<>();
        mixedRef.add(new Letter('A', "Green"));
        mixedRef.add(new Letter('P', "Green"));
        mixedRef.add(new Letter('P', "Green"));
        mixedRef.add(new Letter('L', "Green"));
        mixedRef.add(new Letter('E', "Green"));

        Assertions.assertEquals(allCapsRef, allCaps.getGuessLetters(), "Should be true, and lower case.");
        Assertions.assertEquals(allLowerRef, allLower.getGuessLetters(), "Should be true, and lower case.");
        Assertions.assertEquals(mixedRef, mixed.getGuessLetters(), "Should be true, and lower case.");
    }

    @Test
    @DisplayName("Testing Guess Constructor All Correct")
    public void constructorCorrect() {
        Guess guessOne = new Guess("testy", "testy");

        ArrayList<Letter> ref = new ArrayList<>();
        ref.add(new Letter('T', "Green"));
        ref.add(new Letter('E', "Green"));
        ref.add(new Letter('S', "Green"));
        ref.add(new Letter('T', "Green"));
        ref.add(new Letter('Y', "Green"));

        Assertions.assertEquals(ref, guessOne.getGuessLetters(),
                "Constructor should have all characters as green.");
    }

    @Test
    @DisplayName("Testing Guess constructor when in wrong order")
    public void constructorScrambled() {
        Guess guessOne = new Guess("estyt", "testy");

        ArrayList<Letter> ref = new ArrayList<>();
        ref.add(new Letter('E', "Yellow"));
        ref.add(new Letter('S', "Yellow"));
        ref.add(new Letter('T', "Yellow"));
        ref.add(new Letter('Y', "Yellow"));
        ref.add(new Letter('T', "Yellow"));

        Assertions.assertEquals(ref, guessOne.getGuessLetters(),
                "Constructor should have all characters as green.");
    }

    @Test
    @DisplayName("Testing Guess constructor when all wrong")
    public void constructorWrong(){
        Guess guessOne = new Guess("false", "brick");

        ArrayList<Letter> ref = new ArrayList<>();
        ref.add(new Letter('F', "Grey"));
        ref.add(new Letter('A', "Grey"));
        ref.add(new Letter('L', "Grey"));
        ref.add(new Letter('S', "Grey"));
        ref.add(new Letter('E', "Grey"));

        Assertions.assertEquals(ref, guessOne.getGuessLetters(),
                "Constructor should have all characters as green.");
    }

    @Test
    @DisplayName("Double Letters")
    public void doubleLetters(){
        Guess bapple = new Guess("bappl", "apple");
        ArrayList<Letter> bappleRef = new ArrayList<>();
        bappleRef.add(new Letter('B', "Grey"));
        bappleRef.add(new Letter('A', "Yellow"));
        bappleRef.add(new Letter('P', "Green"));
        bappleRef.add(new Letter('P', "Yellow"));
        bappleRef.add(new Letter('L', "Yellow"));

        Guess sassy = new Guess("sassy", "first");
        ArrayList<Letter> sassyRef = new ArrayList<>();
        sassyRef.add(new Letter('S', "Grey"));
        sassyRef.add(new Letter('A', "Grey"));
        sassyRef.add(new Letter('S', "Grey"));
        sassyRef.add(new Letter('S', "Green"));
        sassyRef.add(new Letter('Y', "Grey"));

        Guess cased = new Guess("cased", "cacao");
        ArrayList<Letter> casedRef = new ArrayList<>();
        casedRef.add(new Letter('C',"Green"));
        casedRef.add(new Letter('A',"Green"));
        casedRef.add(new Letter('S',"Grey"));
        casedRef.add(new Letter('E',"Grey"));
        casedRef.add(new Letter('D',"Grey"));

        Guess drink = new Guess("drink", "added");
        ArrayList<Letter> drinkRef = new ArrayList<>();
        drinkRef.add(new Letter('D', "Yellow"));
        drinkRef.add(new Letter('R', "Grey"));
        drinkRef.add(new Letter('I', "Grey"));
        drinkRef.add(new Letter('N', "Grey"));
        drinkRef.add(new Letter('K', "Grey"));

        Guess added = new Guess("added", "drink");
        ArrayList<Letter> addedRef = new ArrayList<>();
        addedRef.add(new Letter('A', "Grey"));
        addedRef.add(new Letter('D', "Yellow"));
        addedRef.add(new Letter('D', "Grey"));
        addedRef.add(new Letter('E', "Grey"));
        addedRef.add(new Letter('D', "Grey"));

        Guess tooth = new Guess("tooth", "gooop");
        ArrayList<Letter> toothRef = new ArrayList<>();
        toothRef.add(new Letter('T', "Grey"));
        toothRef.add(new Letter('O', "Green"));
        toothRef.add(new Letter('O', "Green"));
        toothRef.add(new Letter('T', "Grey"));
        toothRef.add(new Letter('H', "Grey"));



        Assertions.assertEquals(bappleRef, bapple.getGuessLetters(),
                "Double letters should display correct colors.");
        Assertions.assertEquals(sassyRef, sassy.getGuessLetters(),
                "First 2 'S' should be grey.");
        Assertions.assertEquals(casedRef, cased.getGuessLetters(),
                "Only first two letters should be green, rest grey");
        Assertions.assertEquals(drinkRef, drink.getGuessLetters(),
                "First letter green, rest grey.");
        Assertions.assertEquals(addedRef, added.getGuessLetters(),
                "Only the first 'd' should be Yellow.");
        Assertions.assertEquals(toothRef, tooth.getGuessLetters(),
                "O's should be green.");

    }

    @Test
    @DisplayName("Testing if creates the correct guess")
    public void enterGuess() {
        FileHandler handler = new FileHandler();
        Dictionary.changeVocab(handler.parseVocabText(new File("../app/src/test/java/TestFiles/wordle-full.txt"),5));
        Dictionary.changeKeyWords(handler.parseVocabText(new File("../app/src/test/java/TestFiles/wordle-official.txt"),5));

        WordleGame game = new WordleGame(new User("BASIC"));
        game.setWordOfDay("testy");
        game.enterGuess("testy");
        Assertions.assertEquals(1, game.getNumGuesses());
    }
}