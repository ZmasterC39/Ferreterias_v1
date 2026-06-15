package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/ferreteria?useSSL=false&serverTimezone=America/Lima";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static Connection conectar() {
        try {
            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexion exitosa a MySQL");
            return conexion;
        } catch (SQLException e) {
            System.out.println("Error al conectar con MySQL");
            System.out.println("Mensaje: " + e.getMessage());
            return null;
        }
    }

    public static void consultarProductos() {
        try {
            Connection conexion = conectar();
            if (conexion == null) {
                System.out.println("No se pudo realizar la consulta porque no hay conexion.");
                return;
            }

            Statement sentencia = conexion.createStatement();
            ResultSet resultado = sentencia.executeQuery("SELECT * FROM productos");

            System.out.println("LISTA DE PRODUCTOS");
            while (resultado.next()) {
                System.out.println(
                    "ID: " + resultado.getInt("id_producto")
                    + " | Descripcion: " + resultado.getString("descripcion")
                    + " | Marca: " + resultado.getString("marca")
                    + " | Stock: " + resultado.getInt("stock")
                    + " | Precio venta: " + resultado.getDouble("precio_venta")
                );
            }

            resultado.close();
            sentencia.close();
            conexion.close();
        } catch (SQLException e) {
            System.out.println("Error al consultar productos");
            System.out.println("Mensaje: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Nuevo: consulta simple de ejemplo para probar que la base responde.
        consultarProductos();
    }
}
