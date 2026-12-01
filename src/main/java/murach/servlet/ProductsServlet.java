package murach.servlet;

import java.io.IOException;
import java.util.ArrayList;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import murach.business.*;
import murach.data.ProductIO;
import murach.util.CookieUtil;

public class ProductsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String path = getServletContext().getRealPath("/WEB-INF/products.txt");

        ArrayList<Product> products = ProductIO.getProducts(path);
        session.setAttribute("products", products);

        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            String cartData = CookieUtil.getCookieValue(request.getCookies(), "cartCookie");
            if (!cartData.isEmpty()) {
                for (String pair : cartData.split("\\|")) {
                    String[] parts = pair.split(":");
                    if (parts.length == 2) {
                        Product p = ProductIO.getProduct(parts[0], path);
                        int qty = Integer.parseInt(parts[1]);
                        if (p != null && qty > 0) {
                            LineItem item = new LineItem();
                            item.setProduct(p);
                            item.setQuantity(qty);
                            cart.addItem(item);
                        }
                    }
                }
            }
            session.setAttribute("cart", cart);
        }

        getServletContext().getRequestDispatcher("/index.jsp").forward(request, response);
    }
}