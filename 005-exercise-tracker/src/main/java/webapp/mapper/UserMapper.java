package webapp.mapper;

import java.io.IOException;

import org.json.JSONObject;

import jakarta.servlet.http.HttpServletRequest;
import webapp.dto.UserRequestDto;
import webapp.dto.UserResponseDto;
import webapp.model.User;
import webapp.util.RequestUtils;

public class UserMapper {

	public static UserRequestDto getRequestDto(HttpServletRequest request) throws IOException {

		JSONObject payload = RequestUtils.readPayload(request);

		String username = payload.getString("username");

		return new UserRequestDto(username);

	}

	public static User toEntity(HttpServletRequest request) throws IOException {

		JSONObject payload = RequestUtils.readPayload(request);

		String username = payload.getString("username");

		UserRequestDto dto = new UserRequestDto(username);

		return toEntity(dto);

	}
	
	public static UserResponseDto toDto(User user) {

		return new UserResponseDto(user.getId(), user.getUsername());

	}

	public static User toEntity(UserRequestDto dto) {

		User user = new User();
		user.setUsername(dto.username());

		return user;

	}
}
