package tuki.productos;

/**
 * Clase que extiende Producto para representar bebidas específicamente.
 * Agrega atributos como volumen en litros.
 */
public class Bebida extends Producto {
    private double volumenLitros;
    private boolean esGaseosa;

    public Bebida(String nombre, double precio, int stock, double volumenLitros, boolean esGaseosa) {
        super(nombre, precio, stock);
        this.volumenLitros = volumenLitros;
        this.esGaseosa = esGaseosa;
    }

    public double getVolumenLitros() {
        return volumenLitros;
    }

    public void setVolumenLitros(double volumenLitros) {
        if (volumenLitros > 0) {
            this.volumenLitros = volumenLitros;
        }
    }

    public boolean isEsGaseosa() {
        return esGaseosa;
    }

    public void setEsGaseosa(boolean esGaseosa) {
        this.esGaseosa = esGaseosa;
    }

    @Override
    public String toStringDetallado() {
        return String.format("%s | Volumen: %.2fL | %s",
            super.toString(),
            volumenLitros,
            esGaseosa ? "Gaseosa" : "Sin gas");
    }
}
