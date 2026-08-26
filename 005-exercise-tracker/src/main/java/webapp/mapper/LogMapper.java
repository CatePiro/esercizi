package webapp.mapper;

import java.util.List;

import webapp.dto.ExerciseDto;
import webapp.dto.LogDto;
import webapp.model.User;

public class LogMapper {

	
	public static LogDto toDto(User user) {
		
		
		List<ExerciseDto> exercises = user.getExercises().stream().map(ExerciseMapper::toDto).toList();
		
		return new LogDto(user.getId(), user.getUsername(), exercises.size(), exercises);
		
		
		
	}
}
