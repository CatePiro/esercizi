package webapp.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;

import org.json.JSONObject;

@WebServlet("/api/files")
@MultipartConfig
public class FileController extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	public FileController() {
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		request.getRequestDispatcher("/file.jsp").forward(request, response);
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			Part part = request.getPart("file");

			String name = part.getSubmittedFileName();

			long size = part.getSize();
			String type = part.getContentType();

			JSONObject json = new JSONObject();

			json.put("name", name);
			json.put("size", size);
			json.put("type", type);

			response.setContentType("application/json");

			response.getWriter().write(json.toString());

		} catch (Exception e) {
			System.err.println(e.getMessage());
			e.printStackTrace();
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);

		}

	}

}
