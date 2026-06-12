package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.ProductDAO;
import model.Product;

@WebServlet("/product")
public class ProductServlet extends HttpServlet {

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

			out.println("<h2 align='center'>PRODUCTS</h2>");

			out.println("<form align='center' method='post' action='product'>");

			out.println("<label>Product Date</label>");
			out.println("<input type='text' name='productDate'><br><br>");

			out.println("<label>Product Quantity</label>");
			out.println("<input type='number' name='productQty'><br><br>");

			out.println("<label>Product Sale Price</label>");
			out.println("<input type='number' name='productPrice'><br><br>");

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

			String productDate = request.getParameter("productDate");

			int productQty = Integer.parseInt(
					request.getParameter("productQty"));

			float productPrice = Float.parseFloat(
					request.getParameter("productPrice"));

			Product product = new Product();

			product.setProductDate(productDate);
			product.setProductQuantity(productQty);
			product.setProductSalePrice(productPrice);

			ProductDAO dao = new ProductDAO();

			boolean status = dao.insertProduct(product);

			out.println("<html><body>");

			if (status) {

				out.println("<h2 align='center'>Product Saved Successfully</h2>");

				out.println("<table border='1' align='center' cellpadding='10'>");

				out.println("<tr>");
				out.println("<th>Product Date</th>");
				out.println("<th>Product Quantity</th>");
				out.println("<th>Product Sale Price</th>");
				out.println("</tr>");

				out.println("<tr>");
				out.println("<td>" + productDate + "</td>");
				out.println("<td>" + productQty + "</td>");
				out.println("<td>" + productPrice + "</td>");
				out.println("</tr>");

				out.println("</table><br><br>");

			} else {

				out.println("<h2 align='center'>Product Not Saved</h2>");
			}

			out.println("<center>");
			out.println("<a href='product'>Go Back</a>");
			out.println("</center>");

			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}