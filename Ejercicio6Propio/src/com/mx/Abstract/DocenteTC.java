package com.mx.Abstract;

public class DocenteTC extends Docente{
	
	private String tipo;
	private double salario;

	@Override
	public void tipo() {
		System.out.println("soy profesor de tiempo completo");
		
	}

	public DocenteTC(String nombre, String apellido, int edad, String materia, int antiguedad, String tipo,
			double salario) {
		super(nombre, apellido, edad, materia, antiguedad);
		this.tipo = tipo;
		this.salario = salario;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	@Override
	public String toString() {
		return "DocenteTC [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", materia=" + materia
				+ ", antiguedad=" + antiguedad + ", tipo=" + tipo + ", salario=" + salario + "]";
	}
	
	

}
