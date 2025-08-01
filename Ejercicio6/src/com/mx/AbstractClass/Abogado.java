package com.mx.AbstractClass;

public class Abogado extends Profesionista {
	
	private String tipo;
	private String despacho;
	private int horarios;
	
	@Override
	public void trabajar() {
		System.out.println("Trabajo solo en las mananas");
		
	}
	
	public Abogado() {
		
	}

	public Abogado(String nombre, String apellido, int edad, int cedula, String universidad, int experiencia,
			String tipo, String despacho, int horarios) {
		super(nombre, apellido, edad, cedula, universidad, experiencia);
		this.tipo = tipo;
		this.despacho = despacho;
		this.horarios = horarios;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getDespacho() {
		return despacho;
	}

	public void setDespacho(String despacho) {
		this.despacho = despacho;
	}

	public int getHorarios() {
		return horarios;
	}

	public void setHorarios(int horarios) {
		this.horarios = horarios;
	}

	@Override
	public String toString() {
		return "Abogado [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", cedula=" + cedula
				+ ", universidad=" + universidad + ", experiencia=" + experiencia + ", tipo=" + tipo + ", despacho="
				+ despacho + ", horarios=" + horarios + "]";
	}
	
	
	

}
