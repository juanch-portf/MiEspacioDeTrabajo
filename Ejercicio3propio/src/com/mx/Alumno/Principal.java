package com.mx.Alumno;

public class Principal {

	public static void main(String[] args) {
		//Instant
		Producto p1 = new Producto(101, "Sabritas", 20, 5);
		Producto p2 = new Producto(102, "Doritos", 19, 10);
		Producto p3 = new Producto(103, "Coca-Cola", 22, 9);
		
		Producto pro = null;
		
		Implementacion imp = new Implementacion();
		
		imp.guardar(p1);
		imp.guardar(p2);
		imp.guardar(p3);
		
		imp.mostrar();
		
		//search
		pro = new Producto(102);
		pro = imp.buscar(pro);
		System.out.println("Encontrado " + pro);
		
		//edit
		pro = new Producto(102);
		pro = imp.buscar(pro);
		pro.setNombre("Doritos Nacho");
		imp.editar(pro);
		imp.mostrar();
		
		//delete
		pro = new Producto(103);
		pro = imp.buscar(pro);
		imp.eliminar(pro);
		imp.mostrar();
		
		//counter
		imp.contar();

	}

}
