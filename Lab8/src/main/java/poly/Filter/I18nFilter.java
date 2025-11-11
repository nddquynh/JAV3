package poly.Filter;

import java.io.IOException;
import java.util.Locale;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*")
public class I18nFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();

        String lang = req.getParameter("lang");
        if (lang != null) {
            if (lang.startsWith("vi")) lang = "vi";
            if (lang.startsWith("en")) lang = "en";
            session.setAttribute("lang", lang);
        }

        // Lấy ngôn ngữ hiện tại
        String currentLang = (String) session.getAttribute("lang");
        if (currentLang == null) currentLang = "en";

        // 👇 Tạo đối tượng Locale thật và gán cho request
        Locale locale = new Locale(currentLang);
        req.setAttribute("jakarta.servlet.jsp.jstl.fmt.locale.request", locale);
        req.setAttribute("jakarta.servlet.jsp.jstl.fmt.fallbackLocale.request", locale);
        Locale.setDefault(locale); // ép JVM dùng locale này cho JSTL

        chain.doFilter(req, resp);
    }
}
