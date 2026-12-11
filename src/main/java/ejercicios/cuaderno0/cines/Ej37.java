package ejercicios.cuaderno0.cines;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Ej37 {
	
	public static void main(String[] args) throws SQLException {
		String sql = "INSERT INTO cliente (dni, nombre, apellidos, correo) "
				+ "VALUES (?, ?, ?, ?)";
		
		try(Connection cn = Bd.conexion();
			PreparedStatement ps = cn.prepareStatement(sql)){
				ps.setString(1, "7777777B");
				ps.setString(2, "Marta"); 
				ps.setString(3, "Ruiz Sanz"); 
				ps.setString(4, "marta.ruiz@correo.es");
				
				int filas = ps.executeUpdate();
				System.out.println("Filas insertadas: " + filas);
		}
	}
}
