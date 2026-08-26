package webapp.dto;

import java.util.List;

public record LogDto (String userId, String username, int count, List<ExerciseDto> exercises) {

	
	public String getId() {
		return userId;
	}
	
	public String getUsername() {
		return username;
	}
	
	public int getCount() {
		return count;
	}
	
	public List<ExerciseDto> getLog(){
		return exercises;
	}
	
	
//	{
//		  username: "fcc_test",
//		  count: 1,
//		  _id: "5fb5853f734231456ccb3b05",
//		  log: [{
//		    description: "test",
//		    duration: 60,
//		    date: "Mon Jan 01 1990",
//		  }]
//		}
}
