package com.mx.AbstractClass;

public class Principal {

	public static void main(String[] args) {
		
		Abogado abogado = new Abogado("Raul", "Zamora", 25, 8745129, "UNAM", 1, "Litigante", "Despacho", 1500 );
		
		abogado.trabajar();
		abogado.cobrar(abogado.getTipo(), abogado.getHorarios());
		
		//Medico
		Medico medico = new Medico("Julio", "Cesar", 32, 82471239, "BUAP", 10, "Medico Familiar", "Hospital Angeles", 1500);
		
		System.out.println(medico);
		medico.trabajar();
		medico.cobrar(medico.getEspecialidad(), medico.getCostoConsulta());

		
	}

}
