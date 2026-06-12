package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.StockDAO;

@WebServlet("/stockreport")
public class StockReportServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			HttpSession session = request.getSession(false);
			String name = (String) session.getAttribute("user");

			out.println("<html><body>");

			out.println("<h1 align='center'>Jasmine App</h1>");
			out.println("<h2>Welcome " + name + "</h2>");
			out.println("<table align='center' cellpadding='10'>");
			out.println("<tr>");
			out.println("<td><a href='purchase'>Purchase</a></td>");
			out.println("<td><a href='order'>Order</a></td>");


			out.println("<td><a href='purchasereport'>Purchase Report</a></td>");

			out.println("<td><a href='stockreport'>Stock Report</a></td>");

			out.println("<td><a href='orderreport'>Order Report</a></td>");

			out.println("<td><a href='salereport'>Sale Report</a></td>");

			out.println("</tr>");

			out.println("</table>");
			out.println("<h2 align='center'>Stock Report</h2>");

			StockDAO dao = new StockDAO();

			int purchasedPetals = dao.getStockQuantity("Petal");
			int purchasedStems = dao.getStockQuantity("Stem");
			int deliveredKg = dao.getDeliveredQuantity();
			int usedPetals = deliveredKg * 500;
			int usedStems = deliveredKg * 200;
			int balancePetals = purchasedPetals - usedPetals;
			int balanceStems = purchasedStems - usedStems;

			out.println("<table border='1' align='center' cellpadding='10'>");

			out.println("<tr>");
			out.println("<th>Item</th>");
			out.println("<th>Purchased</th>");
			out.println("<th>Used</th>");
			out.println("<th>Balance</th>");
			out.println("</tr>");

			out.println("<tr>");
			out.println("<td>Petal</td>");
			out.println("<td>" + purchasedPetals + "</td>");
			out.println("<td>" + usedPetals + "</td>");
			out.println("<td>" + balancePetals + "</td>");
			out.println("</tr>");

			out.println("<tr>");
			out.println("<td>Stem</td>");
			out.println("<td>" + purchasedStems + "</td>");
			out.println("<td>" + usedStems + "</td>");
			out.println("<td>" + balanceStems + "</td>");
			out.println("</tr>");

			out.println("</table><br><br>");

			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}