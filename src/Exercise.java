import java.util.ArrayList;

public class Exercise {
	private String name;
	private String type;
	private ArrayList<String> muscleGroups;

	public Exercise(String name, String type, ArrayList<String> muscleGroups) {
		this.name = name;
		this.type = type;
		this.muscleGroups = muscleGroups;
	}

	public String getName() {
		return name;
	}

	public String getType() {
		return type;
	}

	public ArrayList<String> getMuscleGroups() {
		return muscleGroups;
	}	
}
