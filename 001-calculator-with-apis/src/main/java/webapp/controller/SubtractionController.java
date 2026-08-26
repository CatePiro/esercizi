package webapp.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import webapp.dto.OperationRequestDto;
import webapp.dto.OperationResponseDto;
import webapp.mapper.OperationRequestMapper;
import webapp.service.CalculatorService;
import webapp.util.ResponseUtils;

import java.io.IOException;

@WebServlet("/api/operations/subtraction")
public class SubtractionController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private final CalculatorService calculatorService;

	public SubtractionController() {
		this.calculatorService = new CalculatorService();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			OperationRequestDto dto = OperationRequestMapper.toDto(request);

			OperationResponseDto operationResultDto = calculatorService.subtraction(dto);

			ResponseUtils.sendJson(response, operationResultDto);
		} catch (IllegalArgumentException e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
		}
	}

}
