package Principal;

import Entidades.*;
import crud.*;

public class Principal {

    public static void main(String[] args) {
        // Instancias de clientes
        Cliente c1 = new Cliente(20251, "Jose Pablo", "20251@prueba.com", "7751234567");
        Cliente c2 = new Cliente(20252, "Eduardo del Rio", "20252@prueba.com", "7757654321");
        Cliente c3 = new Cliente(20253, "Eva Morales", "20253@prueba.com", "7750987654");

        // Instancias de productos
        Producto p1 = new Producto(1, "Fanta de Naranja", 22, 10);
        Producto p2 = new Producto(2, "Cheetos Bolita", 16, 15);
        Producto p3 = new Producto(3, "Takis Fuego", 18, 13);

        // Instancias de vehículos
        Vehiculo v1 = new Vehiculo("H3F4G5", "VolksWagen", "Jetta GLI" , 2024);
        Vehiculo v2 = new Vehiculo("KJH763", "CHEVROLET", "CRUZE" , 2013);
        Vehiculo v3 = new Vehiculo("35JHG3", "CHEVROLET", "CAMARO" , 2020);

        // Instanciar implementación de cada entidad
        ImplementacionCliente impCli = new ImplementacionCliente();
        ImplementacionProducto impPro = new ImplementacionProducto();
        ImplementacionVehiculo impVehi = new ImplementacionVehiculo();

        // VARIABLES AUXILIARES
        Cliente cli = null;
        Producto pro = null;
        Vehiculo vehi = null;

        // ===================== CLIENTE =====================
        System.out.println("\n---- CLIENTES ----");
        impCli.guardar(c1.getId(), c1);
        impCli.guardar(c2.getId(), c2);
        impCli.guardar(c3.getId(), c3);
        impCli.mostrar();

        cli = (Cliente) impCli.buscar(c2.getId());
        System.out.println("Cliente encontrado: " + cli);

        impCli.editar(c1.getId(), new Cliente(20251, "Jose Modificado", "nuevo@correo.com", "7712345678"));
        impCli.mostrar();

        impCli.eliminar(c3.getId());
        impCli.mostrar();

        impCli.contar();

        // ===================== PRODUCTO =====================
        System.out.println("\n---- PRODUCTOS ----");
        impPro.guardar(p1.getId(), p1);
        impPro.guardar(p2.getId(), p2);
        impPro.guardar(p3.getId(), p3);
        impPro.mostrar();

        pro = (Producto) impPro.buscar(p3.getId());
        System.out.println("Producto encontrado: " + pro);

        impPro.editar(p1.getId(), new Producto(1, "Fanta Limón", 20, 12));
        impPro.mostrar();

        impPro.eliminar(p2.getId());
        impPro.mostrar();

        impPro.contar();

        // ===================== VEHICULO =====================
        System.out.println("\n---- VEHICULOS ----");
        impVehi.guardar(v1.getPlaca(), v1);
        impVehi.guardar(v2.getPlaca(), v2);
        impVehi.guardar(v3.getPlaca(), v3);
        impVehi.mostrar();

        vehi = (Vehiculo) impVehi.buscar(v1.getPlaca());
        System.out.println("Vehiculo encontrado: " + vehi);

        impVehi.editar(v1.getPlaca(), new Vehiculo("H3F4G5", "VW", "Jetta Modificado", 2025));
        impVehi.mostrar();

        impVehi.eliminar(v3.getPlaca());
        impVehi.mostrar();

        impVehi.contar();
    }
}

