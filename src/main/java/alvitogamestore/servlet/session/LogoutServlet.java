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

@WebServlet(urlPatterns = "/session/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        session.invalidate();

        Map<String, Object> response = Map.of(
                "message", "Logout success"
        );

        String jsonResponse = JsonUtil.getObjectMapper().writeValueAsString(response);

        resp.setHeader("Content-Type", "application/json");
        resp.setStatus(200);
        resp.getWriter().println(jsonResponse);
    }
}
