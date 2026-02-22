<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro de Productos</title>
</head>
<body>

<h2>Registrar Producto</h2>

<form action="ProductosServlet" method="post">
    Name: <input type="text" name="txtName"><br><br>
    Price: <input type="text" name="txtPrice"><br><br>
    Stock: <input type="text" name="txtStock"><br><br>
    <input type="submit" value="Guardar">
</form>

<br>
<a href="ProductosServlet">Ver productos</a>

</body>
</html>
