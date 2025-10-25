package tuki.pedidos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa un pedido completo con múltiples líneas de productos.
 */
public class Pedido {
    private static int contadorId = 1;

    private int id;
    private LocalDateTime fechaHora;
    private List<LineaPedido> lineas;
    private String estado; // "Pendiente", "Confirmado", "Cancelado"

    public Pedido() {
        this.id = contadorId++;
        this.fechaHora = LocalDateTime.now();
        this.lineas = new ArrayList<>();
        this.estado = "Pendiente";
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public List<LineaPedido> getLineas() {
        return lineas;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Agrega una línea al pedido.
     * @param linea línea a agregar
     */
    public void agregarLinea(LineaPedido linea) {
        if (linea != null && linea.getCantidad() > 0) {
            this.lineas.add(linea);
        }
    }

    /**
     * Calcula el total del pedido sumando todos los subtotales.
     * @return total del pedido
     */
    public double calcularTotal() {
        double total = 0.0;
        for (LineaPedido linea : lineas) {
            total += linea.calcularSubtotal();
        }
        return total;
    }

    /**
     * Obtiene la cantidad total de productos en el pedido.
     * @return cantidad total de items
     */
    public int getCantidadTotalProductos() {
        int total = 0;
        for (LineaPedido linea : lineas) {
            total += linea.getCantidad();
        }
        return total;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n========== PEDIDO #%d ==========\n", id));
        sb.append(String.format("Fecha: %s\n", fechaHora.format(formatter)));
        sb.append(String.format("Estado: %s\n", estado));
        sb.append("Productos:\n");

        if (lineas.isEmpty()) {
            sb.append("   (Sin productos)\n");
        } else {
            for (LineaPedido linea : lineas) {
                sb.append(linea.toString()).append("\n");
            }
        }

        sb.append(String.format("\nTotal: $%.2f", calcularTotal()));
        sb.append("\n================================\n");

        return sb.toString();
    }
}
