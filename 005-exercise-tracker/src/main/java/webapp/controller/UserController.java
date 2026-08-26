package webapp.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import webapp.dto.ExerciseDto;
import webapp.dto.LogDto;
import webapp.dto.UserRequestDto;
import webapp.dto.UserResponseDto;
import webapp.exception.UserNotFoundException;
import webapp.mapper.ExerciseMapper;
import webapp.mapper.UserMapper;
import webapp.service.UserService;
import webapp.util.ResponseUtils;

import java.io.IOException;
import java.util.List;

@WebServlet("/api/users/*")
public class UserController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private final UserService userService = new UserService();

	public UserController() {
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String[] pathSegments = getPathSegments(request);

		if (pathSegments.length == 0) {
			List<UserResponseDto> users = userService.getAll();
			ResponseUtils.sendJsonArray(response, users);
			return;
		}

		try {

			String userId = pathSegments[1];

			if ("logs".equals(pathSegments[2])) {

				LogDto userLog = userService.getUserLog(userId);
				ResponseUtils.sendJson(response, userLog);

				return;
			}

		} catch (ArrayIndexOutOfBoundsException ex) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		} catch (UserNotFoundException e) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String[] pathSegments = getPathSegments(request);

		if (pathSegments.length == 0) {
			UserRequestDto userRequestDto = UserMapper.getRequestDto(request);
			UserResponseDto userResponseDto = userService.createUser(userRequestDto);
			ResponseUtils.sendJson(response, userResponseDto);
			return;
		}

		try {

			String userId = pathSegments[1];

			if ("exercises".equals(pathSegments[2])) {

				ExerciseDto exerciseDto = ExerciseMapper.getRequestDto(request);
				userService.addExercise(userId, exerciseDto);

				return;
			}

		} catch (ArrayIndexOutOfBoundsException ex) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		} catch (UserNotFoundException e) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

	}

	private String[] getPathSegments(HttpServletRequest request) {
		String pathInfo = request.getPathInfo();
		if (pathInfo == null) {
			return new String[0];
		}
		return pathInfo.split("/");
	}

}
