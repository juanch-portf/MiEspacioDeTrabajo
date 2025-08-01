package com.mx.Abstract;

public class Principal {

	public static void main(String[] args) {
		// Docente Tiempo Completo
		DocenteTC docenteT = new DocenteTC("Juan", "Cardenas", 38, "Historia", 10, "Tiempo completo",
				5600);
		
		docenteT.tipo();
		docenteT.Pago(docenteT.getTipo(), docenteT.getSalario());
		
		//Docente por hora
		DocentePH docenteH = new DocentePH("Julio", "Vega", 31, "Programacion", 5,"Por hora", 4,
				120.50);
		
		docenteH.tipo();
		docenteH.Pago(docenteH.getTipo(), docenteH.getPagoPorHora());

	}

}
