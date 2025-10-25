package tuki.servicios;

import tuki.pedidos.Pedido;
import tuki.pedidos.LineaPedido;
import tuki.productos.Producto;
import tuki.excepciones.StockInsuficienteException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio que encapsula la lógica de negocio relacionada con pedidos.
 * Maneja la creación y gestión de pedidos.
 */
public class PedidoService {
    private List<Pedido> pedidos;

    public PedidoService() {
        this.pedidos = new ArrayList<>();
    }

    /**
     * Crea un nuevo pedido vacío.
     * @return el pedido creado
     */
    public Pedido crearPedido() {
        Pedido pedido = new Pedido();
        return pedido;
    }

    /**
     * Agrega una línea al pedido verificando el stock disponible.
     * @param pedido pedido al que agregar la línea
     * @param producto producto a agregar
     * @param cantidad cantidad solicitada
     * @throws StockInsuficienteException si no hay suficiente stock
     */
    public void agregarLineaAlPedido(Pedido pedido, Producto producto, int cantidad)
            throws StockInsuficienteException {

        // Validaciones
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }

        if (producto.getStock() < cantidad) {
            throw new StockInsuficienteException(
                String.format("Stock insuficiente para '%s'. Disponible: %d, Solicitado: %d",
                    producto.getNombre(), producto.getStock(), cantidad)
            );
        }

        // Si hay suficiente stock, agregar la linea
        LineaPedido linea = new LineaPedido(producto, cantidad);
        pedido.agregarLinea(linea);
        System.out.println("+ Producto agregado al pedido: " + producto.getNombre() + " x" + cantidad);
    }

    /**
     * Confirma el pedido, reduciendo el stock de los productos y agregandolo a la lista.
     * @param pedido pedido a confirmar
     * @return true si se confirmo exitosamente
     */
    public boolean confirmarPedido(Pedido pedido) {
        if (pedido.getLineas().isEmpty()) {
            System.out.println("\nX Error: No se puede confirmar un pedido vacio.");
            return false;
        }

        // Reducir el stock de cada producto
        for (LineaPedido linea : pedido.getLineas()) {
            Producto producto = linea.getProducto();
            int cantidad = linea.getCantidad();

            if (!producto.reducirStock(cantidad)) {
                System.out.println("\nX Error: No se pudo reducir el stock del producto: "
                    + producto.getNombre());
                return false;
            }
        }

        // Cambiar estado y agregar a la lista
        pedido.setEstado("Confirmado");
        pedidos.add(pedido);

        System.out.println("\n+ Pedido #" + pedido.getId() + " confirmado exitosamente!");
        System.out.println("   Total de productos: " + pedido.getCantidadTotalProductos());
        System.out.println("   Total a pagar: $" + String.format("%.2f", pedido.calcularTotal()));

        return true;
    }

    /**
     * Cancela un pedido sin reducir stock.
     * @param pedido pedido a cancelar
     */
    public void cancelarPedido(Pedido pedido) {
        pedido.setEstado("Cancelado");
        System.out.println("\n+ Pedido cancelado.");
    }

    /**
     * Lista todos los pedidos registrados.
     */
    public void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("\nNo hay pedidos registrados en el sistema!");
            return;
        }

        System.out.println("\n========== LISTA DE PEDIDOS ==========");
        for (Pedido pedido : pedidos) {
            System.out.println(pedido);
        }
        System.out.println("Total de pedidos: " + pedidos.size());
    }

    /**
     * Busca un pedido por su ID.
     * @param id ID del pedido
     * @return el pedido encontrado o null si no existe
     */
    public Pedido buscarPedidoPorId(int id) {
        for (Pedido pedido : pedidos) {
            if (pedido.getId() == id) {
                return pedido;
            }
        }
        return null;
    }

    /**
     * Obtiene la lista de todos los pedidos.
     * @return lista de pedidos
     */
    public List<Pedido> obtenerTodosLosPedidos() {
        return new ArrayList<>(pedidos);
    }

    /**
     * Calcula el total de ventas (suma de todos los pedidos confirmados).
     * @return total de ventas
     */
    public double calcularTotalVentas() {
        double total = 0.0;
        for (Pedido pedido : pedidos) {
            if (pedido.getEstado().equals("Confirmado")) {
                total += pedido.calcularTotal();
            }
        }
        return total;
    }
}
