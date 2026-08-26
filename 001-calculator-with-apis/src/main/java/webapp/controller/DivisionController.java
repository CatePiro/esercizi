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

@WebServlet("/api/operations/division")
public class DivisionController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private final CalculatorService calculatorService;

	public DivisionController() {
		this.calculatorService = new CalculatorService();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			OperationRequestDto requestDto = OperationRequestMapper.toDto(request);

			OperationResponseDto responseDto = calculatorService.division(requestDto);

			ResponseUtils.sendJson(response, responseDto);

		} catch (IllegalArgumentException e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
		}catch(ArithmeticException e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "The operation is not possible");
		}

	}

}
