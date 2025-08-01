package lamda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import Entidad.Alumno;

public class Principal {

	public static void main(String[] args) {
		// Instanciar el objeto
		
		Alumno al1 = new Alumno(202578, "Hilario", "Flores", "Rojas", 20, "Ing. Sistemas Computacionales", "Buap");
		Alumno al2 = new Alumno(202576, "Luis", "Osorio", "Jimenez", 23, "Lic. Psicologia", "BUAP");
		Alumno al3 = new Alumno(1001, "Ana", "Pérez", "López", 21, "Ingeniería Civil","buap");
		Alumno al4 = new Alumno(265686, "Ximena", "Huesca", "Alarcon", 21, "Arquitectura", "Anahuac");
		Alumno al5 = new Alumno(297757, "Camila", "Ortiz", "Gomez", 24, "Medicina", "UASLP");
		
		List<Alumno> alumnos = new ArrayList<Alumno>();
		
		alumnos.add(al1);
		alumnos.add(al2);
		alumnos.add(al3);
		alumnos.add(al4);
		alumnos.add(al5);
		
		
		/*
		 * sintaxis lambda
		 * (arg1) -> (cuerpo)
		 * 				(tipo1, tipo2, arg1) -> (cuerpo) 
		 * 
		 * */
		
		alumnos.forEach(
				(alumno) -> System.out.println("Nombre del alumno: " +
			    alumno.getNombre()));
		
		//detalle del alumno
		System.out.println("\n------Detalle del Alumno------");
		//Imprimir con filtros
		
		alumnos.stream().filter(
				arq -> arq.getEscuela().equalsIgnoreCase("buAp")
				).forEach(
						alumno -> System.out.println("Nombre: "	+ alumno.getNombre() 
						+ " " + alumno.getaPaterno() + " estudia: " + alumno.getCarrera() 
						+ " en la universidad " + alumno.getEscuela()));
		
		ISaludo mensaje = (saludo, despedida) -> saludo + " y " + despedida;
		
		System.out.println("Expresiones lambda con 1 parametro" + 
		mensaje.saludar("Hola con expresiones lambda", "Hasta luego\n\n"));
		
		System.out.println("------Mayor de 27------");
		alumnos.stream().filter(
				may -> (may.getEdad()>27)
				).forEach(
						alumno -> System.out.println("Nombre: "	+ alumno.getNombre() 
						+ " " + alumno.getaPaterno() + " estudia: " + alumno.getCarrera() 
						+ " en la universidad " + alumno.getEscuela()));
		
		System.out.println("\n-------Nombre comienza con A-------");
		alumnos.stream().filter(
				com -> com.getNombre().startsWith("A")
				).forEach(
						alumno -> System.out.println("Nombre: "	+ alumno.getNombre() 
						+ " " + alumno.getaPaterno() + " estudia: " + alumno.getCarrera() 
						+ " en la universidad " + alumno.getEscuela()));
		
		System.out.println("\n-------Alumnos Ordenados por Nombre (Stream)--------");

		alumnos.stream()
		    .sorted((a1, a2) -> a1.getNombre().compareToIgnoreCase(a2.getNombre()))
		    .forEach(
		        alumno -> System.out.println("Nombre: " + alumno.getNombre()
		            + " " + alumno.getaPaterno() + " estudia: " + alumno.getCarrera()
		            + " en la universidad " + alumno.getEscuela()));

		System.out.println("\n-------Alumnos Medicina------");
		//crear auxiliar para guardar el conteo
		long contMed = alumnos.stream().filter(
				medi -> medi.getCarrera().equalsIgnoreCase("MediciNa")).count();
		
		System.out.println("Alumnos de Medicina");
		System.out.println("\nCantidad de alumnos que estudian Medicina: " + contMed);
				
		System.out.println("\n--- Nombres de alumnos en MAYÚSCULAS ---\n");

		alumnos.stream()
		    .map(alumno -> alumno.getNombre().toUpperCase())
		    .forEach(nombre -> System.out.println("Nombre: " + nombre));
		
		System.out.println("\n------Promedio de edades-------");
		
		double promedioEdad = alumnos.stream()
			    .mapToInt(alumno -> alumno.getEdad())
			    .average()
			    .orElse(0); // Valor por defecto si la lista está vacía
		//Imprimir el promedio
		System.out.println("\nPromedio de edad: " + promedioEdad);

		System.out.println("\n------Verificar si existe un alumno en arquitectura-------");
		
		boolean existeArquitectura = alumnos.stream()
			    .anyMatch(alumno -> alumno.getCarrera().equalsIgnoreCase("Arquitectura"));

		if(existeArquitectura != true) {
			System.out.println("No hay alumnos en arquitectura");
		}else {
			System.out.println("Si hay alumnos en arquitectura");
		}

		System.out.println("\n-------Filtrar buap y lic. psicologia");
		alumnos.stream().filter(
				ambos -> ambos.getEscuela().equalsIgnoreCase("buap") && ambos.getCarrera().equalsIgnoreCase("lic. psicologia")
				).forEach(
						alumno -> System.out.println("Nombre: "	+ alumno.getNombre() 
						+ " " + alumno.getaPaterno() + " estudia: " + alumno.getCarrera() 
						+ " en la universidad " + alumno.getEscuela()));



	}
	
	/*
	 * Filtrar los alumnos que tengan una edad mayor a 27 anios 
	 * filtrar los alumnos cuyo nombre comienza con la letra "A"
	 * ordenar los alumnos con su nombre 
	 * contar de la carrera de medicina 
	 * mapear los nombres de los alumnos a mayusculas
	 * calcular el promedio de las edades de todos los alumnos
	 * verificar si existe un alumno en la carrera de arquitectura 
	 * filtrar los alumnos por universidad "buap" y la carrera de "lic. psicologia" 
	 * */

}
