package dao;

import database.Database;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Producto;

public class ProductosDAO {

    public List<Producto> getAllProductos() {

        List<Producto> lista = new ArrayList<>();

        try {
            Database db = new Database();
            Connection conn = db.getConnection();
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(
                "SELECT id, name, price, stock FROM productos"
            );

            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
                p.setStock(rs.getInt("stock"));
                lista.add(p);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void insertProducto(Producto p) {
        try {
            Database db = new Database();
            Connection conn = db.getConnection();
            Statement stmt = conn.createStatement();

            String sql = "INSERT INTO productos (name, price, stock) VALUES ('"
                    + p.getName() + "', "
                    + p.getPrice() + ", "
                    + p.getStock() + ")";

            stmt.executeUpdate(sql);

            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
