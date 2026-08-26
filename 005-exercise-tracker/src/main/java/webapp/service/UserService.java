package webapp.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import webapp.dto.ExerciseDto;
import webapp.dto.LogDto;
import webapp.dto.UserRequestDto;
import webapp.dto.UserResponseDto;
import webapp.exception.UserNotFoundException;
import webapp.mapper.ExerciseMapper;
import webapp.mapper.LogMapper;
import webapp.mapper.UserMapper;
import webapp.model.Exercise;
import webapp.model.User;

public class UserService {

	private final static Map<String, User> users = new HashMap<>();

	public UserResponseDto createUser(UserRequestDto dto) {

		User user = new User();
		user.setUsername(dto.username());

		users.put(user.getId(), user);

		return UserMapper.toDto(user);
	}

	public List<UserResponseDto> getAll() {
		return users.values().stream().map(UserMapper::toDto).toList();
	}

	public void addExercise(String userId, ExerciseDto exerciseDto) {

		User user = users.get(userId);

		if (user == null) {
			throw new UserNotFoundException("Utente non trovato");
		}

		Exercise exercise = ExerciseMapper.toEntity(exerciseDto);
		user.addExercise(exercise);

	}

	
	public LogDto getUserLog(String userId) {

		User user = users.get(userId);

		if (user == null) {
			throw new UserNotFoundException("Utente non trovato");
		}
		
		return LogMapper.toDto(user);

	}
	
}
