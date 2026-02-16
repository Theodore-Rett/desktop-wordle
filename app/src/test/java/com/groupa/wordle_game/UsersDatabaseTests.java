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

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import java.io.File;
import java.security.NoSuchAlgorithmException;

public class UsersDatabaseTests {

    @Test
    @DisplayName("Encrypting and Decrypting test content")
    public void encryptingAndDecrypting() {
        String originalContent = "foobar\n";
        SecretKey secretKey = null;
        File database = new File("Test.enc");
        try {
            secretKey = KeyGenerator.getInstance("AES").generateKey();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

        FileEncryption fileEncrypterDecrypter = new FileEncryption(secretKey, "AES/CBC/PKCS5Padding");
        fileEncrypterDecrypter.encrypt(originalContent, database);

        String decryptedContent = fileEncrypterDecrypter.decrypt(database);
        System.out.println("decryptedContent: " + decryptedContent);
        Assertions.assertEquals(decryptedContent, originalContent);


    }

    @Test
    @DisplayName("Writing to and Reading from database")
    public void writingToAndReadingFromDatabase(){
        Users users = new Users(true);
        users.addUser(new User("test"));

        users.retrieveUser("test").setStreak(10);
        users.updateStatsDatabase();

        users = new Users(true);
        Assertions.assertEquals(10, users.retrieveUser("test").getStreak());
    }

    @Test
    @DisplayName("Test Letter Frequencies Sorting")
    public void testLetterFrequenciesSorting() {
        User user = new User("testUser");

        user.enterLetter("a");
        user.enterLetter("b");
        user.enterLetter("a");
        user.enterLetter("c");
        user.enterLetter("b");
        user.enterLetter("b");

        Assertions.assertEquals("[b, a, c]", user.getCommonLetters().toString());
        Assertions.assertEquals("[3, 2, 1]", user.getFrequencyOfLetters().toString());
    }

    @Test
    @DisplayName("Test Word Frequencies Sorting")
    public void testWordFrequenciesSorting() {
        User user = new User("testUser");

        user.enterWord("apple");
        user.enterWord("banana");
        user.enterWord("apple");
        user.enterWord("carrot");
        user.enterWord("banana");
        user.enterWord("banana");

        Assertions.assertEquals("[banana, apple, carrot]", user.getCommonWords().toString());
        Assertions.assertEquals("[3, 2, 1]", user.getFrequencyOfWords().toString());
    }

    @Test
    @DisplayName("Saving and Loading User Entered Letters")
    public void savingAndLoadingUserEnteredLetters() {
        Users users = new Users(true);
        User user = new User("testUser");
        users.addUser(user);

        // Enter letters and save to database
        user.enterLetter("x");
        user.enterLetter("y");
        users.updateStatsDatabase();

        // Load from database
        users = new Users(true);
        User loadedUser = users.retrieveUser("testUser");

        Assertions.assertEquals("[x, y]", loadedUser.getCommonLetters().toString());
    }

    @Test
    @DisplayName("Saving and Loading User Entered Words")
    public void savingAndLoadingUserEnteredWords() {
        Users users = new Users(true);
        User user = new User("testUserWords");
        users.addUser(user);

        // Enter words and save to database
        user.enterWord("hello");
        user.enterWord("world");
        users.updateStatsDatabase();

        // Load from database
        users = new Users(true);
        User loadedUser = users.retrieveUser("testUserWords");

        Assertions.assertEquals("[hello, world]", loadedUser.getCommonWords().toString());
    }

}
