import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.io.IOException;
public class Main {
	public static void main(String[] args) throws IOException{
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
	}
}
