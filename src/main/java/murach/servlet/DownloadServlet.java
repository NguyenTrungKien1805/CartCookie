package murach.servlet;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import murach.business.Product;
import murach.business.User;
import murach.data.ProductIO;
import murach.data.UserIO;
import murach.util.CookieUtil;

public class DownloadServlet extends HttpServlet {

    private String getEmailListPath() {
        return System.getProperty("user.home") + File.separator + "EmailList.txt";
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        if (action == null) action = "viewAlbums";

        String url = "/index.jsp";
        if (action.equals("viewAlbums")) {
            url = "/index.jsp";
        } else if (action.equals("checkUser")) {
            url = checkUser(request, response);
        } else if (action.equals("register")) {
            request.getSession().removeAttribute("product");
            url = "/register.jsp";
        } else if (action.equals("viewCookies")) {
            url = "/view_cookies.jsp";
        } else if (action.equals("deleteCookies")) {
            url = deleteCookies(request, response);
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        String url = "/index.jsp";
        if ("registerUser".equals(action)) {
            url = registerUser(request, response);
        }
        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    private String checkUser(HttpServletRequest request, HttpServletResponse response) {
        String productCode = request.getParameter("productCode");
        HttpSession session = request.getSession();

        String productPath = getServletContext().getRealPath("/WEB-INF/products.txt");
        Product product = ProductIO.getProduct(productCode, productPath);
        session.setAttribute("product", product);

        User user = (User) session.getAttribute("user");

        if (user == null) {
            Cookie[] cookies = request.getCookies();
            String emailAddress = CookieUtil.getCookieValue(cookies, "emailCookie");

            if (emailAddress == null || emailAddress.isEmpty()) {
                return "/register.jsp";
            } else {
                user = UserIO.getUser(emailAddress, getEmailListPath());
                if (user == null) {
                    String firstName = CookieUtil.getCookieValue(cookies, "firstNameCookie");
                    String lastName = CookieUtil.getCookieValue(cookies, "lastNameCookie");
                    if (firstName.isEmpty() && lastName.isEmpty()) {
                        firstName = emailAddress;
                    }
                    user = new User(firstName, lastName, emailAddress);
                }
                session.setAttribute("user", user);
            }
        }
        return "/download.jsp";
    }

    private String registerUser(HttpServletRequest request, HttpServletResponse response) {
        String email = request.getParameter("email").trim();
        String firstName = request.getParameter("firstName").trim();
        String lastName = request.getParameter("lastName").trim();

        User user = new User(firstName, lastName, email);
        UserIO.add(user, getEmailListPath());

        HttpSession session = request.getSession();
        session.setAttribute("user", user);
        session.setAttribute("fullName", user.getFullName());
        session.setAttribute("savedEmail", email);

        Cookie emailCookie = new Cookie("emailCookie", URLEncoder.encode(email, StandardCharsets.UTF_8));
        emailCookie.setMaxAge(60 * 60 * 24 * 365 * 3);
        emailCookie.setPath("/");
        response.addCookie(emailCookie);

        Cookie firstNameCookie = new Cookie("firstNameCookie", URLEncoder.encode(firstName, StandardCharsets.UTF_8));
        firstNameCookie.setMaxAge(60 * 60 * 24 * 365 * 3);
        firstNameCookie.setPath("/");
        response.addCookie(firstNameCookie);

        Cookie lastNameCookie = new Cookie("lastNameCookie", URLEncoder.encode(lastName, StandardCharsets.UTF_8));
        lastNameCookie.setMaxAge(60 * 60 * 24 * 365 * 3);
        lastNameCookie.setPath("/");
        response.addCookie(lastNameCookie);

        Product product = (Product) session.getAttribute("product");
        if (product == null) {
            return "/index.jsp";
        }
        return "/download.jsp";
    }

    private String deleteCookies(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (!cookie.getName().equals("JSESSIONID")) {
                    cookie.setMaxAge(0);
                    cookie.setPath("/");
                    response.addCookie(cookie);
                }
            }
        }
        HttpSession session = request.getSession();
        session.removeAttribute("user");
        session.removeAttribute("cart");
        session.removeAttribute("product");
        session.removeAttribute("fullName");
        session.removeAttribute("savedEmail");
        return "/delete_cookies.jsp";
    }
}