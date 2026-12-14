package stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.sun.org.apache.xerces.internal.util.SynchronizedSymbolTable;

public class StreamPrueba {

	private static List<User> users;
	
	public static void main(String[] args) {
		setUpUsers();
		
		System.out.println("------------forEach------------");
		// forEach
		users.stream().forEach(u->u.setNombre(u.getNombre() + " Apellido"));
		listPrint();
		
		
		
		System.out.println();
		System.out.println("------------Map and Collectors.toList------------");
		// Map and Collectors.toList
		List<String> list = users.stream().map(u->u.getNombre()).collect(Collectors.toList());
		list.stream().forEach(u->System.out.println(u));
		
		
		
		System.out.println();
		System.out.println("------------Filters------------");
		setUpUsers();
		List<User> usersFilter = users.stream()
				.filter(u->u.getNombre() != "Lucas")
				.filter(u->u.getId() < 3)
				.collect(Collectors.toList());
		usersFilter.stream().forEach(u->System.out.println(u.getId() +" "+ u.getNombre()));
		
		
		
		System.out.println();
		System.out.println("------------Find First------------");
		setUpUsers();
		User user = users.stream()
				.filter(u->u.getNombre().equals("Lucas"))
				.findFirst()
				.orElse(null);
		System.out.println(user.getId() +" "+ user.getNombre());
		
		
		
		System.out.println();
		System.out.println("------------FlatMap------------");
		List<List<String>> nambresVariasListas = new ArrayList<List<String>>(
				Arrays.asList(
						new ArrayList<String>(Arrays.asList("Lucas", "Paz", "Valentino", "Lorena", "Dario")),
						new ArrayList<String>(Arrays.asList("Marta", "Ismael", "Omar"))));
		List<String> nombresUnicaLista = nambresVariasListas.stream()
				.flatMap(l->l.stream())
				.collect(Collectors.toList());
		nombresUnicaLista.stream().forEach(s->System.out.println(s));
		
		
		
		System.out.println();
		System.out.println("------------Peek------------");
		setUpUsers();
		List<User> userList = users.stream()
				.peek(u->u.setNombre(u.getNombre() + " " + " Apellido")).collect(Collectors.toList());
		userList.stream().forEach(u->System.out.println(u.getNombre()));
		
		
		System.out.println();
		System.out.println("------------Count------------");
		setUpUsers();
		long numeroFiltrado = users.stream()
				.filter(u->u.getId() <3)
				.count();
		System.out.println("Count: "+ numeroFiltrado);
		
		
		
		System.out.println();
		System.out.println("------------Skip and Limit------------");
		String[] abc = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j"};
		List<String> abcFilter = Arrays.stream(abc)
				.skip(2)
				.limit(4)
				.collect(Collectors.toList());
		abcFilter.stream().forEach(s->System.out.println(s));
		
		
		
		System.out.println();
		System.out.println("------------Sorted------------");
		setUpUsers();
		users = users.stream().sorted(Comparator.comparing(User::getNombre))
		.collect(Collectors.toList());
		listPrint();
		
		
		
		System.out.println();
		System.out.println("------------Min and Max------------");
		setUpUsers();
		User userMin = users.stream()
				.min(Comparator.comparing(User::getId))
				.orElse(null);
		System.out.println("User Min: "+ userMin.getId());
		
		User userMax = users.stream()
				.max(Comparator.comparing(User::getId))
				.orElse(null);
		System.out.println("User Max: "+ userMax.getId());
		
		
		
		System.out.println();
		System.out.println("------------Distinct------------");
		String[] abcd = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "a", "c"};
		List<String> abcdFilter = Arrays.stream(abcd)
				.distinct().collect(Collectors.toList());
		abcdFilter.stream().forEach(s->System.out.println(s));
		
		
		
		System.out.println();
		System.out.println("------------AllMatch, AnyMatch and NoneMatch------------");
		List<Integer> numberList = Arrays.asList(100, 300, 900, 5000);
		
		boolean allMatch = numberList.stream().allMatch(n->n>301);
		System.out.println("allMatch :" + allMatch);
		
		boolean anyMatch = numberList.stream().anyMatch(n->n>301);
		System.out.println("anyMatch :" + anyMatch);
		
		boolean noneMatch = numberList.stream().noneMatch(n->n>10000);
		System.out.println("noneMatch :" + noneMatch);
		
		
		
		System.out.println();
		System.out.println("------------Average, Sum and Range------------");
		setUpUsers();
		double result = users.stream()
				.mapToInt(User::getId)
				.average()
				.orElse(0);
		System.out.println("Average: " + result);
		
		result = users.stream()
				.mapToInt(User::getId)
				.sum();
		System.out.println("Sum: " + result);
		
		int rangeSum = IntStream.range(0, 100).sum();
		System.out.println("The Sum of Range: " + rangeSum);
		
		
		
		System.out.println();
		System.out.println("------------Reduce------------");
		setUpUsers();
		int num = users.stream()
				.map(User::getId)
				.reduce(0, Integer::sum);
		System.out.println("Reduce: The sum "+ num);
		
		
		
		
		System.out.println();
		System.out.println("------------Joining------------");
		setUpUsers();
		String names = users.stream()
				.map(User::getNombre)
				.collect(Collectors.joining(" - "))
				.toString();
		System.out.println("Joining: "+ names);
		
		
		
		System.out.println();
		System.out.println("------------ToSet------------");
		setUpUsers();
		Set<String> namesSet = users.stream()
				.map(User::getNombre)
				.collect(Collectors.toSet());
		
		namesSet.stream().forEach(s->System.out.println(s));
		
		
		
		// Estadisticas
		System.out.println();
		System.out.println("------------SummarizingDouble------------");
		setUpUsers();
		DoubleSummaryStatistics statistics = users.stream()
				.collect(Collectors.summarizingDouble(User::getId));
		System.out.println("SummarizingDouble - Average: "+ statistics.getAverage());
		System.out.println("SummarizingDouble - Max: "+ statistics.getMax());
		System.out.println("SummarizingDouble - Min: "+ statistics.getMin());
		System.out.println("SummarizingDouble - Count: "+ statistics.getCount());
		System.out.println("SummarizingDouble - Sum: "+ statistics.getSum());
		
		// Otra forma de hacer lo mismo
		System.out.println("-----");
		DoubleSummaryStatistics statistics1 = users.stream()
				.mapToDouble(User::getId)
				.summaryStatistics();
		System.out.println("SummarizingDouble - Average: "+ statistics1.getAverage());
		System.out.println("SummarizingDouble - Max: "+ statistics1.getMax());
		System.out.println("SummarizingDouble - Min: "+ statistics1.getMin());
		System.out.println("SummarizingDouble - Count: "+ statistics1.getCount());
		System.out.println("SummarizingDouble - Sum: "+ statistics1.getSum());
		
		
		
		// Particiona la lista de acuerdo al predicado
		System.out.println();
		System.out.println("------------PartitioningBy------------");
		setUpUsers();
		List<Integer> numbers = Arrays.asList(5,7,34,56,2,3,67,98);
		Map<Boolean, List<Integer>> isMajor = numbers.stream()
				.collect(Collectors.partitioningBy(n->n>10));
		System.out.println("Mayor que 10:");
		isMajor.get(true).stream().forEach(n->System.out.println(n));
		System.out.println("Menor que 10:");
		isMajor.get(false).stream().forEach(n->System.out.println(n));
		
		
		
		System.out.println();
		System.out.println("------------GroupingBy------------");
		setUpUsers();
		Map<Character, List<User>> alphabetGroup = users.stream()
				.collect(Collectors.groupingBy(e->new Character(e.getNombre().charAt(0))));
		System.out.println("GroupingBy - by I:");
		alphabetGroup.get('I').stream().forEach(e->System.out.println(e.getNombre()));
		System.out.println("GroupingBy - by M:");
		alphabetGroup.get('M').stream().forEach(e->System.out.println(e.getNombre()));
		System.out.println("GroupingBy - by P:");
		alphabetGroup.get('P').stream().forEach(e->System.out.println(e.getNombre()));
		System.out.println("GroupingBy - by L:");
		alphabetGroup.get('L').stream().forEach(e->System.out.println(e.getNombre()));
		
		
		
		System.out.println();
		System.out.println("------------Mapping------------");
		setUpUsers();
		List<String> personList = users.stream()
				.collect(Collectors.mapping(User::getNombre, Collectors.toList()));
		personList.stream().forEach(p->System.out.println(p));
		
		
		
		System.out.println();
		System.out.println("------------Stream Paralelo------------");
		setUpUsers();
		long time1 = System.currentTimeMillis();
		list.stream().forEach(e->convertToUppercase(e));
		long time2 = System.currentTimeMillis();
		System.out.println("Normal Stream: "+ (time2-time1));
		
		time1 = System.currentTimeMillis();
		list.parallelStream().forEach(e->convertToUppercase(e));
		time2 = System.currentTimeMillis();
		System.out.println("Parallel Stream : "+ (time2-time1));
  	}
	
	private static String convertToUppercase(String name) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return name.toUpperCase();
	}
	
	private static void setUpUsers() {
		users = new ArrayList<>();
		users.add(new User(1, "Lucas"));
		users.add(new User(2, "Paz"));
		users.add(new User(3, "Marta"));
		users.add(new User(4, "Ismael"));
		users.add(new User(5, "Lorena"));
		users.add(new User(6, "Lucas"));
	}
	
	private static void listPrint() {
		users.stream().forEach(u->System.out.println(u.getId() + " " + u.getNombre()));
	}

}
