package alvitogamestore.servlet.session;

import alvitogamestore.servlet.model.User;
import alvitogamestore.servlet.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Map;

@WebServlet(urlPatterns = "/session/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = JsonUtil.getObjectMapper().readValue(req.getReader(), User.class);

        if (user.getUsername() != null && user.getPassword() != null) {
            HttpSession session = req.getSession(true);
            session.setAttribute("username", user.getUsername());

            Map<String, Object> response = Map.of(
                    "message", "Login success",
                    "data", user.getUsername()
            );

            String jsonResponse = JsonUtil.getObjectMapper().writeValueAsString(response);

            resp.setHeader("Content-Type", "application/json");
            resp.setStatus(200);
            resp.getWriter().println(jsonResponse);
        } else {
            Map<String, Object> response = Map.of(
                    "message", "Username dan password tidak boleh kosong",
                    "data", null
            );

            String jsonResponse = JsonUtil.getObjectMapper().writeValueAsString(response);

            resp.setHeader("Content-Type", "application/json");
            resp.setStatus(400);
            resp.getWriter().println(jsonResponse);
        }
    }
}
