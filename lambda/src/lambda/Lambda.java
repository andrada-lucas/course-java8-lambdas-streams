package lambda;

public class Lambda implements PorDefecto{

	public static void main(String[] args) {
		// System.out.println(System.getProperty("java.runtime.version"));

		// () -> "mi nombre es";
		// (n) -> n * 2;
		// (n) -> n==2;

		MiNombre miNombreAnonima = new MiNombre() {
			@Override
			public String miNombre() {
				return "Lucas - Anonimo";
			}
		};
		System.out.println(miNombreAnonima.miNombre());

		MiNombre miNombreLambda = () -> "Lucas - Lambda";
		System.out.println(miNombreLambda.miNombre());
		System.out.println("-----------------------");

		Sumar suma = new Sumar() {
			@Override
			public int suma(int a, int b) {
				return a + b;
			}
		};
		System.out.println("Suma: " + suma.suma(2, 3));

		Sumar suma1 = (a, b) -> a + b;
		System.out.println("Suma Lambda: " + suma1.suma(2, 3));

		Sumar suma2 = (a, b) -> {
			int sum = a + b;
			System.out.println("Otra forma de hacer Lambda");
			return sum;
		};
		System.out.println(suma2.suma(2, 3));
		

		System.out.println("-----------------------");
		Lambda l = new Lambda();
		System.out.println(l.nombrePorDefecto("Lucas -"));

	}

	@Override
	public void mostrarNombre(String nombre) {
		
	}
}
