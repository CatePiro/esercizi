package webapp.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.json.JSONObject;

@WebServlet("/api/whoami")
public class WhoAmIController extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	public WhoAmIController() {
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String language = request.getHeader("Accept-Language");
		if (language != null) {
			language = language.split(",")[0];
		}

		String ipAddress = request.getRemoteAddr();

		String software = request.getHeader("User-Agent");

		JSONObject responseBody = new JSONObject();
		responseBody.put("language", language != null ? language : JSONObject.NULL);
		responseBody.put("ipAddress", ipAddress);
		responseBody.put("software", software);

		response.setContentType("application/json");
		response.getWriter().append(responseBody.toString());
	}

}
