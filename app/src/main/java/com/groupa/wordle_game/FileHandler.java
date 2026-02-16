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

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Handles submitted files
 */
public class FileHandler {

    /**
     * Initializes the file handler class
     */
    public FileHandler(){

    }

    /**
     * Checks if a file is valid
     * @param file the desired file
     * @return true if the file is valid, false if not
     */
    public boolean isFileValid(File file){

        if(file == null || !file.getPath().endsWith(".txt")){
            return false;
        }

        Scanner reader;

        try{
            reader = new Scanner(file);
        } catch (FileNotFoundException e) {
            return false;
        }

        int counter = 0;

        boolean valid = true;
        while(reader.hasNextLine() && valid){
            counter++;
            String line = reader.nextLine();
            if(line.contains(" ") || line.isEmpty()){
                valid = false;
            }
        }

        if(counter > 0){
            return valid;
        }
        return false;
    }

    /**
     * Parses through new vocab file, ignores any invalid words (length)
     * @param file the desired file
     * @param wordLength the length required of all words
     * @return ArrayList of all new valid words
     */
    public ArrayList<String> parseVocabText(File file, int wordLength){
        if(wordLength <= 0){
            return null;
        }

        if(file == null){
            return null;
        }

        Scanner reader;

        try {
            reader = new Scanner(file);
        } catch (FileNotFoundException e) {
            return null;
        }

        return getStrings(wordLength, reader);

    }

    /**
     * Parses through new vocab file, ignores any invalid words (length)
     * @param file the desired file
     * @param wordLength the length required of all words
     * @return ArrayList of all new valid words
     */
    public ArrayList<String> parseVocabText(InputStream file, int wordLength){
        if(wordLength <= 0){
            return null;
        }

        if(file == null){
            return null;
        }

        Scanner reader;

        reader = new Scanner(file);
        return getStrings(wordLength, reader);

    }

    /**
     * Outputs the test file
     * @param guesses the guesses made
     * @param wordOfDay the word of the day
     */
    public void outputTestFile(ArrayList<Guess> guesses, String wordOfDay) {
        File file = new File(System.getProperty("user.home") + "/test.txt");
        if (file.exists()) {
            file.delete();
        }
        StringBuilder output = new StringBuilder();
        output.append(wordOfDay);
        output.append("\n");
        for (Guess guess : guesses) {
            for (Letter letter : guess.getGuessLetters()) {
                output.append(letter.character());
            }
            output.append("\n");
        }
        FileWriter writer;
        try {
            writer = new FileWriter(file);
            writer.write(output.toString());
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Parses through the test file
     * @param file the desired file
     * @return ArrayList of all guesses
     */
    public ArrayList<Guess> parseTestFile(File file, String wordOfDay){
        ArrayList<Guess> guesses = new ArrayList<>();
        Scanner reader;
        try {
            reader = new Scanner(file);
        } catch (FileNotFoundException e) {
            return null;
        }
        while (reader.hasNextLine()) {
            String guess = reader.nextLine();
            guesses.add(new Guess(guess, wordOfDay));
        }
        return guesses;
    }

    private ArrayList<String> getStrings(int wordLength, Scanner reader) {
        ArrayList<String> words = new ArrayList<>();

        while(reader.hasNextLine()) {
            String nextWord = reader.nextLine();
            if (nextWord.length() == wordLength) {
                words.add(nextWord.toUpperCase());
            }
        }
        return words;
    }
}