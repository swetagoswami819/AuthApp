package com.demoApp.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.demoApp.config.AppSecrets;
import com.demoApp.database.DatabaseConnection;
import com.demoApp.util.EmailUtil;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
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
		
		String firstName =  request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String mobileNum =  request.getParameter("mobile");
		String email =  request.getParameter("email");
		String password = request.getParameter("password");
		
		boolean saveDataStatus = DatabaseConnection.insertUserData(firstName, lastName, mobileNum, email, password);
		
		if(saveDataStatus) {
			System.out.print(AppSecrets.SUCCESS_LOG("Data saved Successfully"));
			int OTP =  (int)(Math.random() * 900000 ) + 100000;
			boolean OTPSentStatus = EmailUtil.sendRegisterOTP(email, firstName + " " + lastName, OTP);
			if(OTPSentStatus) {
				HttpSession session = request.getSession();
				session.setAttribute("sentOTP", OTP);
				session.setAttribute("userEmail", email);
				response.sendRedirect("VerifyOTPPage.html");
			}
			else {
				System.out.println(AppSecrets.ERROR_LOG("OTP sent failed"));
			}
		}else {
			System.out.println(AppSecrets.ERROR_LOG("Save Data Failed"));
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
