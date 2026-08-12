# Area Painter Bot

## Description

This project uses the Becker Robots library to control a robot that fills the interior area of different randomly selected worlds. The program randomly chooses one of five available worlds, and the robot then fills the entire accessible area by placing Things on each valid tile without crossing outside of the designated area.

The robot uses a recursive flood fill algorithm to explore the area. Each tile is marked with a Thing once it has been visited, preventing the robot from repeatedly filling the same location. The robot checks all four directions and recursively explores every connected tile while staying within the boundaries of the area.

## Files

* APBot.java – Contains the robot's painting algorithm, recursive flood fill method, movement methods, and directional checking methods.
* RobotMain.java – Contains the main method used to initialize and run the program.
* RobotTask.java – Randomly selects one of the five available worlds, creates the robot, and starts the area painting process.

## Algorithm

1. Randomly select one of five available worlds.
2. Create the robot at the designated starting position.
3. Begin the recursive flood fill algorithm.
4. Place a Thing on the current tile to mark it as filled.
5. Check the north, south, east, and west directions.
6. Move into any unfilled accessible tile.
7. Recursively repeat the process for each connected tile.
8. Return to previous positions after each recursive call.
9. Stop once every accessible tile in the area has been filled.

## Key Features

* Random World Selection – One of five different worlds is randomly selected each time the program runs.
* Recursive Flood Fill – Uses recursion to systematically fill the entire accessible area.
* Boundary Detection – Checks surrounding tiles before moving to ensure the robot does not leave the designated area.
* Area Filling – Places Things on every accessible tile within the area.
* Multiple World Support – The algorithm works across five different area layouts.

## Requirements

* Java
* becker.jar (Becker Robots library)

## Concepts Demonstrated

* Object-oriented programming
* Inheritance
* Recursion
* Flood fill algorithms
* Random number generation
* Conditional statements
* Loops
* Robot navigation
* Boundary detection
