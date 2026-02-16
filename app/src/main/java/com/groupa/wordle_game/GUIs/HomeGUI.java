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
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.TextField;


/**
 * GUI set up for home screen
 */
public class HomeGUI {

    @FXML
    protected TextField uidBox;

    @FXML
    protected void startGame(ActionEvent event){
        controller.updateScene("game");
        controller.startGame();
    }

    @FXML
    protected void startQGame(ActionEvent event){
        controller.updateScene("qgame");
        controller.qStartGame();
    }

    private Controller controller;


    /**
     * Displays the tester button
     * @param homeScene the home screen
     */
    public void displayTesterButton(Scene homeScene){
        homeScene.lookup("#testButton").setVisible(true);
    }

    /**
     * Displays the admin button
     * @param homeScene the home screen
     */
    public void displayAdminButton(Scene homeScene){
        homeScene.lookup("#adminButton").setVisible(true);
    }

    /**
     * Sets the controller to the primary controller
     * @param primaryController the controller
     */
    public void setPrimaryController(Controller primaryController) {
        controller = primaryController;
    }

    /**
     * Sets the user given by the player
     */
    public void updateUser(){
        controller.setUser(uidBox.getText());
    }

}
