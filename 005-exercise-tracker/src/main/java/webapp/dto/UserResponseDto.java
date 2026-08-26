package webapp.dto;

public record UserResponseDto(String id, String username) {

	public String getId() {
		return id;
	}

	public String getUsername() {
		return username;
	}

}
