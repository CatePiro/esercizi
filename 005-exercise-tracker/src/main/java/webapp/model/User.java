package webapp.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {
	
	private final String id;
	private String username;
	
	private List<Exercise> exercises = new ArrayList<>();

	public User() {
		id = UUID.randomUUID().toString();
	}

	public String getId() {
		return id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	
	public List<Exercise> getExercises() {
		return exercises;
	}

	public void addExercise(Exercise exercise) {
		exercises.add(exercise);
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", username=" + username + "]";
	}

}
