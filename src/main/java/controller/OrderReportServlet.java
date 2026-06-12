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

import dao.OrderDAO;
import model.Orders;

@WebServlet("/orderreport")
public class OrderReportServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest request,
			HttpServletResponse response)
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

			out.println("<h2 align='center'>Order Report</h2>");

			OrderDAO dao = new OrderDAO();

			List<Orders> orderList = dao.getAllOrders();

			out.println("<table border='1' align='center' cellpadding='10'>");

			out.println("<tr>");
			out.println("<th>Order ID</th>");
			out.println("<th>Customer</th>");
			out.println("<th>Order Date</th>");
			out.println("<th>Delivery Date</th>");
			out.println("<th>Quantity</th>");
			out.println("<th>Rate/Kg</th>");
			out.println("<th>Total Amount</th>");
			out.println("<th>Status</th>");
			out.println("</tr>");

			for (Orders order : orderList) {

				out.println("<tr>");

				out.println("<td>" + order.getOrderId() + "</td>");
				out.println("<td>" + order.getCustomerName() + "</td>");
				out.println("<td>" + order.getOrderDate() + "</td>");
				out.println("<td>" + order.getDeliveryDate() + "</td>");
				out.println("<td>" + order.getOrderItemQuantity() + "</td>");
				out.println("<td>" + order.getRatePerKg() + "</td>");
				out.println("<td>" + order.getTotalAmount() + "</td>");
				out.println("<td>" + order.getOrderStatus() + "</td>");

				out.println("</tr>");
			}

			out.println("</table>");

			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}