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

public class Stats {

    private final User globalUser;
    private User currentUser;
    private ArrayList<String> uncommonWords;

    public Stats(Users users){
        globalUser = users.retrieveUser("GLOBAL");
        currentUser = users.getCurrentUser();
        uncommonWords = generateUncommonWords();
    }

    public ArrayList<String> getUncommonWords(){
        return uncommonWords;
    }

    private ArrayList<String> generateUncommonWords(){
        if (globalUser.getCommonWords().isEmpty() || globalUser.getCommonLetters().isEmpty()){
            return null;
        }
        ArrayList<String> uncommonWords = new ArrayList<>();
        ArrayList<String> commonLetters = globalUser.getCommonLetters();
        ArrayList<String> uncommonLetters = new ArrayList<>();
        char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toUpperCase().toCharArray();
        char[] vowels = "aeiouy".toUpperCase().toCharArray();
        for (char c : alphabet) {
            String letter = String.valueOf(c);
            if (!commonLetters.contains(letter)) {
                uncommonLetters.add(letter);
            }
        }
        int iterations = 0;
        if (uncommonLetters.size() < 5){
            for (iterations = uncommonLetters.size(); iterations < 5; iterations++) {
                uncommonLetters.add(commonLetters.get(commonLetters.size()- iterations - 1));
            }
        }
        boolean hasVowels = false;
        do {
            for(char vowel : vowels){
                String letter = String.valueOf(vowel);
                if (commonLetters.contains(letter)) {
                    hasVowels = true;
                    break;
                }
            }
            if(hasVowels) {
                for (String letter1 : uncommonLetters) {
                    for (String letter2 : uncommonLetters) {
                        for (String letter3 : uncommonLetters) {
                            for (String letter4 : uncommonLetters) {
                                for (String letter5 : uncommonLetters) {
                                    String word = letter1 + letter2 + letter3 + letter4 + letter5;
                                    if (Dictionary.isWordValid(word)) {
                                        uncommonWords.add(word);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            uncommonLetters.add(commonLetters.get(commonLetters.size() - iterations - 1));
            iterations++;
        } while (uncommonWords.isEmpty());
        uncommonWords.sort((o1, o2) -> analyzeWord(o1) - analyzeWord(o2));
        return uncommonWords;
    }

    private int analyzeWord(String word){
        int score = 0;
        ArrayList<String> commonLetters = globalUser.getCommonLetters();
        ArrayList<String> commonWords = globalUser.getCommonWords();
        for(int i = 0; i < word.length(); i++){
            if(commonLetters.contains(word.substring(i, i+1))){
                score += commonLetters.indexOf(word.substring(i, i+1));
            }
        }
        if(commonWords.contains(word)){
            score += commonWords.indexOf(word) * 25;
        }
        return score;
    }
}
