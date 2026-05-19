package SistemaInventario1;

// Validar usuario

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login {

    Conexion conexion = new Conexion();

    public boolean autenticar(String usuario, String contraseña) {

        try {
            Connection con = conexion.conectar();

            String sql = "SELECT * FROM usuarios WHERE usuario = ? AND contraseña = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario);
            ps.setString(2, contraseña);

            ResultSet rs = ps.executeQuery();

            boolean existe = rs.next();

            rs.close();
            ps.close();
            con.close();

            return existe;

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
}