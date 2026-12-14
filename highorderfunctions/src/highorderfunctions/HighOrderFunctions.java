package highorderfunctions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class HighOrderFunctions implements SumarInterfaz {

	public static void main(String[] args) {

		HighOrderFunctions hof = new HighOrderFunctions();
		System.out.println("------------Function------------");
		System.out.println(hof.suma(2, 3));
		
		
		System.out.println();
		System.out.println("------------Interfaz------------");
		System.out.println(hof.apply(2, 4));
		
		
		System.out.println();
		System.out.println("------------High Order Functions------------");
		SumarInterfaz sumarInterfaz = new SumarInterfaz() {
			@Override
			public int apply(int a, int b) {
				return a+b;
			}
		};
		System.out.println(hof.sumarHighOrderFunct(sumarInterfaz, 2, 5));
		
		
		System.out.println();
		System.out.println("------------High Order Functions with Lambda------------");
		SumarInterfaz sumarInterfazL = (a,b)-> a+b;
		System.out.println(hof.sumarHighOrderFunct(sumarInterfazL, 2, 6));
		
		
		System.out.println();
		System.out.println("------------Interfaz Functional Function<T, R>------------");
		/*
		 * T primer parametro de entrada
		 * R resultado
			interface Function<T, R> {
				R apply(T t)
			}
		 */
		Function<String, String> convertToUppercase = s->s.toUpperCase();
		hof.printUppercase(convertToUppercase, "lucas");
		
		
		System.out.println();
		System.out.println("------------Interfaz Functional BiFunction<T, U, R> and Interfaz Functional Predicate<T>------------");
		/* 
		 * T primer parametro de entrada
		 * U segundo parametro de entrada
		 * R resultado
			interface BiFunction<T, U, R> {
				R apply(T t, U u)
			}
		 */
		/* --------------------------------- */
		/* 
		 * T primer parametro de entrada
		 * Retorna un Boolean
			interface Predicate<T> {
				Boolean test(T t)
			}
		 */
		List<Integer> numbers = Arrays.asList(6, 23, -5, 4, 68, -9, -67, 46);
		BiFunction<
			List<Integer>,
			Predicate<Integer>,
			List<Integer>
			> filtrar;
		filtrar = (lista, predicado)-> lista.stream().filter(n->predicado.test(n)).collect(Collectors.toList());
		System.out.println("Numbers > 0: " + filtrar.apply(numbers, n->n>0));
		
		
		System.out.println();
		System.out.println("------------Interfaz Functional Consumer<T>------------");
		/* 
		 * T primer parametro de entrada
			interface Consumer<T> {
				void accept(T t)
			}
		 */
		List<String> names = new ArrayList<>();
		names.add("Lucas");
		names.add("Paz");
		names.add("Lorena");
		names.add("Valentino");
		System.out.println("Los nombres con longitud menor a 6:");
		hof.filterWithConsumer(names, w->System.out.println(w), 6);
		
	}
	
	public void filterWithConsumer(List<String> list, Consumer<String> consumer, int maxCharacters) {
		list.stream().filter(predicateLogic(maxCharacters)).forEach(consumer);
	}
	
	public Predicate<String> predicateLogic(int maxCharacters) {
		return c->c.length() < maxCharacters;
	}
	
	public int suma(int a, int b) {
		return a+b;
	}

	@Override
	public int apply(int a, int b) {
		return a+b;
	}
	
	public int sumarHighOrderFunct(SumarInterfaz sumar, int a, int b) {
		return sumar.apply(a, b);
	}

	public void printUppercase(Function<String, String> function, String name) {
		System.out.println(function.apply(name));
	}
	
}
