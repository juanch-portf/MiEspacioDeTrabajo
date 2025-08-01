package Polimorfismo;

public class Deportivo extends Automovil {
	
	private int numCilindros;
	
	public String mostrarDatos() {
		return "Vehiculo\n" + "Marca: " + this.marca + "\nSubmarca: " + this.subMarca + "\nModelo: " + this.modelo
				+ "Cilindraje: " + this.numCilindros;
	}
	
	public Deportivo() {
		
	}

	public Deportivo(String marca, String subMarca, String modelo, int numCilindros) {
		super(marca, subMarca, modelo);
		this.numCilindros = numCilindros;
	}

	public int getNumCilindros() {
		return numCilindros;
	}

	public void setNumCilindros(int numCilindros) {
		this.numCilindros = numCilindros;
	}

	@Override
	public String toString() {
		return "Deportivo [marca=" + marca + ", subMarca=" + subMarca + ", modelo=" + modelo + ", numCilindros="
				+ numCilindros + "]";
	}
	
	

}
