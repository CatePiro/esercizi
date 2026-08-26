package webapp.mapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import jakarta.servlet.http.HttpServletRequest;
import webapp.dto.OperationRequestDto;
import webapp.util.RequestUtils;

public class OperationRequestMapper {

	public static OperationRequestDto toDto(HttpServletRequest request) throws IOException {
		
		JSONObject payload = RequestUtils.readPayload(request);
		
		final String KEY_NUMBERS = "numbers";

		if (!payload.has(KEY_NUMBERS) || payload.isNull(KEY_NUMBERS)) {
			throw new IllegalArgumentException();
		}

		JSONArray jsonArray = payload.getJSONArray(KEY_NUMBERS);
		
		if(jsonArray.length() < 2) {
			throw new IllegalArgumentException();
		}

		List<Double> numbers = new ArrayList<>();

		for (int i = 0; i < jsonArray.length(); i++) {
			Double number = jsonArray.optDoubleObject(i);
			if(number.isNaN()) {
				throw new IllegalArgumentException();
			}
			numbers.add(number);
		}

		return new OperationRequestDto(numbers);
	}

}
