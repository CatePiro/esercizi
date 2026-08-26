package webapp.service;

import java.util.List;

import webapp.dto.OperationRequestDto;
import webapp.dto.OperationResponseDto;

public class CalculatorService {

	public OperationResponseDto add(OperationRequestDto dto) {

		double sum = dto.numbers().stream().mapToDouble(n -> n.doubleValue()).sum();

		return new OperationResponseDto(sum);
	}

	public OperationResponseDto subtraction(OperationRequestDto dto) {

		List<Double> numbers = dto.numbers();

		double result = numbers.get(0);

		for (int i = 1; i < numbers.size(); i++) {
			result -= numbers.get(i);
		}

		return new OperationResponseDto(result);
	}

	public OperationResponseDto multiply(OperationRequestDto dto) {

		List<Double> numbers = dto.numbers();

		double result = numbers.get(0);

		for (int i = 1; i < numbers.size(); i++) {
			result *= numbers.get(i);
		}

		return new OperationResponseDto(result);
	}

	public OperationResponseDto division(OperationRequestDto dto) {

		List<Double> numbers = dto.numbers();

		double result = numbers.get(0);

		for (int i = 1; i < numbers.size(); i++) {
			Double number = numbers.get(i);
			if(number == 0d) {
				throw new ArithmeticException();
			}
			result /= number;
		}

		return new OperationResponseDto(result);
	}

}
