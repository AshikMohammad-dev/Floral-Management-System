package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.SaleDAO;

@WebServlet("/salereport")
public class SaleReportServlet extends HttpServlet {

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

			out.println("<h2 align='center'>Sales Report</h2>");

			SaleDAO dao = new SaleDAO();

			float purchaseCost = dao.getTotalPurchaseCost();

			float revenue = dao.getTotalRevenue();

			float profit = revenue - purchaseCost;

			out.println("<table border='1' align='center' cellpadding='10'>");

			out.println("<tr>");
			out.println("<th>Description</th>");
			out.println("<th>Amount</th>");
			out.println("</tr>");

			out.println("<tr>");
			out.println("<td>Total Purchase Cost</td>");
			out.println("<td>" + purchaseCost + "</td>");
			out.println("</tr>");

			out.println("<tr>");
			out.println("<td>Total Revenue</td>");
			out.println("<td>" + revenue + "</td>");
			out.println("</tr>");

			out.println("<tr>");
			out.println("<td>Profit / Loss</td>");
			out.println("<td>" + profit + "</td>");
			out.println("</tr>");

			out.println("</table>");

			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}