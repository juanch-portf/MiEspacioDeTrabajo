package com.mx.Herencia;

public class Principal {

	public static void main(String[] args) {
		Estudiante est1 = new Estudiante("Pablo", 23, 1.68, 2130193, "Ing. Robotica");
		System.out.println(est1);
		
		est1.setEdad(25);
		est1.setEstatura(1.70);
		System.out.println("Estudiante actualizado: " + est1);
		
		est1.Saludar();
		

	}

}
