package referencia;

import java.util.ArrayList;
import java.util.List;

public class ReferenciaMetodo {
	
	/*
	Tipos de metodos de Referencia: Existen 4 tipos de metodos.
	----------------------------------------------------------------------------------------
	1)
	-Tipo:				Referencia a un método estático
	-Syntax:				Class::staticMethod
	-Method Reference:	Math::abs
	-Lambda Expresion:	n -> Math.abs(n)
	
	2)
	-Tipo:				Referencia a un método de instancia de un objeto particular
	-Syntax:				instancia::metodoInstancia
	-Method Reference:	s:toString
	-Lambda Expresion:	()->"string".toString
	
	3)
	-Tipo:				Referencia a un método de instancia de un objeto arbitrario de un tipo particular
	-Syntax:				Class::metodoInstancia
	-Method Reference:	String::toString
	-Lambda Expresion:	s -> s.toString()
	
	4)
	-Tipo:				Referencia a un constructor
	-Syntax:				Class::new
	-Method Reference:	String::new
	-Lambda Expresion:	()->new String
	
	*/
	public static void main(String[] args) {
		
		/**************************************************
		1)
		-Tipo:				Referencia a un método estático
		-Syntax:				Class::staticMethod
		-Method Reference:	Math::abs
		-Lambda Expresion:	n -> Math.abs(n)
		***************************************************/
		Trabajo trabajo = new Trabajo() {
			@Override
			public void accion() {
				User.referenciaAMetodoEstatico();
			}
		};
				
		// Lambda Expresion
		Trabajo trabajoLambda = ()-> User.referenciaAMetodoEstatico();
		
		// Method Reference
		Trabajo trabajoReferenciaMetodo = User::referenciaAMetodoEstatico;
		trabajoReferenciaMetodo.accion();
		
		
		
		/***************************************************
		2)
		-Tipo:				Referencia a un método de instancia de un objeto particular
		-Syntax:				instancia::metodoInstancia
		-Method Reference:	s:toString
		-Lambda Expresion:	()->"string".toString
		***************************************************/
		User user = new User("Lucas");
		// Lambda Expresion
		Trabajo trabajo2 = ()->user.referenciaAMetodoParticular();
		
		// Method Reference
		Trabajo trabajoReferenciaMetodo2 = user::referenciaAMetodoParticular;
		trabajoReferenciaMetodo2.accion();
		
		
		
		/***************************************************
		3)
		-Tipo:				Referencia a un método de instancia de un objeto arbitrario de un tipo particular
		-Syntax:				Class::metodoInstancia
		-Method Reference:	String::toString
		-Lambda Expresion:	s -> s.toString()
		***************************************************/
		System.out.println("3) Referencia a un método de instancia de un objeto arbitrario de un tipo particular");
		// Lambda Expresion
		TrabajoString trabajoString = (palabra)-> palabra.toUpperCase();
		
		// Method Reference
		TrabajoString trabajoStringReferenciaMetodo = String::toUpperCase;
		System.out.println(trabajoStringReferenciaMetodo.accion("lucas andrada"));
		
		
		List<User> users = new ArrayList<>();
		users.add(new User("Marta"));
		users.add(new User("Estela"));
		users.add(new User("Ismael"));
		users.add(new User("Nicolas"));
		
		// Lambda Expresion
		//users.forEach(nombre->nombre.mostrarNombre());
		
		// Method Reference
		System.out.println("Lista de usuarios:");
		users.forEach(User::mostrarNombre);
		
		
		/***************************************************
		4)
		-Tipo:				Referencia a un constructor
		-Syntax:				Class::new
		-Method Reference:	String::new
		-Lambda Expresion:	()->new String
		***************************************************/
		IUser user1 = new IUser() {
			
			@Override
			public User crear(String nombre) {
				return new User(nombre);
			}
		};
		
		// Lambda Expresion
		IUser user2 = (nombre -> new User(nombre));
		
		// Method Reference
		IUser user3 = User::new;
		
		
	}

}
