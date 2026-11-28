# Exercise-Analyser

A Java program that will analyze exercises/stretches and display the covered muscle groups and the missing muscle groups.

## The Problem / Goal

I love to run and workout, so I know stretching is very important, but I always have to look at which stretches and which workouts cover what muscle groups and areas. It becomes tedious and confusing to find which stretches and exercises I should be doing, so I wanted to create a program that can help to make it easier.

## MVP Scope

The minimum viable product (MVP) will:

- Store a database of exercises and their associated muscle groups
- Allow users to select one or more exercises
- Read exercise data from a CSV file
- Analyze and display covered and uncovered muscle groups

## How It Works

The application loads exercise data from a CSV file. Each exercise is associated with one or more muscle groups.

The user selects the exercises they have completed, and the program:

1. Loads exercise information from the database.
2. Collects the selected exercises.
3. Determines which muscle groups are covered.
4. Identifies muscle groups that are not covered.
5. Displays the results.

## System Diagram

![System Diagram](docs/System-Diagram.drawio.png)

## Eisenhower Matrix

[Eisenhower Matrix PDF](docs/Eisenhower-Matrix.pdf)

## Tech Stack

- **Language:** Java
- **Libraries/Packages:** Java Collections Framework (`ArrayList`), `java.io`, `java.util`
- **Data Storage:** CSV files
- **GUI Framework (scheduled):** Java Swing
- **External Tools:** Git, Github, IntelliJ IDEA

## Setup

### Requirements

- Java JDK 17 or newer
- Git

Clone the repository:
```bash
git clone https://github.com/lucademaso/Exercise-Analyser.git
cd Exercise-Analyser
```

Compile the project:

```bash
javac src/*.java
```


## Usage

Run the application:

```bash
java -cp src Main
```

The program will display available exercises and prompt the user to select one or more exercises.

## Example Run

Printed:

```text
Exercise Analyzer
Loaded 9 exercises.
1. Pushups
2. Squats
3. Hamstring Stretch
4. Running
5. Pullups
6. Bent Over Rows
7. Plank
8. Calf Raises
9. Bicep Curls
```

Input:

```text
Select exercises using numbers separated by commas: 1,4
```

Output:

```text
You selected:
    - Pushups
    - Running

Covered Muscle Groups:
    - Chest
    - Shoulders
    - Triceps
    - Quads
    - Hamstrings
    - Calves

Uncovered Muscle Groups:
    - Back
    - Biceps
    - Core
    - Glutes

Recommended Exercises:
    - Pullups
    - Bent Over Rows
    - Bicep Curls
    - Plank
    - Squats
```

## Demo

Video Walkthrough: https://youtu.be/Kbqrc6hws0c

## Roadmap

- [x] Recommend exercises that target neglected muscle groups
- [ ] Differentiate between primary and secondary muscle groups
- [ ] Track workout/stretch history across multiple days
- [ ] Add a GUI for selsecting exercises and viewing results
- [ ] Allow users to create new exercises

## Author

Luca De Maso
Github: https://github.com/lucademaso

