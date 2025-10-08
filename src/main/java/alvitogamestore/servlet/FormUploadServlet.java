package alvitogamestore.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@WebServlet(urlPatterns = "/form-upload")
@MultipartConfig
public class FormUploadServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (InputStream inputStream = FormUploadServlet.class.getResourceAsStream("/html/form-upload.html")) {
            StringBuilder builder = new StringBuilder();
            int data;
            while ((data = inputStream.read()) != -1) {
                builder.append((char) data);
            }
            resp.getWriter().println(builder);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        Part profile = req.getPart("profile");

        Path uploadLocation = Path.of("upload/" + UUID.randomUUID() + profile.getSubmittedFileName());
        Files.copy(profile.getInputStream(), uploadLocation);

        String html = """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <title>Form Upload</title>
                </head>
                <body>
                Name: $name <br>
                Profile: <img src="/download?file=$profile" alt="Profile Image" width="400px" height="400px">
                </form>
                </body>
                </html>
                """
                .replace("$name", name).replace("$profile", uploadLocation.getFileName().toString());

        resp.getWriter().println(html);
    }
}
