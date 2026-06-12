package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.PurchaseDAO;
import model.Purchase;

@WebServlet("/purchase")
public class PurchaseServlet extends HttpServlet {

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

			out.println("</table><br><br>");

			out.println("<h2 align='center'>PURCHASE</h2>");

			out.println("<form align='center' method='post' action='purchase'>");

			out.println("<label>Purchase Date</label>");
			out.println("<input type='date' name='purchaseDate'><br><br>");

			out.println("<label>Purchase Platform</label>");
			out.println("<input type='text' name='purchasePlatform'><br><br>");

			out.println("<label>Item Name</label>");
			out.println("<select name='itemName'>");
			out.println("<option value='Petal'>Petal</option>");
			out.println("<option value='Stem'>Stem</option>");
			out.println("</select><br><br>");

			out.println("<label>Item Quantity</label>");
			out.println("<input type='number' name='itemQuantity'><br><br>");

			out.println("<label>Item Price</label>");
			out.println("<input type='number' step='0.01' name='itemPrice'><br><br>");

			out.println("<input type='submit' value='Save'>");

			out.println("</form>");

			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			String purchaseDate = request.getParameter("purchaseDate");

			String purchasePlatform = request.getParameter("purchasePlatform");

			String itemName = request.getParameter("itemName");

			int itemQuantity = Integer.parseInt(request.getParameter("itemQuantity"));

			float itemPrice = Float.parseFloat(request.getParameter("itemPrice"));

			Purchase purchase = new Purchase();

			purchase.setPurchaseDate(purchaseDate);
			purchase.setPurchasePlatform(purchasePlatform);
			purchase.setItemName(itemName);
			purchase.setItemQuantity(itemQuantity);
			purchase.setItemPrice(itemPrice);

			PurchaseDAO dao = new PurchaseDAO();

			boolean status = dao.insertPurchase(purchase);

			out.println("<html><body>");

			if (status) {

				out.println("<h2 align='center'>Purchase Saved Successfully</h2>");

			} else {

				out.println("<h2 align='center'>Purchase Not Saved</h2>");
			}

			out.println("<center>");
			out.println("<a href='purchase'>Go Back</a>");
			out.println("</center>");

			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}