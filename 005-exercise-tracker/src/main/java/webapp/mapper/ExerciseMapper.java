package webapp.mapper;

import java.io.IOException;
import java.time.LocalDate;

import org.json.JSONObject;

import jakarta.servlet.http.HttpServletRequest;
import webapp.dto.ExerciseDto;
import webapp.model.Exercise;
import webapp.util.RequestUtils;

public class ExerciseMapper {

	public static ExerciseDto getRequestDto(HttpServletRequest request) throws IOException {

		JSONObject payload = RequestUtils.readPayload(request);

		String description = payload.getString("description");

		int duration = payload.getInt("duration");

		String dateString = payload.optString("date", null);

		LocalDate date = null;
		if (dateString != null) {
			date = LocalDate.parse(dateString);
		}

		return new ExerciseDto(description, duration, date);

	}

	public static ExerciseDto toDto(Exercise exercise) {
		return new ExerciseDto(exercise.getDescription(), exercise.getDuration(), exercise.getDate());
	}

	public static Exercise toEntity(ExerciseDto dto) {

		Exercise exercise = new Exercise();
		exercise.setDate(dto.date());
		exercise.setDescription(dto.description());
		exercise.setDuration(dto.duration());

		return exercise;

	}

}
