package timestamp.webapp.service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import timestamp.webapp.dto.DateResponse;

public class DateService {

	private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.RFC_1123_DATE_TIME;

	/*
	private static final String DATE_PATTERN = "\\d{2,4}-\\d{1,2}-\\d{1,2}";

	private boolean isDate(String date) {
		return date.matches(DATE_PATTERN);
	}
	*/
	
	public DateResponse getDateInfo(String segment) {
		try {
			long unix = Long.parseLong(segment);
			return getByUnix(unix);
		} catch (Exception e) {
			return getByDate(segment);
		}
	}

	public DateResponse getByUnix(Long unix) {
		Instant instant = Instant.ofEpochSecond(unix);
		LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneOffset.UTC);
		String dateFormat = formatDate(dateTime);
		return new DateResponse(unix, dateFormat);
	}

	public DateResponse getByDate(String dateString) throws DateTimeParseException {

		LocalDate date = null;

		if (dateString == null || dateString.isEmpty()) {
			date = LocalDate.now();
		} else {
			date = LocalDate.parse(dateString);
		}

		LocalDateTime dateTime = LocalDateTime.of(date, LocalTime.MIDNIGHT);

		long unix = dateTime.toEpochSecond(ZoneOffset.UTC);
		String utc = formatDate(dateTime);

		return new DateResponse(unix, utc);
	}

	private String formatDate(LocalDateTime dateTime) {
		return dateTime.atZone(ZoneOffset.UTC).format(DATE_TIME_FORMATTER);
	}

}
