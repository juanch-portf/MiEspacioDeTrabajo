package Polimorfismo;

public class Pickup extends Automovil{
	
	private int capacidadCarga;
	
	public String mostrarDatos() {
		return "Vehiculo\n" + "Marca: " + this.marca + "\nSubmarca: " + this.subMarca + "\nModelo: " + this.modelo
				+ "\nCapacidad de Carga: " + this.capacidadCarga;
	}
	
	public Pickup() {
		
	}

	public Pickup(String marca, String subMarca, String modelo, int capacidadCarga) {
		super(marca, subMarca, modelo);
		this.capacidadCarga = capacidadCarga;
	}

	public int getCapacidadCarga() {
		return capacidadCarga;
	}

	public void setCapacidadCarga(int capacidadCarga) {
		this.capacidadCarga = capacidadCarga;
	}

	@Override
	public String toString() {
		return "Pickup [marca=" + marca + ", subMarca=" + subMarca + ", modelo=" + modelo + ", capacidadCarga="
				+ capacidadCarga + "]";
	}
	
	

}
