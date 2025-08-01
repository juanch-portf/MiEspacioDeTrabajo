package Practica;

public interface EstudianteService {
	
	public void create(Estudiante estudiante);
	public void update(int indice, Estudiante estudiante);
	public void read();
	public void delete(int indice);
	public Estudiante found(int indice);


}
