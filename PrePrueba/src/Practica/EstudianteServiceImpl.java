package Practica;

import java.util.ArrayList;
import java.util.List;

public class EstudianteServiceImpl implements EstudianteService{
	List<Estudiante> lista = new ArrayList<Estudiante>();

	@Override
	public void create(Estudiante estudiante) {
		lista.add(estudiante);
		
	}

	@Override
	public void update(int indice, Estudiante estudiante) {
		lista.set(indice, estudiante);
		
	}

	@Override
	public void read() {
		System.out.println(lista);
		
	}

	@Override
	public void delete(int indice) {
		lista.remove(indice);
		
	}

	@Override
	public Estudiante found(int indice) {
		
		return lista.get(indice);
	}

}
