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

import com.groupa.wordle_game.GUIs.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


import java.util.Objects;

/**
 * Runs the program, by initializing the GUI and launching it.
 */
public class Driver extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {


        //Home Loader Instantiation
        FXMLLoader homeLoader = new FXMLLoader();
        //Get root
        Parent homePage = homeLoader.load(Objects.requireNonNull(getClass().getClassLoader().
                getResource("HomePage.fxml")).openStream());

        //Primary (main) Stage/Window
        primaryStage.setTitle("Wordle");
        Scene homeScene = new Scene(homePage);
        primaryStage.setScene(homeScene);
        primaryStage.show();


        //Game Loader Instantiation
        FXMLLoader gameLoader = new FXMLLoader();
        Parent gamePage = gameLoader.load(Objects.requireNonNull(getClass().getClassLoader().
                getResource("GamePage.fxml")).openStream());

        //Win Loader Instantiation
        FXMLLoader winLoader = new FXMLLoader();
        Parent winPage = winLoader.load(Objects.requireNonNull(getClass().getClassLoader().
                getResource("WinPage.fxml")).openStream());

        //Lose Loader Instantiation
        FXMLLoader loseLoader = new FXMLLoader();
        Parent losePage = loseLoader.load(Objects.requireNonNull(getClass().getClassLoader().
                getResource("LosePage.fxml")).openStream());

        //Stats Loader Instantiation
        FXMLLoader statsLoader = new FXMLLoader();
        Parent statsPage = statsLoader.load(Objects.requireNonNull(getClass().getClassLoader().
                getResource("StatsPage.fxml")).openStream());

        //QGame Loader Instantiation
        FXMLLoader qgameLoader = new FXMLLoader();
        Parent qgamePage = qgameLoader.load(Objects.requireNonNull(getClass().getClassLoader().
                getResource("QGamePage.fxml")).openStream());

        Scene gameScene = new Scene(gamePage);
        Scene winScene = new Scene(winPage);
        Scene loseScene = new Scene(losePage);
        Scene statsScene = new Scene(statsPage);
        Scene qgameScene = new Scene(qgamePage);

        gameScene.getStylesheets().add(Objects.requireNonNull(getClass().getClassLoader().
                getResource("gameStyle.css")).toExternalForm());
        qgameScene.getStylesheets().add(Objects.requireNonNull(getClass().getClassLoader().
                getResource("QgameStyle.css")).toExternalForm());
        homeScene.getStylesheets().add(Objects.requireNonNull(getClass().getClassLoader().
                getResource("homeStyle.css")).toExternalForm());

        Scene[] scenes = {homeScene, gameScene, winScene, loseScene, statsScene, qgameScene};


        Controller mainGameController = new Controller(scenes, primaryStage);

        //Get Controller
        HomeGUI homeController = homeLoader.getController();
        GameGUI gameController = gameLoader.getController();
        WinGUI winController = winLoader.getController();
        LoseGUI loseController = loseLoader.getController();
        StatsGUI statsController = statsLoader.getController();
        QGameGUI qgameController = qgameLoader.getController();


        homeController.setPrimaryController(mainGameController);
        gameController.setPrimaryController(mainGameController);
        winController.setPrimaryController(mainGameController);
        loseController.setPrimaryController(mainGameController);
        statsController.setPrimaryController(mainGameController);
        qgameController.setPrimaryController(mainGameController);

    }


}