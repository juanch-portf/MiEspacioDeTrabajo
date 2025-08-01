package crud;

import Entidades.Producto;

public class ImplementacionProducto extends ImplementacionGenerica {

    @Override
    public void editar(Object key, Object value) {
        for (int i = 0; i < lista.size(); i++) {
            Producto actual = (Producto) lista.get(i);
            if (actual.getId() == (int) key) {
                lista.set(i, value);
                System.out.println("Producto editado correctamente.");
                return;
            }
        }
        System.out.println("Objeto no encontrado para editar.");
    }

    @Override
    public Object buscar(Object key) {
        for (Object obj : lista) {
            Producto actual = (Producto) obj;
            if (actual.getId() == (int) key) {
                return actual;
            }
        }
        System.out.println("Objeto no encontrado.");
        return null;
    }

    @Override
    public void eliminar(Object key) {
        for (int i = 0; i < lista.size(); i++) {
            Producto actual = (Producto) lista.get(i);
            if (actual.getId() == (int) key) {
                lista.remove(i);
                System.out.println("Producto eliminado.");
                return;
            }
        }
        System.out.println("Objeto no encontrado para eliminar.");
    }

    public void contar() {
        super.contar("Productos");
    }
}
