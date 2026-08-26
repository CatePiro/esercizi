package webapp.util;

import java.io.BufferedReader;
import java.io.IOException;

import org.json.JSONObject;

import jakarta.servlet.http.HttpServletRequest;

public class RequestUtils {

	public static JSONObject readPayload(HttpServletRequest request) throws IOException {

		JSONObject payload = null;

		StringBuilder sb = new StringBuilder();

		BufferedReader reader = request.getReader();

		reader.lines().forEach(line -> sb.append(line));

		if (sb.isEmpty()) {
			throw new IllegalArgumentException();
		}

		payload = new JSONObject(sb.toString());

		return payload;
	}

}
