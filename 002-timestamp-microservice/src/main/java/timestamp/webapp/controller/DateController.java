package timestamp.webapp.controller;

import java.io.IOException;
import java.time.format.DateTimeParseException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import timestamp.webapp.dto.DateResponse;
import timestamp.webapp.dto.ErrorResponse;
import timestamp.webapp.service.DateService;
import timestamp.webapp.util.ResponseUtils;

@WebServlet("/api/date/*")
public class DateController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private final DateService dateService = new DateService();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		try {
			String segment = null;
			String pathInfo = req.getPathInfo();
			if (pathInfo != null) {
				String[] split = pathInfo.split("/");
				if (split.length > 1) {
					segment = split[1];
				}
			}
			DateResponse dto = dateService.getDateInfo(segment);
			ResponseUtils.sendJson(resp, dto);
		} catch (DateTimeParseException e) {
			ErrorResponse errorResponse = new ErrorResponse("Invalid Date");
			ResponseUtils.sendJson(resp, errorResponse);
		}
	}

}
