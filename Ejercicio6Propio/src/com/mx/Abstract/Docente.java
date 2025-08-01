package com.mx.Abstract;

public abstract class Docente {
	
	protected String nombre;
	protected String apellido;
	protected int edad;
	protected String materia;
	protected int antiguedad;
	
	public Docente() {
		
	}

	public Docente(String nombre, String apellido, int edad, String materia, int antiguedad) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.materia = materia;
		this.antiguedad = antiguedad;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getMateria() {
		return materia;
	}

	public void setMateria(String materia) {
		this.materia = materia;
	}

	public int getAntiguedad() {
		return antiguedad;
	}

	public void setAntiguedad(int antiguedad) {
		this.antiguedad = antiguedad;
	}

	@Override
	public String toString() {
		return "Docente [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", materia=" + materia
				+ ", antiguedad=" + antiguedad + "]";
	}

	public abstract void tipo();
	
	public void Pago(String tipo, double salario) {
		System.out.println("soy profesor" + tipo + " y mi sueldo es de " + salario);
	}

}
