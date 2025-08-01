package Practica;

import com.mx.Alumno.Producto;

public class Principal {

	public static void main(String[] args) {
		Estudiante est1 = new Estudiante(1, "Juan", 21, "Ing. en Sistemas");
		Estudiante est2 = new Estudiante(2, "Arturo", 28, "Administracion");
		
		Estudiante est = null;
		
		EstudianteServiceImpl imp = new EstudianteServiceImpl();
		
		imp.create(est1);
		imp.create(est2);
		
		imp.read();
		
		est = new Estudiante(2);
		est = imp.found(est1);
		System.out.println("Encontrado " + pro);

	}

}
