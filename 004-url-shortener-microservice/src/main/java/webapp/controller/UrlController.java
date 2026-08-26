package webapp.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import webapp.util.RequestUtils;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;

@WebServlet("/api/shorturl/*")
public class UrlController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final Map<Integer, String> urlMap = new HashMap<>();

	public UrlController() {
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String pathInfo = request.getPathInfo();

		String originalUrl = null;

		if (pathInfo != null && pathInfo.length() > 1) {

			pathInfo = pathInfo.substring(1);
			try {
				Integer shortUrlIndex = Integer.parseInt(pathInfo);
				originalUrl = urlMap.get(shortUrlIndex);
			} catch (NumberFormatException e) {
			}

		}

		// URL NON TROVATO
		if (originalUrl == null) {
			JSONObject responseBody = new JSONObject();
			responseBody.put("error", "invalid url");
			response.setContentType("application/json");
			response.setStatus(HttpServletResponse.SC_NOT_FOUND);
			response.getWriter().append(responseBody.toString());
			return;
		}

		response.sendRedirect(originalUrl);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			JSONObject payload = RequestUtils.readPayload(request);

			String originalUrl = payload.getString("original_url");
			Integer shortUrl = payload.getInt("short_url");

			urlMap.put(shortUrl, originalUrl);

		} catch (Exception e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
		}
	}

}
