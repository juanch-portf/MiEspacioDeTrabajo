package com.mx.Herencia;

public class Estudiante extends Persona{
	
	private int matricula;
	private String carrera;
	
	public Estudiante() {
		
	}

	public Estudiante(String nombre, int edad, double estatura, int matricula, String carrera) {
		super(nombre, edad, estatura);
		this.matricula = matricula;
		this.carrera = carrera;
	}

	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}

	public String getCarrera() {
		return carrera;
	}

	public void setCarrera(String carrera) {
		this.carrera = carrera;
	}

	@Override
	public String toString() {
		return "Estudiante [nombre=" + nombre + ", edad=" + edad + ", estatura=" + estatura + ", matricula=" + matricula
				+ ", carrera=" + carrera + "]";
	}
	
	
	

}
