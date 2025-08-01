package com.mx.Abstract;

public class DocentePH extends Docente{
	
	private String tipo;
	private int hrs;
	private double pagoPorHora;

	@Override
	public void tipo() {
		System.out.println("Soy Profesor que trabaja por hora");
		
	}

	public DocentePH(String nombre, String apellido, int edad, String materia, int antiguedad, String tipo, int hrs,
			double pagoPorHora) {
		super(nombre, apellido, edad, materia, antiguedad);
		this.tipo = tipo;
		this.hrs = hrs;
		this.pagoPorHora = pagoPorHora;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public int getHrs() {
		return hrs;
	}

	public void setHrs(int hrs) {
		this.hrs = hrs;
	}

	public double getPagoPorHora() {
		return pagoPorHora;
	}

	public void setPagoPorHora(double pagoPorHora) {
		this.pagoPorHora = pagoPorHora;
	}

	@Override
	public String toString() {
		return "DocentePH [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", materia=" + materia
				+ ", antiguedad=" + antiguedad + ", tipo=" + tipo + ", hrs=" + hrs + ", pagoPorHora=" + pagoPorHora
				+ "]";
	}
	
	
	

}
