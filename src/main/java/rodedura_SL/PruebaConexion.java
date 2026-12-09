package rodedura_SL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PruebaConexion {

	public static void main(String[] args) {

		String url = "jdbc:postgresql://localhost:5432/cine";

		// Es una primera prueba, pero esto NUNCA, NUNCA, NUNCA se hace así
		try (Connection cn = DriverManager.getConnection(url, "app_cine", "root");
			 Statement st = cn.createStatement();
			 ResultSet rs = st.executeQuery("SELECT count(*) FROM pelicula")) {

			rs.next();
			System.out.println("Películas: " + rs.getInt(1));

		} catch (SQLException e) {
			System.err.println("No ha podido consultarse: " + e.getMessage());
		}
	}
}
