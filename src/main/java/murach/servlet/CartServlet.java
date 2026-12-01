package murach.servlet;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import murach.business.*;
import murach.data.ProductIO;

public class CartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/index.jsp";
        String action = request.getParameter("action");
        if (action == null) action = "cart";

        if (action.equals("shop")) {
            url = "/index.jsp";
        } else if (action.equals("cart")) {
            String productCode = request.getParameter("productCode");
            String quantityString = request.getParameter("quantity");

            HttpSession session = request.getSession();
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) cart = new Cart();

            int quantity;
            try {
                quantity = Integer.parseInt(quantityString);
                if (quantity < 0) quantity = 1;
            } catch (NumberFormatException nfe) {
                quantity = 1;
            }

            String path = getServletContext().getRealPath("/WEB-INF/products.txt");
            Product product = ProductIO.getProduct(productCode, path);
            if (product != null) {
                LineItem lineItem = new LineItem();
                lineItem.setProduct(product);
                lineItem.setQuantity(quantity);

                if (quantity > 0) cart.addItem(lineItem);
                else cart.removeItem(lineItem);
            }

            session.setAttribute("cart", cart);
            saveCartToCookie(cart, response);
            url = "/cart.jsp";
        } else if (action.equals("checkout")) {
            String email = request.getParameter("email");
            if (email != null && !email.trim().isEmpty()) {
                Cookie emailCookie = new Cookie("emailCookie", email.trim());
                emailCookie.setMaxAge(60 * 60 * 24 * 365);
                emailCookie.setPath("/");
                response.addCookie(emailCookie);
            }
            url = "/checkout.jsp";
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    private void saveCartToCookie(Cart cart, HttpServletResponse response) {
        StringBuilder sb = new StringBuilder();
        for (LineItem item : cart.getItems()) {
            if (sb.length() > 0) sb.append("|");
            sb.append(item.getProduct().getCode()).append(":").append(item.getQuantity());
        }
        Cookie cartCookie = new Cookie("cartCookie", sb.toString());
        cartCookie.setMaxAge(60 * 60 * 24 * 7);
        cartCookie.setPath("/");
        response.addCookie(cartCookie);
    }
}