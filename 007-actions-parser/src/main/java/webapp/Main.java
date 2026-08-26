package webapp;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

public class Main {

	private static final Map<String, JSONObject> map = new HashMap<String, JSONObject>();

	public static void main(String[] args) throws IOException {

		try {
			String filePath = args[0];

			JSONObject jsonFile = readJsonFile(filePath);

			JSONArray actions = jsonFile.getJSONArray("actions");

			for (int i = 0; i < actions.length(); i++) {
				JSONObject action = actions.getJSONObject(i);

				JSONObject options = action.getJSONObject("options");
				String name = action.getString("name");

				// enum actions
				if ("HTTPRequestAction".equals(action.get("type"))) {
					String url = options.getString("url");
					url = replaceParams(url);
					map.put(name, sendHttpRequest(url));
				} else if ("PrintAction".equals(action.get("type"))) {
					String message = options.getString("message");
					message = replaceParams(message);
					System.out.println(message);
				}

			}

		} catch (Exception e) {
			System.err.println(e.getMessage());
			e.printStackTrace();
		}
	}

	/*
	 * private static void executeAction() {
	 * 
	 * }
	 */

	private static JSONObject readJsonFile(String path) throws IOException {
		StringBuilder result = new StringBuilder();
		BufferedReader bufferedReader = new BufferedReader(new FileReader(path));
		String line = null;
		while ((line = bufferedReader.readLine()) != null) {
			result.append(line);
		}
		bufferedReader.close();
		return new JSONObject(result.toString());
	}

	private static JSONObject sendHttpRequest(String url) throws Exception {

		URI uri = new URI(url);

		HttpRequest httpRequest = HttpRequest.newBuilder(uri).GET().build();

		HttpClient httpClient = HttpClient.newHttpClient();

		HttpResponse<String> response = httpClient.send(httpRequest, BodyHandlers.ofString());

		return new JSONObject(response.body());
	}

	private static String replaceParams(String p) {
		// "url":
		// "https://api.sunrise-sunset.org/json?lat={{location.latitude}}&lng={{location.longitude}}"
		StringBuilder result = new StringBuilder();

		char[] charArray = p.toCharArray();

		int length = p.length();
		for (int i = 0; i < length; i++) {

			char c = charArray[i];

			if (c == '{') {

				int j = i + 2;
				while (charArray[j] != '}') {
					j++;
				}

				String subString = p.substring(i + 2, j);

				String value = getValue(subString);

				result.append(value);
				i = j + 1;

			} else {
				result.append(c);
			}

		}

		return result.toString();

	}

	private static String getValue(String path) {
		// es. sunset.results.sunset
		String[] split = path.split("\\.");

		JSONObject jsonObject = map.get(split[0]);

		Object result = null;
		int length = split.length;
		for (int i = 1; i < split.length; i++) {

			String k = split[i];

			// ultimo
			if (i == length - 1) {
				result = jsonObject.get(k);
			} else {

				jsonObject = jsonObject.getJSONObject(k);
			}

		}

		return result.toString();

	}

}
