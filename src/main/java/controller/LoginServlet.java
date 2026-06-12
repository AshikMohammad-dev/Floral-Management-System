package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.LoginDAO;
import model.Login;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	boolean flagLogin;

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

			String userName = request.getParameter("userName");
			String passWord = request.getParameter("passWord");

			Login login = new Login();
			login.setUsername(userName);
			login.setPassword(passWord);

			LoginDAO loginDAO = new LoginDAO();
			userName = loginDAO.checkLogin(login);

			if (userName != null) {
				HttpSession session = request.getSession();
				session.setAttribute("user", userName);
				response.sendRedirect("purchase");
			} else {
				response.sendRedirect("index.html");
			}

		} catch (IOException ex) {
			ex.printStackTrace();
		}

	}

}
