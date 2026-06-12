package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.PurchaseDAO;
import model.Purchase;

@WebServlet("/purchasereport")
public class PurchaseReportServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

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

			out.println("<h2 align='center'>Purchase Report</h2>");

			PurchaseDAO dao = new PurchaseDAO();

			List<Purchase> purchaseList = dao.getAllPurchases();

			out.println("<table border='1' align='center' cellpadding='10'>");

			out.println("<tr>");
			out.println("<th>ID</th>");
			out.println("<th>Date</th>");
			out.println("<th>Platform</th>");
			out.println("<th>Item</th>");
			out.println("<th>Quantity</th>");
			out.println("<th>Price</th>");
			out.println("</tr>");

			for (Purchase purchase : purchaseList) {

				out.println("<tr>");

				out.println("<td>" + purchase.getPurchaseId() + "</td>");
				out.println("<td>" + purchase.getPurchaseDate() + "</td>");
				out.println("<td>" + purchase.getPurchasePlatform() + "</td>");
				out.println("<td>" + purchase.getItemName() + "</td>");
				out.println("<td>" + purchase.getItemQuantity() + "</td>");
				out.println("<td>" + purchase.getItemPrice() + "</td>");

				out.println("</tr>");
			}

			out.println("</table>");

			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}