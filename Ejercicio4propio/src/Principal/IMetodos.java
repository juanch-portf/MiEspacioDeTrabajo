package Principal;

public interface IMetodos {
	
	public void guardar(Object key, Object value);
	public void editar(Object key, Object value);
	public Object buscar(Object key);
	public void mostrar();
	public void eliminar(Object key);

}
