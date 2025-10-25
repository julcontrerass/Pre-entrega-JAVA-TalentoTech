package tuki.pedidos;

import tuki.productos.Producto;

/**
 * Representa una línea individual de un pedido.
 * Contiene el producto y la cantidad solicitada.
 */
public class LineaPedido {
    private Producto producto;
    private int cantidad;

    public LineaPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Calcula el subtotal de esta línea (precio * cantidad).
     * @return subtotal
     */
    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return String.format("   - %s | Cantidad: %d | Subtotal: $%.2f",
            producto.getNombre(),
            cantidad,
            calcularSubtotal());
    }
}
