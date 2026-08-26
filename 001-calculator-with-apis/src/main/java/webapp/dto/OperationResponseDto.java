package webapp.dto;

public record OperationResponseDto(double result) {

	// getter per new JSONObject(Object bean)
	public double getResult() {
		return result;
	}

}
