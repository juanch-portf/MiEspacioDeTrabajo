package com.mx.Static;

import java.util.math;

public class Principal {
	
	public static String frase1 = "Miembro estatico";
	
	public final String frase2 = "Variable final constante";
	
	public static final String frase3 = "Variable final estatica";

	public static void main(String[] args) {
		
		System.out.println(frase1);
		
		System.out.println(frase3);
		
		float radio = 5;
		double area = calcularAreaCirculo(radio);
		System.out.println("El area del circulo con radio: " + radio + " es : " + area );

	}
	
	
	private static double calcularAreaCirculo(float radio) {
		
		return Math.PI * (radio*radio);
	}

}
