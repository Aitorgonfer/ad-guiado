package rodedura_SL;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Ej07 {
    public static void main(String[] args) throws IOException, SQLException {
        Properties cfg = new Properties();
        // Con un Reader en UTF-8, no con un flujo de bytes (capítulo 5)
        try (Reader r = Files.newBufferedReader(Path.of("rodadura.properties"), StandardCharsets.UTF_8)) {
            cfg.load(r);
        }
        
        String url = cfg.getProperty("bd.url");
        String usuario = cfg.getProperty("bd.usuario");
        String clave = cfg.getProperty("bd.clave");

        System.out.println("URL: " + url);
        System.out.println("Usuario: " + usuario);
        // nunca se imprime y tampoco es buena práctica esta, es simplemente por ver si lo lee
        System.out.println("Clave: " + "*".repeat(clave.length()));

        String sql = "SELECT nombre, apellidos, alta FROM cliente";
        
        try (Connection cn = DriverManager.getConnection(url, usuario, clave);
        		Statement ps = cn.createStatement();
        		ResultSet rs = ps.executeQuery(sql);
        		) {
            System.out.println("Conectado");
            
            while(rs.next()) {
            	String nombre = rs.getString("nombre");
            	String apellidos = rs.getString("apellidos");
            	Date alta = rs.getDate("alta");
            	System.out.println("Nombre de cliente: " + nombre +" | " + apellidos + " | " + alta);
            }
        }
    }
}
