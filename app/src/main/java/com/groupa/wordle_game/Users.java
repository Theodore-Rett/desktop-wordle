/*
 * Course: SWE 2710 - 111
 * Term: Fall 2023
 * Wordle Game
 * Team: A
 * Created: 2023-09-19
 */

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

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Database of Users
 */
public class Users {

    private static ArrayList<User> users;
    private User currentUser;

    private static File database;

    private final FileEncryption encrypterDecrypter;



    /**
     * Initializes the user class
     */
    public Users() {
        SecretKey secretKey;
        byte[] encoded = HexFormat.of().parseHex("0e3effe493ac1c77d557459987a1ffa6");
        secretKey = new SecretKeySpec(encoded, "AES");

        encrypterDecrypter = new FileEncryption(secretKey, "AES/CBC/PKCS5Padding");

        boolean exists;
        exists = !(new File(System.getProperty("user.home") + "/AppData/Local/WordleA").mkdirs());
        database = new File(System.getProperty("user.home") + "/AppData/Local/WordleA/database");
        try {
            exists = !database.createNewFile();
        } catch (Exception e) {
            System.out.println("Error creating database file");
        }
        users = new ArrayList<>();
        if (exists) {
            readFromDatabase();
        } else {
            users.add(new User("ADMIN", User.UserType.admin));
            users.add(new User("TESTER", User.UserType.tester));
            users.add(new User("GLOBAL", User.UserType.basic));
            populateDefaultDatabase();
        }

    }

    /**
     * Initializes a test database of the users class
     * @param test specifies a test creation
     */
    public Users(boolean test) {
        SecretKey secretKey = null;
        byte[] encoded = HexFormat.of().parseHex("0e3effe493ac1c77d557459987a1ffa6");
        secretKey = new SecretKeySpec(encoded, "AES");

        encrypterDecrypter = new FileEncryption(secretKey, "AES/CBC/PKCS5Padding");

        boolean exists = false;
        exists = !(new File(System.getProperty("user.home") + "/AppData/Local/WordleA").mkdirs());
        database = new File(System.getProperty("user.home") + "/AppData/Local/WordleA/databaseTest");
        try {
            exists = !database.createNewFile();
        } catch (Exception e) {
            System.out.println("Error creating database file");
        }
        users = new ArrayList<>();
        if (exists) {
            readFromDatabase();
        } else {
            users.add(new User("ADMIN", User.UserType.admin));
            users.add(new User("TESTER", User.UserType.tester));
            users.add(new User("GLOBAL", User.UserType.basic));
            populateDefaultDatabase();
        }
    }

    /**
     * Updates the statistics of the database
     */
    public void updateStatsDatabase(){
        StringBuilder sb = new StringBuilder();
        for (User user: users){
            if(!user.getUid().equals("DEFAULT")) {
                sb.append(user);
            }
        }
        encrypterDecrypter.encrypt(sb.toString(), database);
    }


    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Gets the type of User the user is
     * @param user the user being checked
     * @return the users type: user, admin, tester
     */
    public User.UserType getUserPermissions(User user){
        return user.getUserType();
    }

    /**
     * Gets a specific user
     * @param uid the user's id
     * @return the user profile
     */
    public User retrieveUser(String uid){
        for(User user: users){
            if (user.getUid().equals(uid)){
                return user;
            }
        }
        return null;
    }

    /**
     * Sets the new current user
     * @param currentUser the user being set
     */
    public void setCurrentUser(User currentUser){
        this.currentUser = currentUser;
    }

    /**
     * Adds a new user, that is the current user
     * @param currentUser the new user
     */
    public void addUser(User currentUser){
        users.add(currentUser);
    }

    /**
     * For testing only
     * @return the current database
     */
    public File getDatabase() {
        //TODO
        return database;
    }

    /**
     * Reads the database
     */
    public static void remakeDatabase() {
        database = new File(System.getProperty("user.home") + "/AppData/Local/WordleA/database");
        database.delete();
        try {
            database.createNewFile();
        } catch (Exception e) {
            System.out.println("Error creating database file");
        }
        users = new ArrayList<>();
        users.add(new User("ADMIN", User.UserType.admin));
        users.add(new User("TESTER", User.UserType.tester));
        users.add(new User("GLOBAL", User.UserType.basic));
    }

    private void readFromDatabase() {
        String content = encrypterDecrypter.decrypt(database);
        System.out.println(content);
        try (Scanner scanner = new Scanner(content)){
            while (scanner.hasNextLine()) {
                String[] user = splitIgnoringBrackets(scanner.nextLine());
                users.add(new User(user[0]));
                retrieveUser(user[0]).updateUser(user);
            }
        } catch (Exception e) {
            System.out.println("Error reading from database file: ");
            e.printStackTrace();
        }
    }

    private static String[] splitIgnoringBrackets(String input) {
        ArrayList<String> tokens = new ArrayList<>();
        Matcher matcher = Pattern.compile("[^,\\[\\]]+|\\[[^\\]]*\\]").matcher(input);
        while (matcher.find()) {
            tokens.add(matcher.group());
        }
        return tokens.toArray(new String[0]);
    }

    private void populateDefaultDatabase() {
        StringBuilder sb = new StringBuilder();
        for (User user: users){
            sb.append(user.toString());
        }
        encrypterDecrypter.encrypt(sb.toString(), database);
    }
}