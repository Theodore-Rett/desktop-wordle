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
import javafx.scene.Scene;
import javafx.scene.control.Label;

/**
 * GUI for the loss screen
 */
public class LoseGUI {
    private Controller controller;

    /**
     * Sets the primary controller of the GUI
     * @param primaryController the controller
     */
    public void setPrimaryController(Controller primaryController) {
        controller = primaryController;
    }

    /**
     * Plays the game again
     */
    public void playAgain(){
        controller.playAgain();
    }

    /**
     * Exits the game
     */
    public void exit(){
        System.exit(0);
    }

    /**
     * Opens up the stats window
     */
    public void displayStats(){
        controller.updateScene("stats");
    }

    /**
     * Updates the word to show the user when they get it wrong
     * @param wod the word of the day
     * @param scene the scene to update
     */
    public void updateWord(String wod, Scene scene){
        ((Label)scene.lookup("#loseLabel")).setText("The word of the day was: " + wod);
    }

    /**
     * Updates the word to show the user when they get it wrong for quordle
     * @param wod the words of the day
     * @param scene the scene to update
     */
    public void updateWord(String[] wod, Scene scene){
        ((Label)scene.lookup("#loseLabel")).setText("The words of the day were: " + wod[0]
                + ", " + wod[1] + ", " + wod[2] + ", " + wod[3]);
    }
}
