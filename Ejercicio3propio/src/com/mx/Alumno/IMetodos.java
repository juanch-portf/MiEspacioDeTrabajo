package com.mx.Alumno;

public interface IMetodos {
	public void guardar(Producto producto);
    public Producto buscar(Producto producto);
    public void editar(Producto producto);
    public void eliminar(Producto producto);
    public void mostrar();

}
