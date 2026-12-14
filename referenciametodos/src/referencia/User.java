package referencia;

public class User {

	private String nombre;
	
	public User(String nombre) {
		this.nombre = nombre;
	}
	
	public static void referenciaAMetodoEstatico() {
		System.out.println("1) Referencia a Método Estatico");
	}
	
	public void referenciaAMetodoParticular() {
		System.out.println("2) Referencia a Método Particular");
	}
	
	public void mostrarNombre() {
		System.out.println(nombre);
	}
	
}
