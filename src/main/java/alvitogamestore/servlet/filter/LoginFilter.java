package alvitogamestore.servlet.filter;

import alvitogamestore.servlet.util.JsonUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Map;

@WebFilter(urlPatterns = "/*")
public class LoginFilter extends HttpFilter {
    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
        if (request.getRequestURI().equals("/session/login")) {
            chain.doFilter(request, response);
        } else {
            HttpSession session = request.getSession();
            String username = (String) session.getAttribute("username");

            if (username == null) {
                Map<String, String> responseBody = Map.of(
                        "message", "You need to login first"
                );

                String jsonResponse = JsonUtil.getObjectMapper().writeValueAsString(responseBody);

                response.setStatus(401);
                response.setHeader("Content-Type", "application/json");
                response.getWriter().println(jsonResponse);
            } else {
                chain.doFilter(request, response);
            }
        }
    }
}
