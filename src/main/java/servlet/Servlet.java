package servlet;
/* Importa la anotación para mapear un servlet a una URL
 * Es parte de la API de Jakarta Servlet.
 * (Anteriormente javax.servlet.annotation.WebServlet)
 */
import jakarta.servlet.annotation.WebServlet;

/* Importa la clase base para crear un servlet HTTP.
 * Proporciona métodos para manejar las peticiones (GET, POST, etc.).
 * Es parte de la API de Jakarta Servlet.
 * (Anteriormente javax.servlet.http.HttpServlet)
 */
import jakarta.servlet.http.HttpServlet;

// Importa la interfaz que representa la solicitud HTTP hecha por el cliente.
// Permite acceder a parámetros, cabeceras, etc.
// Es parte de la API de Jakarta Servlet.
// (Anteriormente javax.servlet.http.HttpServletRequest)
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

// Importa la interfaz que representa la respuesta HTTP enviada al cliente.
// Permite establecer el tipo de contenido, escribir la respuesta, etc.
// Es parte de la API de Jakarta Servlet.
// (Anteriormente javax.servlet.http.HttpServletResponse)
// import jakarta.servlet.http.HttpServletResponse;

// Anotación para acceder al Servlet, es la key para acceso al servlet
@WebServlet("/holaServlet")
public class Servlet extends HttpServlet {
// Sobreescribimos el métodos que utiliza para hacer la petición
@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    // El servidos me va a responde con información de tipo texto o html
    resp.setContentType("text/html");
    // Proceso de parámetros
    String nombre = req.getParameter("nombre");


    PrintWriter out = resp.getWriter();
    // El servidor responde con el contenido
    out.println("<!DOCTYPE html>");
    out.println("<html>");
    out.println("<head>");
    out.println("<title>Servlet</title>");
    out.println("</head>");
    out.println("<body>");
    out.println("<h1>Hola Saludando desde el Servlet </h1>");
    out.println("<br>");
    out.println("El nombre del estudiante es: " + nombre);
    out.println("</body>");
    out.println("</html>");

}

}
