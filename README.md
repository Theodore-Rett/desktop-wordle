# Wordle Game

A word guessing puzzle game that allows the user to try and find a key word, by giving different guesses. Each attempt gives coloration to each letter, green for the correct spot, yellow for in the word but an incorrect spot, and grey for a letter that is not in the word.

Each user is given six total guesses to find the key word before they lose the game. The user is able to change the length of the word they're trying to guess, with word lengths ranging from one to thirty-one. As well as "QUORDLE", which gives the option to play four WORDLE games at once.

# Project Description

A word guessing puzzle game that gives users six attempts to guess a key word, based of previous guesses. Administrators have privileges to be able to change the current dictionary used. And testers are able to set and view seed words in order to better test the program. 

This program utilizes Java 21 and JavaFX to manage the data and logic of the game, as well as providing a usable GUI for the user to see their previous attempts.


# License

Copyright 2023 Zach Rutkiewicz, Theodore Rett, Cody Steinmetz

Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with the License. You may obtain a copy of the License at
 
http://www.apache.org/licenses/LICENSE-2.0
 
Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions and limitations under the License.


We chose Apache because, it's permissive and not copy left. It allows us to maintain the original copyright patent and trademark.


# Installation Instructions

To install this program, download the WORDLE_PC.jar file. This only works for Windows operating systems, currently there is no Apple or Linux integration.

# Run Instructions

Double-click the WORDLE_PC.jar file to run the program.

# How to Use the Project

User: Enter a guess word, and check the tile colors to see the validity of your answers. Green tiles are a correct letter in the correct space. Yellow tiles are a correct letter in the wrong space. Dark grey tiles are not in the key word. You get 6 attempts before the game is over. Click "Change Length" button on the top menu to start a new game set to a different letter length. 

Admin: In the welcome screen enter "ADMIN" in the text input and click "Enter". This now allows access to the admin panel. To view global and user statistics, and change the current dictionary.

Tester: In the welcome screen enter "TESTER" in the text input and click "Enter". This now allows access the tester panel. To test new the AI solver and set seed words.

# Features

- User can play the game as many times as they want
- Quordle is fully functioning with hints and word length changing
- Has built in tester and admin menus, use ADMIN and TESTER as the username
- Admin can change and view the vocabulary file, nothing with stats in the GUI yet
- Tester can view and change the seed word, nothing done with test files or AI game

# Known Defects

- Quordle Scaling Issues
- Quordle Length over 10 display issues
- Occasional errors when exiting the file pickers
- No viewing stats during the game as an admin
- AI player is not totally functional
- TESTER stats tracking sometimes has errors

# Team A

Theodore Rett: rettt@msoe.edu

Zachary Rutkiewicz: rutkiewiczz@msoe.edu

Cody Steinmetz: steinmetzc@msoe.edu


# Acknowledgment

Dr. Derek Riley - Project Manager/Owner
