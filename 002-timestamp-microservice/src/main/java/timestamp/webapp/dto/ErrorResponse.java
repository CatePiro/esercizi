package timestamp.webapp.dto;

public record ErrorResponse(String error) {

	public String getError() {
		return error;
	}

}
