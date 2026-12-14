package lambda;


/**
 * Interface functional
 * Una interface funcional implementa un unico metodo abstracto.
 * Es recomendable utilizar @FunctionalInterface
 * @author landrada
 *
 */

@FunctionalInterface
public interface Sumar {
	int suma (int a, int b);
}
