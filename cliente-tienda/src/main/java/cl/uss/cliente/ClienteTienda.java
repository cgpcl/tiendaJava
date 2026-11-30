package cl.uss.cliente;

import cl.uss.cliente.ws.ExcepcionTienda_Exception;
import cl.uss.cliente.ws.Producto;
import cl.uss.cliente.ws.TiendaService;
import cl.uss.cliente.ws.TiendaWS;

/**
 * Cliente de consola del servicio TiendaService (Solemne 3, Parte 2).
 * Las clases de cl.uss.cliente.ws las genera wsimport desde el WSDL.
 */
public class ClienteTienda {

    public static void main(String[] args) {

        TiendaService servicio = new TiendaService();
        TiendaWS tienda = servicio.getTiendaWSPort();

        System.out.println("=== 1. Catalogo ===");
        try {
            for (Producto p : tienda.listarProductos()) {
                System.out.printf("%d. %s - $%d (stock %d)%n",
                        p.getId(), p.getNombre(), p.getPrecio(), p.getStock());
            }
        } catch (ExcepcionTienda_Exception e) {
            System.out.println("Error del servicio: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== 2. Vender 2 unidades del producto 1 ===");
        try {
            int idVenta = tienda.registrarVenta(1, 2);
            System.out.println("Venta registrada con id " + idVenta);
            Producto p = tienda.buscarProducto(1);
            System.out.println("Stock actual de " + p.getNombre() + ": " + p.getStock());
        } catch (ExcepcionTienda_Exception e) {
            System.out.println("Error del servicio: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== 3. Vender 1 unidad del producto 4 (sin stock) ===");
        try {
            int idVenta = tienda.registrarVenta(4, 1);
            System.out.println("Venta registrada con id " + idVenta);
        } catch (ExcepcionTienda_Exception e) {
            System.out.println("El servicio rechazo la venta: " + e.getMessage());
        }
    }
}
