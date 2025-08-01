package crud;

import java.util.ArrayList;
import java.util.List;
import Principal.IMetodos;

public abstract class ImplementacionGenerica implements IMetodos {

    protected List<Object> lista = new ArrayList<>();

    @Override
    public void guardar(Object key, Object value) {
        lista.add(value);
        System.out.println("Objeto guardado: " + value);
    }

    @Override
    public void mostrar() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
        } else {
            System.out.println("Contenido de la lista:");
            for (Object obj : lista) {
                System.out.println(obj);
            }
        }
    }

    // Los métodos que requieren lógica personalizada deben ser implementados en las subclases
    @Override
    public abstract void editar(Object key, Object value);

    @Override
    public abstract Object buscar(Object key);

    @Override
    public abstract void eliminar(Object key);

    // Personalizado
    public void contar(String nombreEntidad) {
        System.out.println("La lista contiene: " + lista.size() + " " + nombreEntidad);
    }
}

