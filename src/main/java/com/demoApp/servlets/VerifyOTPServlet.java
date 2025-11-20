package com.demoApp.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.demoApp.config.AppSecrets;
import com.demoApp.database.DatabaseConnection;

/**
 * Servlet implementation class VerifyOTPServlet
 */
@WebServlet("/VerifyOTPServlet")
public class VerifyOTPServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public VerifyOTPServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		 LocalDateTime now = LocalDateTime.now();
//		 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//		 String formattedDateTime = now.format(formatter);
		
		String enteredOTP =  request.getParameter("enteredOTP");
		HttpSession session = request.getSession(false);
		int sentOTP =  (int)(session.getAttribute("sentOTP"));
		String email = (String)(session.getAttribute("userEmail"));
		if(Integer.parseInt(enteredOTP) == sentOTP) {
			boolean verifiactionStatus = DatabaseConnection.verifyUser(email);
			if(verifiactionStatus) {
				response.sendRedirect("login.html");
			}else {
				System.out.println(AppSecrets.ERROR_LOG("User Verification Failed"));
			}
		}else {
			System.out.println(AppSecrets.ERROR_LOG("Verification Failed"));
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
