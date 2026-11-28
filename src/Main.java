import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.io.IOException;
public class Main {
	public static void main(String[] args) throws IOException {
			//File loading section
		System.out.println("Exercise Analyzer");

		ArrayList<Exercise> exercises = new ArrayList<>();


		Scanner scanner = new Scanner(new File("data/exercises.csv"));
		
		//Skips header line
		scanner.nextLine();
		
		//Creates exercise objects from csv file
		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();
			String[] parts = line.split(",");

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
		String[] selections = input.nextLine().split(",");

		ArrayList<Exercise> selectedExercises = new ArrayList<>();

		//Finds selected exercises using user numbers
		for (String num : selections) {
			int index = Integer.parseInt(num);
			selectedExercises.add(exercises.get(index - 1));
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

		for (String muscle : coveredMuscles) {
			System.out.println("\t- " + muscle);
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

		for (String muscle : uncoveredMuscles) {
			System.out.println("\t- " + muscle);
		}

	}
}
