package poly.Servlet;

import java.io.IOException;
import java.util.ResourceBundle;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/test-bundle")
public class BundleTest extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/plain; charset=UTF-8");
        try {
            ResourceBundle rb = ResourceBundle.getBundle("i18n.global");
            String home = rb.getString("menu.home");
            resp.getWriter().println("menu.home = " + home);
        } catch (Exception e) {
            e.printStackTrace(resp.getWriter());
        }
    }
}
