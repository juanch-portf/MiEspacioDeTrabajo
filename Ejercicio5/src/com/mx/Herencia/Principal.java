package com.mx.Herencia;

public class Principal {

	public static void main(String[] args) {
		Hijo hijo1 = new Hijo("Daniel", "Mendez", 12, 1.40, "Mexicana", "Negro", "Delgada");
		System.out.println(hijo1);
		
		hijo1.setEdad(21);
		hijo1.setEstatura(1.60);
		System.out.println("Hijo actualizado: \n");
		
		hijo1.trabajar();

	}

}
