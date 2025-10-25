package tuki.productos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Clase que extiende Producto para representar comida específicamente.
 * Agrega atributos como fecha de vencimiento y tipo de comida.
 */
public class Comida extends Producto {
    private LocalDate fechaVencimiento;
    private String tipoComida; // Ej: "Snack", "Postre", "Plato Principal"

    public Comida(String nombre, double precio, int stock, LocalDate fechaVencimiento, String tipoComida) {
        super(nombre, precio, stock);
        this.fechaVencimiento = fechaVencimiento;
        this.tipoComida = tipoComida;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getTipoComida() {
        return tipoComida;
    }

    public void setTipoComida(String tipoComida) {
        this.tipoComida = tipoComida;
    }

    /**
     * Verifica si el producto está vencido.
     * @return true si está vencido, false en caso contrario
     */
    public boolean estaVencido() {
        return LocalDate.now().isAfter(fechaVencimiento);
    }

    @Override
    public String toStringDetallado() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String estado = estaVencido() ? "[VENCIDO]" : "";
        return String.format("%s | Tipo: %-15s | Vence: %s %s",
            super.toString(),
            tipoComida,
            fechaVencimiento.format(formatter),
            estado);
    }
}
