import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class Main {
	public static void main(String[] args) {
			//File loading section
		System.out.println("Exercise Analyzer");

		ArrayList<Exercise> exercises = new ArrayList<>();
		
		//Creates scanner on file if file is found
		Scanner scanner;
		try {
			scanner = new Scanner(new File("data/exercises.csv"));
		} catch (FileNotFoundException e) {
			System.out.println("Exercise database not found.");
			return;
		}
		
		//Skips header line
		scanner.nextLine();
		
		//Creates exercise objects from csv file
		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();
			String[] parts = line.split(",");
			
			//Skips row if it has less than 3 columns
			if (parts.length <3) {
				System.out.println("Skipping invalid CSV row.");
				continue;
			}

			String name = parts[0];
			String type = parts[1];
			
			String[] muscleArray = parts[2].split(";");
			ArrayList<String> muscles = new ArrayList<>();
			
			for (String muscle: muscleArray) {
				muscles.add(muscle);
			}

			Exercise exercise = new Exercise(name, type, muscles);
			exercises.add(exercise);

		}	
		scanner.close();

		System.out.println("Loaded " + exercises.size() + " exercises.");

			//User input section
		Scanner input = new Scanner(System.in);
			
		//Shows numbered list of exercises
		for (int i = 0; i < exercises.size(); i++) {
			System.out.println((i + 1) + ". " + exercises.get(i).getName());
		}

		System.out.print("Select exercises using numbers seperated by commas: ");
		
		
		//Gets user input
		String inputLine = input.nextLine().trim();
		input.close();

		if (inputLine.isEmpty()) {
			System.out.println("No exercises selected.");
			return;
		}


		String[] selections = inputLine.split(",");

		ArrayList<Exercise> selectedExercises = new ArrayList<>();

		//Finds selected exercises using user numbers
		for (String num : selections) {

			num = num.trim();

			try {
				int index = Integer.parseInt(num);

				if (index < 1 || index > exercises.size()) {
					System.out.println(index + " is not a valid exercise number.");
					continue;
				}

				selectedExercises.add(exercises.get(index - 1));

			} catch (NumberFormatException e) {
				System.out.println(num + " is not a valid number.");
			}
		}
		
		//Ends program if nothing is selected
		if (selectedExercises.isEmpty()) {
			System.out.println("No valid exercises selected.");
			return;
		}
		//Prints selected exercises
		System.out.println("\nYou selected: ");
		for (Exercise ex : selectedExercises) {
			System.out.println("\t- " + ex.getName());
		}
		
			//Tracking covered muscle groups section
		ArrayList<String> coveredMuscles = new ArrayList<>();
		
		//Adds all covered muscles from selected exercises
		for (Exercise exercise : selectedExercises) {
			for (String muscle : exercise.getMuscleGroups()) { 
				if (!coveredMuscles.contains(muscle)) {
					coveredMuscles.add(muscle);
				}
			}
		}
		
		//Prints out all covered muscles
		System.out.println("\nCovered Muscle Groups: ");

		if (coveredMuscles.isEmpty()) {
			System.out.println("No muscles covered");
		} else {
			for (String muscle : coveredMuscles) {
				System.out.println("\t- " + muscle);
			}
		}

			//Determine uncovered muscle groups section

		//All muscles groups
		ArrayList<String> allMuscles = new ArrayList<>();

		allMuscles.add("Chest");
		allMuscles.add("Back");
		allMuscles.add("Shoulders");
		allMuscles.add("Triceps");
		allMuscles.add("Biceps");
		allMuscles.add("Core");
		allMuscles.add("Glutes");
		allMuscles.add("Quads");
		allMuscles.add("Hamstrings");
		allMuscles.add("Calves");

		//Finds missing muscles
		ArrayList<String> uncoveredMuscles = new ArrayList<>();

		for (String muscle : allMuscles) {
			if (!coveredMuscles.contains(muscle)) {
				uncoveredMuscles.add(muscle);
			}
		}
		
		System.out.println("\nUncovered Muscle Groups:");

		if (uncoveredMuscles.isEmpty()) {
			System.out.println("\tAll muscles covered");
		} else {
			for (String muscle : uncoveredMuscles) {
				System.out.println("\t- " + muscle);
			}
		}

			//Recommendation feature
		ArrayList<Exercise> recommendedExercises = new ArrayList<>();

		for (String uncoveredMuscle : uncoveredMuscles) {
			
			for (Exercise exercise : exercises) {

				//Skip exercises already selected
				if (selectedExercises.contains(exercise)) {
					continue;
				}

				//Checks if exercise targets the uncovered muscle
				if (exercise.getMuscleGroups().contains(uncoveredMuscle)) {

					//Avoid duplicate recommendations
					if (!recommendedExercises.contains(exercise)) {
						recommendedExercises.add(exercise);
					}
				}
			}
		}

		System.out.println("\nRecommended Exercises:");

		if (recommendedExercises.isEmpty()) {
			System.out.println("\tNo recommendations available.");
		} else {
			for (Exercise exercise : recommendedExercises) {
				System.out.println("\t- " + exercise.getName());
			}
		}

	}
}
