package ejercicios.cuaderno0.AD;

import java.nio.file.Path;

public class Ejercicio5 {

	public static void main(String[] args) {
		
		Path relativa = Path.of("datos", "alumnos.txt");
		
		System.out.println("Directorio de trabajo: "
				+ System.getProperty("user.dir"));
		System.out.println("Relativa: " + relativa);
		System.out.println("Absoluta: " + relativa.toAbsolutePath());
		System.out.println("¿Es absoluta? " + relativa.isAbsolute());
	}
}
