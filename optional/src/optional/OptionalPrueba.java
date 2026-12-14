package optional;

import java.util.Optional;

public class OptionalPrueba {

	/**
	 * La principal funcionl de los Optional es que desaparezcan las
	 * NullPointerException...
	 * Un Optional envuelve a los tipos de datos.
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		
//		probarOptional("Lucas");
//		probarOptional(null);

//		orElseOptional("Lucas");
//		orElseOptional(null);

//		orElseThrow("Lucas");
//		orElseThrow(null);
		
		isPresent("Lucas");
		isPresent(null);
	}
	
	
	public static void probarOptional(String nombre) {
		System.out.println(nombre.length());
	}

	public static void crearOptional() {
		Optional<String> optional = Optional.empty();
		optional.get();
	}
	
	public static void orElseOptional(String nombre) {
		Optional<String> optional = Optional.ofNullable(nombre); // Permite null
		String nombreOfNullable = optional.orElse("Vacio");
		System.out.println("orElse - OfNullable: "+nombreOfNullable);
		
		
		Optional<String> optional1 = Optional.of(nombre); // No permite null
		String nombreOf = optional1.orElse("Vacio");
		System.out.println("orElse - Of: "+nombreOf);
	}
	
	public static void orElseThrow(String nombre) {
		Optional<String> optional = Optional.ofNullable(nombre);
		optional.orElseThrow(NullPointerException::new);
		
		String nombre1 = optional.get();
		System.out.println("orElseThrow - "+nombre1);
	}
	
	public static void isPresent(String nombre) {
		Optional<String> optional = Optional.ofNullable(nombre);
		System.out.println("isPresent - "+optional.isPresent());
	}
}
