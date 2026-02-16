package com.groupa.wordle_game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class UncommonWordsTests {
    Controller controller;
    @BeforeEach
    void setup(){
        controller = new Controller();
    }

    @Test
    @DisplayName("User init test")
    public void printUncommonWords(){
        Stats stats = new Stats(controller.getUsers());
        ArrayList<String> uncommonWords = stats.getUncommonWords();
        for (String word : uncommonWords){
            System.out.println(word);
        }
    }
}
