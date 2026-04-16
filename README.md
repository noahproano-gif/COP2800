This is my "game with java and a LLM" for my Programing in Java class at MDC, COP2800. It is a Number guessing game and the LLM or AI System of choice was Gemini. 
I prompted Gemini to make a this game then modify it with at least 10 follow up prompts. It should start with "Hello, Welcome to the Number guessing game". There will be 3 kinds of modes the player has to choose before starting the game: easy, normal, and hard. If the player chooses easy mode, the program should pick a random number between 1 and 100 that the player has to guess, the program will give the player 10 chances to guess correctly and 5 hints. If the player chooses normal mode, the program picks a random number between 1 and 500 that the player has to guess, the program will give the player 5 chances to guess correctly and 3 hints. If the player chooses hard mode, The program picks a random number between 1 and 1,000 that the player has to guess, the program will give the player 3 chances to guess correctly and 1 hint. If the player guesses the number correctly before running out of chances, then the program ends the game with "Congratulations" and restarts, but if the player guesses incorrectly too many times, then the program ends the game with "Too bad" and restarts.

Follow up Prompts
1 - If player guess is close to answer, program says "Warmer".
2 - If player guess is far from answer, program says "Colder".
3 - Give the player the option to choose a different mode every time the game restarts. 
4 - If the player decides to exit or quit during the game, make the program ask "Are you sure?".
5 - If the player chooses the easy game mode, make the hints easy.
6 - If the player chooses the normal game mode, make the hints normal.
7 - If the player chooses the hard game mode, make the hints hard.
8 - If he guesses a number below 1, tell them they can't do that.
9 - If player guesses a number higher than the number limit in the selected game mode, tell them they can't do that.
10 - If the player wins the game before using up all the hints, make the program complement him.
