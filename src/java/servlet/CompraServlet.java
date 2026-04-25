package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/CompraServlet")
public class CompraServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String libro = request.getParameter("libro");
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String direccion = request.getParameter("direccion");
        String pago = request.getParameter("pago");

        // Enviar datos al JSP
        request.setAttribute("libro", libro);
        request.setAttribute("nombre", nombre);

        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.getWriter().println("GET funcionando correctamente");
    }
}