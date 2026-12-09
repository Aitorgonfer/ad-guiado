package rodedura_SL;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import cines.Configuracion;
import cines.Configuracion.ConfiguracionInvalidaException;

public class RestaurarBd {

    // Fichero específico para restaurar rodadura (no subir a Git)
    private static final String FICHERO_CONFIG = "rodadura.restaurar";
    private static final String SCRIPT_POR_DEFECTO = Path.of("recursos", "rodadura.sql").toString();
    private static final String PERMISOS_POR_DEFECTO = Path.of("recursos", "permisosRodadura.sql").toString();

    public static void main(String[] args) {
        try {
            Configuracion cfg = new Configuracion(FICHERO_CONFIG);

            String url = cfg.obligatorio("bd.url");
            String usuario = cfg.obligatorio("bd.usuario");
            String clave = cfg.obligatorio("bd.clave");
            String rutaScript = (args.length > 0) ? args[0] : cfg.opcional("bd.script", SCRIPT_POR_DEFECTO);
            String rutaPermisos = cfg.opcional("bd.permisos", PERMISOS_POR_DEFECTO);

            Path ficheroScript = Path.of(rutaScript);
            if (!Files.exists(ficheroScript)) {
                System.err.println("No se encuentra el script en: " + ficheroScript.toAbsolutePath());
                return;
            }

            Path ficheroPermisos = Path.of(rutaPermisos);
            if (!Files.exists(ficheroPermisos)) {
                System.err.println("No se encuentra el script de permisos en: " + ficheroPermisos.toAbsolutePath());
                return;
            }

            // Leemos explícitamente en UTF-8 para evitar problemas con tildes y eñes
            String sqlDatos = Files.readString(ficheroScript, StandardCharsets.UTF_8);
            String sqlPermisos = Files.readString(ficheroPermisos, StandardCharsets.UTF_8);

            System.out.println("Restaurando '" + ficheroScript + "' y aplicando '" + ficheroPermisos + 
            		"' como '" + usuario + "'...");

            try (Connection cn = DriverManager.getConnection(url, usuario, clave)) {
                cn.setAutoCommit(false);

                try (Statement st = cn.createStatement()) {
                    st.execute(sqlDatos);
                    st.execute(sqlPermisos);
                    cn.commit();
                    System.out.println("¡Base de datos rodadura restaurada y permisos aplicados correctamente!");

                } catch (SQLException e) {
                    cn.rollback();
                    System.err.println("El script falló [" + e.getSQLState() + "]: " + e.getMessage());
                    System.err.println("Se ha hecho rollback: no se han quedado cambios a medias.");
                }
            }

        } catch (ConfiguracionInvalidaException e) {
            System.err.println("Error de configuración: " + e.getMessage());
            System.err.println("Crea el fichero '" + FICHERO_CONFIG + "' en la raíz del proyecto con los datos del administrador.");
        } catch (IOException e) {
            System.err.println("No se pudo leer alguno de los ficheros SQL: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error conectando con PostgreSQL: " + e.getMessage());
        }
    }
}
