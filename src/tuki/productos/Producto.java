package tuki.productos;

/**
 * Clase base que representa un producto en el sistema TUKI.
 * Contiene información básica como ID, nombre, precio y stock.
 */
public class Producto {
    private static int contadorId = 1;

    private int id;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    /**
     * Reduce el stock del producto en la cantidad especificada.
     * @param cantidad cantidad a reducir
     * @return true si se pudo reducir, false si no hay suficiente stock
     */
    public boolean reducirStock(int cantidad) {
        if (this.stock >= cantidad && cantidad > 0) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    /**
     * Aumenta el stock del producto en la cantidad especificada.
     * @param cantidad cantidad a aumentar
     */
    public void aumentarStock(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
        }
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %-30s | Precio: $%.2f | Stock: %d",
            id, nombre, precio, stock);
    }

    public String toStringDetallado() {
        return toString();
    }
}
