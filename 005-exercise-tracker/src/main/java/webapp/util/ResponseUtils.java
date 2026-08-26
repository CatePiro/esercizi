package webapp.util;

import java.io.IOException;
import java.util.Collection;

import org.json.JSONArray;
import org.json.JSONObject;

import jakarta.servlet.http.HttpServletResponse;

public class ResponseUtils {

	public static void sendJson(HttpServletResponse response, Object body) throws IOException {

		response.setContentType("application/json");
		JSONObject json = new JSONObject(body);
		response.getWriter().append(json.toString());
	}

	public static void sendJsonArray(HttpServletResponse response, Collection<?> collection) throws IOException {
		response.setContentType("application/json");
		JSONArray json = new JSONArray(collection);
		response.getWriter().append(json.toString());
	}
}
