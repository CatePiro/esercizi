package webapp.model;

import java.time.LocalDate;

public class Exercise {

	private String description;
	private int duration;
	private LocalDate date;

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;

		if (date == null) {
			this.date = LocalDate.now();
		}
	}

}
