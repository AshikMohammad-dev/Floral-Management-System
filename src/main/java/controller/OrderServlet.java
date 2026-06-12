package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.OrderDAO;
import model.Orders;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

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

			out.println("</table><br><br>");

			out.println("<h2 align='center'>ORDER</h2>");

			out.println("<form align='center' method='post' action='order'>");

			out.println("<label>Customer Name</label>");
			out.println("<input type='text' name='customerName'><br><br>");

			out.println("<label>Order Date</label>");
			out.println("<input type='date' name='orderDate'><br><br>");

			out.println("<label>Delivery Date</label>");
			out.println("<input type='date' name='deliveryDate'><br><br>");

			out.println("<label>Quantity (Kg)</label>");
			out.println("<input type='number' name='quantity'><br><br>");

			out.println("<label>Rate Per Kg</label>");
			out.println("<input type='number' step='0.01' name='ratePerKg'><br><br>");

			out.println("<label>Status</label>");
			out.println("<select name='status'>");
			out.println("<option value='Pending'>Pending</option>");
			out.println("<option value='Delivered'>Delivered</option>");
			out.println("</select><br><br>");

			out.println("<input type='submit' value='Save'>");

			out.println("</form>");

			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			String customerName =
					request.getParameter("customerName");

			String orderDate =
					request.getParameter("orderDate");

			String deliveryDate =
					request.getParameter("deliveryDate");

			int quantity = Integer.parseInt(
					request.getParameter("quantity"));

			float ratePerKg = Float.parseFloat(
					request.getParameter("ratePerKg"));

			String status =
					request.getParameter("status");

			float totalAmount = quantity * ratePerKg;

			Orders order = new Orders();

			order.setCustomerName(customerName);
			order.setOrderDate(orderDate);
			order.setDeliveryDate(deliveryDate);
			order.setOrderItemQuantity(quantity);
			order.setRatePerKg(ratePerKg);
			order.setTotalAmount(totalAmount);
			order.setOrderStatus(status);

			OrderDAO dao = new OrderDAO();

			boolean saveStatus = dao.insertOrder(order);

			out.println("<html><body>");

			if (saveStatus) {

				out.println("<h2 align='center'>Order Saved Successfully</h2>");

			} else {

				out.println("<h2 align='center'>Order Not Saved</h2>");
			}

			out.println("<center>");
			out.println("<a href='order'>Go Back</a>");
			out.println("</center>");

			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}