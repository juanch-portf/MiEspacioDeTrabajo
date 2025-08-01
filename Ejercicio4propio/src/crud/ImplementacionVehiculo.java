package crud;

import Entidades.Vehiculo;

public class ImplementacionVehiculo extends ImplementacionGenerica {

    @Override
    public void editar(Object key, Object value) {
        for (int i = 0; i < lista.size(); i++) {
            Vehiculo actual = (Vehiculo) lista.get(i);
            if (actual.getPlaca().equals((String) key)) {
                lista.set(i, value);
                System.out.println("Vehículo editado correctamente.");
                return;
            }
        }
        System.out.println("Objeto no encontrado para editar.");
    }

    @Override
    public Object buscar(Object key) {
        for (Object obj : lista) {
            Vehiculo actual = (Vehiculo) obj;
            if (actual.getPlaca().equals((String) key)) {
                return actual;
            }
        }
        System.out.println("Objeto no encontrado.");
        return null;
    }

    @Override
    public void eliminar(Object key) {
        for (int i = 0; i < lista.size(); i++) {
            Vehiculo actual = (Vehiculo) lista.get(i);
            if (actual.getPlaca().equals((String) key)) {
                lista.remove(i);
                System.out.println("Vehículo eliminado.");
                return;
            }
        }
        System.out.println("Objeto no encontrado para eliminar.");
    }

    public void contar() {
        super.contar("Vehículos");
    }
}
