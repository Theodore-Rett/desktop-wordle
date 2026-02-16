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


public class GamplayTests {
    WordleGame wordleGame;
    Controller controller;

    @BeforeEach
    void setup(){
        controller = new Controller();
    }

    @Test
    @DisplayName("User init test")
    public void checkUserType(){
        User testUser = new User("test");
        wordleGame = new WordleGame(testUser);
        Users users = controller.getUsers();
        users.setCurrentUser(testUser);
        Assertions.assertEquals(users.getCurrentUser().getUserType(), User.UserType.basic,  "The user type should be basic");

        testUser = users.retrieveUser("ADMIN");
        users.setCurrentUser(testUser);
        wordleGame = new WordleGame(testUser);
        Assertions.assertEquals(users.getCurrentUser().getUserType(), User.UserType.admin,  "The user type should be admin");

        testUser = users.retrieveUser("TESTER");
        users.setCurrentUser(testUser);
        wordleGame = new WordleGame(testUser);
        Assertions.assertEquals(users.getCurrentUser().getUserType(), User.UserType.tester,  "The user type should be tester");
    }

    @Test
    @DisplayName("Check random word")
    public void randomSeedWord(){
        wordleGame = new WordleGame(new User("test"));
        String word = wordleGame.getWordOfDay();
        Assertions.assertNotNull(word, "The word should not be null");
        Assertions.assertEquals(word.length(), 5, "The word should be 5 letters long");
        wordleGame = new WordleGame(new User("test"));
        Assertions.assertNotEquals(word, wordleGame.getWordOfDay(), "The word should not be the same");
        wordleGame = new WordleGame(new User("test"));
        Assertions.assertNotEquals(word, wordleGame.getWordOfDay(), "The word should not be the same");
    }

}
