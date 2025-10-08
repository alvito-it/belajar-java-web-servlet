package alvitogamestore.servlet.session;

import alvitogamestore.servlet.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Map;

@WebServlet(urlPatterns = "/session/get")
public class SessionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        String username = (String) session.getAttribute("username");

        if (username == null) {
            Map<String, Object> response = Map.of(
                    "message", "You are not login"
            );

            String jsonResponse = JsonUtil.getObjectMapper().writeValueAsString(response);

            resp.setHeader("Content-Type", "application/json");
            resp.setStatus(401);
            resp.getWriter().println(jsonResponse);
        } else {
            Map<String, Object> response = Map.of(
                    "message", "Hello " + username
            );

            String jsonResponse = JsonUtil.getObjectMapper().writeValueAsString(response);

            resp.setHeader("Content-Type", "application/json");
            resp.setStatus(200);
            resp.getWriter().println(jsonResponse);
        }
    }
}
