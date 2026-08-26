package webapp.dto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public record ExerciseDto(String description, int duration, LocalDate date) {

	public String getDescription() {
		return description;
	}

	public int getDuration() {
		return duration;
	}

	public String getDate() {

		final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("EEE MMM dd yyyy");

		return date.format(dateTimeFormatter);
	}

}
