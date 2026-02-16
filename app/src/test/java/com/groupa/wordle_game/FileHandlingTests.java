/*
 * Course: SWE 2710 - 111
 * Term: Fall 2023
 * Wordle Game
 * Team: A
 * Created: 10/13/23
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

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;

public class FileHandlingTests {
    FileHandler fileHandler;
    @BeforeEach
    void setUp(){
        fileHandler = new FileHandler();
    }

    @Test
    @DisplayName("File Validation")
    public void fileValidator(){
        boolean valid = fileHandler.
                isFileValid(new File("../app/src/test/java/TestFiles/wordle-official.txt"));
        boolean otherValid = fileHandler.
                isFileValid(new File("../app/src/test/java/TestFiles/wordle-full.txt"));
        boolean spaces = fileHandler.
                isFileValid(new File("../app/src/test/java/TestFiles/spaceFile.txt"));
        boolean picture = fileHandler.
                isFileValid(new File("../app/src/test/java/TestFiles/testImage.jpg"));
        boolean doesNotExist = fileHandler.
                isFileValid(new File("DNE"));
        boolean emptyFile = fileHandler.
                isFileValid(new File("../app/src/test/java/TestFiles/empty.txt"));
        boolean justSpaces = fileHandler.
                isFileValid(new File("../app/src/test/java/TestFiles/spaces.txt"));
        boolean gap = fileHandler.
                isFileValid(new File("../app/src/test/java/TestFiles/differingLengths.txt"));

        Assertions.assertTrue(valid, "The method should return true when given a valid .txt file.");
        Assertions.assertTrue(otherValid, "The method should return true when given a valid .txt file.");
        Assertions.assertFalse(spaces, "The method should return false when given a .txt file with spaces.txt.");
        Assertions.assertFalse(picture, "The method should return false when given a non .txt file.");
        Assertions.assertFalse(doesNotExist, "The method should return false when the file does not exist.");
        Assertions.assertFalse(emptyFile, "The method should return false when the file is empty.txt");
        Assertions.assertFalse(justSpaces, "The method should return false when the file contains only spaces.txt.");
        Assertions.assertFalse(gap, "The method should return false when the file contains a gap line");
    }

    @Test
    @DisplayName("Testing Invalid Input")
    public void parseVocabInvalid(){
        ArrayList<String> negativeLength = fileHandler.parseVocabText(new File("../app/src/test/java/TestFiles/wordle-official.txt"), -1);
        ArrayList<String> zeroLength = fileHandler.parseVocabText(new File("../app/src/test/java/TestFiles/wordle-official.txt"), 0);
        ArrayList<String> nullFile = fileHandler.parseVocabText((File) null, 5);

        Assertions.assertNull(negativeLength, "When given a negative length, the method should return null.");
        Assertions.assertNull(zeroLength, "When given a word length of zero, the method should return null.");
        Assertions.assertNull(nullFile, "When the file given is null, the method should return null.");
    }

    @Test
    @DisplayName("Word length validation")
    public void wordLengthValidation(){

        ArrayList<String> length2 = fileHandler.parseVocabText(new File("../app/src/test/java/TestFiles/differingLengths.txt"), 2);
        ArrayList<String> test2= new ArrayList<>();
        test2.add("to");
        test2.add("me");

        ArrayList<String> length3 = fileHandler.parseVocabText(new File("../app/src/test/java/TestFiles/differingLengths.txt"), 3);
        ArrayList<String> test3 = new ArrayList<>();
        test3.add("cat");
        test3.add("two");

        ArrayList<String> length4 = fileHandler.parseVocabText(new File("../app/src/test/java/TestFiles/differingLengths.txt"), 4);
        ArrayList<String> test4 = new ArrayList<>();
        test4.add("free");
        test4.add("four");

        ArrayList<String> length5 = fileHandler.parseVocabText(new File("../app/src/test/java/TestFiles/differingLengths.txt"), 5);
        ArrayList<String> test5 = new ArrayList<>();
        test5.add("hello");
        test5.add("space");
        test5.add("sting");

        ArrayList<String> length6 = fileHandler.parseVocabText(new File("../app/src/test/java/TestFiles/differingLengths.txt"), 6);
        ArrayList<String> test6 = new ArrayList<>();
        test6.add("follow");

        Assertions.assertEquals(length2, test2, "List must include all words of length 2");
        Assertions.assertEquals(length3, test3, "List must include all words of length 3");
        Assertions.assertEquals(length4, test4, "List must include all words of length 4");
        Assertions.assertEquals(length5, test5, "List must include all words of length 5");
        Assertions.assertEquals(length6, test6, "List must include all words of length 6");
    }
}