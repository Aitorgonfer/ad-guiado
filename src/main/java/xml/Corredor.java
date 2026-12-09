package xml;

public class Corredor {
	private String nombre;
	private String apellidos;
	private int edad;
	private String país;
	private String tiempo;
	
	
	public String getNombre() {
		return nombre;
	}
	
	public Corredor() {
		super();
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getApellidos() {
		return apellidos;
	}
	
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	
	public int getEdad() {
		return edad;
	}
	
	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	public String getPaís() {
		return país;
	}
	
	public void setPaís(String país) {
		this.país = país;
	}
	
	public String getTiempo() {
		return tiempo;
	}
	
	public void setTiempo(String tiempo) {
		this.tiempo = tiempo;
	}
}
