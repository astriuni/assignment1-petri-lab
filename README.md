1. What the program does

The program simulates a small colony of microbes in a Petri dish. A Microbe eats, burns energy, divides into a daughter when it has enough energy, and dies when its energy runs out. A PetriDish holds the microbes in an array and moves time forward one tick at a time. All fields are private and invalid input is replaced or rejected by the rules, so bad values never get into the objects. Main shows validation, a division and a death, and PetriTests checks the rules with normal, boundary and invalid cases.

2. How to compile and run

javac -d out src/*.java
java -cp out Main
java -cp out PetriTests

Requires Java 17 or newer.

3. Screenshots

I attached them in 'docs/'.

4. Design notes

Why there is no setter for species, energy and generation.

These fields describe what a microbe is and what happened to it, so the outside code should not change them freely. species is final: a microbe cannot turn into another species. energy is allowed to change only through eat() and live(), which keep it between 0 and 100, and through divide(). A public setter would let any code put a wrong value there. generation is set only by divide(), because it is the history of the microbe and the daughter is the only one who gets a new value.

Why tick() saves before, even though a daughter (energy <= 50) could not divide in its first tick anyway.

Daughters are added to the end of the array, so count grows while the loop runs. If the loop went up to count, it would also go through the new daughters in the same tick. A daughter has at most half of the parent's energy, so she could not divide anyway, but the loop would still be wrong. It would depend on that luck, and live() or divide() could touch a microbe that was just born. Saving before makes the loop go only through the microbes that were in the dish at the start of the tick, so daughters really start to live and divide from the next tick.

A bug I met and how I fixed it.

When I started creating classes inside the src folder in IntelliJ IDEA, the Java Class option was missing from the New menu because the directory wasn't marked as a sources root. I marked src as Sources Root, checked the SDK settings, and made sure all files were placed directly in src/ without a package declaration so the project compiles cleanly with.

5. AI use
   Tool: Gemini, Claude (Anthropic).
   What for: Understanding project requirements and folder structure, setting up a GitHub repository and making commits in IntelliJ IDEA, fixing the missing "Java Class" option in `src`.
   Which parts of the code it touched: None directly (Only general guidance, explanations, and example commit messages were discussed).
   Prompts:
   Asked how to create a GitHub repository and where to write the code for the Petri Lab assignment.
   Asked how to work with IntelliJ IDEA and how to use GitHub/commits step by step.
   Asked what to do when the "Java Class" option was missing in IntelliJ IDEA and how to commit initial project structure and `.gitignore`.
   Asked about code improvements.