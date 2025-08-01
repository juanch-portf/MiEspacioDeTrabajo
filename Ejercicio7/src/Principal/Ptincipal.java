package Principal;

import Polimorfismo.Automovil;
import Polimorfismo.*;

public class Ptincipal {

	public static void main(String[] args) {
		//arreglo de automovil
		Automovil[]ves = new Automovil[4];
		
		ves[0] = new Automovil("Honda", "Civic", "2002");
		ves[1] = new Deportivo("Ford", "GT", "2003", 6);
		ves[2] = new Turismo("Mercedes-Benz", "Sprinter", "2024", 20);
		ves[3] = new Pickup("Toyota", "Tahoma", "2015", 30);
		
		for(Automovil auto : ves) {
			System.out.println(auto.mostrarDatos());
			System.out.println(auto);
		}

	}

}
