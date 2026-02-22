package servlet;

import dao.ProductosDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.Producto;

@WebServlet("/ProductosServlet")
public class ProductosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ProductosDAO dao = new ProductosDAO();
        List<Producto> list = dao.getAllProductos();

        System.out.println("Productos enviados a JSP: " + list.size());

        request.setAttribute("listaProductos", list);
        request.getRequestDispatcher("lista.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("txtName");
        double price = Double.parseDouble(request.getParameter("txtPrice"));
        int stock = Integer.parseInt(request.getParameter("txtStock"));

        Producto p = new Producto();
        p.setName(name);
        p.setPrice(price);
        p.setStock(stock);

        ProductosDAO dao = new ProductosDAO();
        dao.insertProducto(p);

        response.sendRedirect("ProductosServlet");
    }
}