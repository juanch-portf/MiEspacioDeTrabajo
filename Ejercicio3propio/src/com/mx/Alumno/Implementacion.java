package com.mx.Alumno;

import java.util.HashMap;

public class Implementacion implements IMetodos{
	
	HashMap<Integer, Producto> hash = new HashMap<Integer, Producto>();

	@Override
	public void guardar(Producto producto) {
		hash.put(producto.getId(), producto);
	}

	@Override
	public Producto buscar(Producto producto) {
		return hash.get(producto.getId());
	}

	@Override
	public void editar(Producto producto) {
		hash.replace(producto.getId(), producto);
		
	}

	@Override
	public void eliminar(Producto producto) {
		hash.remove(producto.getId());
	}

	@Override
	public void mostrar() {
		System.out.println(hash);
		
	}
	
	//Metodo contar
	public void contar() {
		System.out.println("El HashMap contiene " + hash.size() + "productos");
	}
	

}
