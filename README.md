# 🎲 Number Guessing Game
A fun, interactive console-based game where the computer selects a random number, and the player must guess it.
The program provides feedback (Higher/Lower) to guide the player toward the correct answer.

🎮 Game Rules

 1. The system generates a random secret number between a specific range (e.g., 1 to 100).

 2. The player enters a guess.

 3. The system compares the guess to the secret number:

    - If the guess is too high, the system says "Lower!"

    - If the guess is too low, the system says "Higher!"

    - If the guess is correct, the game ends and displays the total number of attempts.

✨ Features

  - Random Number Generation: Uses system libraries to ensure the number is different every time.

  - Attempt Counter: Tracks how many tries it takes the user to win.

  - Input Validation: (Optional) Handles invalid inputs like text or out-of-range numbers.

  - Replayability: Allows the user to play multiple rounds without restarting the program.

🛠️ Logic Flow

Mathematically, the game logic is a simple comparison loop:
Let $x$ be the secret number and $y$ be the user's guess.
 
   - Condition 1: If y > x ---> Output: "Too High"
   - Condition 2: If y < x ---> Output: "Too Low"
   - Condition 3: If y = x ---> Output: "Correct! You Win."

🚀 How to Run

  1. Clone the repository:

         Bash
     
         git clone https://github.com/your-username/number-guessing-game.git
          cd number-guessing-game

  2. Compile the code: (Assuming Java, but applicable to C++/C#)

         Bash

         javac GuessingGame.java

  3. Start the game

         Bash

         java GuessingGame

💻 Gameplay Example

Here is a preview of what the console interaction looks like:     

                 Plaintext

                 --- Welcome to the Number Guessing Game! ---
                  I have picked a number between 1 and 100.
                  Can you guess what it is?

                  Enter your guess: 50
                  > Too low! Try again.

                  Enter your guess: 75
                  > Too high! Try again.

                  Enter your guess: 62
                  > Correct! The number was 62.
                 🏆 It took you 3 attempts to win.


🔮 Future Improvements

Here are some ideas I plan to add to this project:

  - Difficulty Levels: (Easy: 1-10, Medium: 1-100, Hard: 1-1000).

  - Limited Attempts: Restricting the user to only 5 or 10 lives.

  - Scoreboard: Saving the best score (fewest attempts) to a file.

🤝 Contributing

Found a bug or have a suggestion to make the game more fun? Feel free to fork the repo and submit a pull request!                 
