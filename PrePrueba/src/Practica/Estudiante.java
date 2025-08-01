package Practica;

public class Estudiante extends Persona{
	
	private String carrera;

	@Override
	public void mostrarInformacion() {
		System.out.println("Persona \nId: " + this.id + "\nNombre: " + this.nombre + "\nEdad: " + this.edad
				+ "Carrera: " + this.carrera);
		
	}
	
	public Estudiante() {
		
	}

	public Estudiante(int id, String nombre, int edad, String carrera) {
		super(id, nombre, edad);
		this.carrera = carrera;
	}
	
	public Estudiante(int id) {
		this.id = id;
	}

	public String getCarrera() {
		return carrera;
	}

	public void setCarrera(String carrera) {
		this.carrera = carrera;
	}

	@Override
	public String toString() {
		return "Estudiante [id=" + id + ", nombre=" + nombre + ", edad=" + edad + ", carrera=" + carrera + "]";
	}
	
	
	
	

}
