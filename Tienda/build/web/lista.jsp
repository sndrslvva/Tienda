<%@page import="java.util.List"%>
<%@page import="model.Producto"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Productos</title>
</head>
<body>

<h2>Productos Registrados</h2>

<table border="1">
    <tr>
        <th>Name</th>
        <th>Price</th>
        <th>Stock</th>
    </tr>

<%
    List<Producto> lista = (List<Producto>) request.getAttribute("listaProductos");

    if (lista != null && !lista.isEmpty()) {
        for (Producto p : lista) {
%>
    <tr>
        <td><%= p.getName() %></td>
        <td><%= p.getPrice() %></td>
        <td><%= p.getStock() %></td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="3">No hay productos registrados</td>
    </tr>
<%
    }
%>

</table>

<br>
<a href="registro.jsp">Nuevo producto</a>

</body>
</html>
