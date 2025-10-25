package tuki.servicios;

import tuki.productos.Producto;
import tuki.excepciones.ProductoNoEncontradoException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio que encapsula la lógica de negocio relacionada con productos.
 * Maneja operaciones CRUD sobre productos.
 */
public class ProductoService {
    private List<Producto> productos;

    public ProductoService() {
        this.productos = new ArrayList<>();
    }

    /**
     * Agrega un producto a la lista.
     * @param producto producto a agregar
     */
    public void agregarProducto(Producto producto) {
        if (producto != null) {
            productos.add(producto);
            System.out.println("\n+ Producto agregado exitosamente con ID: " + producto.getId());
        }
    }

    /**
     * Lista todos los productos disponibles.
     */
    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("\nNo hay productos registrados en el sistema!");
            return;
        }

        System.out.println("\n========== LISTA DE PRODUCTOS ==========");
        for (Producto producto : productos) {
            // Usar polimorfismo: toStringDetallado funciona para todos los tipos
            System.out.println(producto.toStringDetallado());
        }
        System.out.println("========================================");
        System.out.println("Total de productos: " + productos.size());
    }

    /**
     * Busca un producto por su ID.
     * @param id ID del producto
     * @return el producto encontrado
     * @throws ProductoNoEncontradoException si no se encuentra el producto
     */
    public Producto buscarPorId(int id) throws ProductoNoEncontradoException {
        for (Producto producto : productos) {
            if (producto.getId() == id) {
                return producto;
            }
        }
        throw new ProductoNoEncontradoException("No se encontro el producto con ID: " + id);
    }

    /**
     * Busca productos por nombre (búsqueda parcial, no case sensitive).
     * @param nombre nombre o parte del nombre a buscar
     * @return lista de productos que coinciden con el nombre
     */
    public List<Producto> buscarPorNombre(String nombre) {
        List<Producto> encontrados = new ArrayList<>();
        String nombreLower = nombre.toLowerCase();

        for (Producto producto : productos) {
            if (producto.getNombre().toLowerCase().contains(nombreLower)) {
                encontrados.add(producto);
            }
        }

        return encontrados;
    }

    /**
     * Actualiza el precio de un producto.
     * @param id ID del producto
     * @param nuevoPrecio nuevo precio
     * @throws ProductoNoEncontradoException si no se encuentra el producto
     */
    public void actualizarPrecio(int id, double nuevoPrecio) throws ProductoNoEncontradoException {
        if (nuevoPrecio < 0) {
            System.out.println("\nX Error: El precio no puede ser negativo.");
            return;
        }

        Producto producto = buscarPorId(id);
        double precioAnterior = producto.getPrecio();
        producto.setPrecio(nuevoPrecio);
        System.out.println("\n+ Precio actualizado de $" + precioAnterior + " a $" + nuevoPrecio);
    }

    /**
     * Actualiza el stock de un producto.
     * @param id ID del producto
     * @param nuevoStock nuevo stock
     * @throws ProductoNoEncontradoException si no se encuentra el producto
     */
    public void actualizarStock(int id, int nuevoStock) throws ProductoNoEncontradoException {
        if (nuevoStock < 0) {
            System.out.println("\nX Error: El stock no puede ser negativo.");
            return;
        }

        Producto producto = buscarPorId(id);
        int stockAnterior = producto.getStock();
        producto.setStock(nuevoStock);
        System.out.println("\n+ Stock actualizado de " + stockAnterior + " a " + nuevoStock);
    }

    /**
     * Elimina un producto de la lista.
     * @param id ID del producto a eliminar
     * @throws ProductoNoEncontradoException si no se encuentra el producto
     */
    public void eliminarProducto(int id) throws ProductoNoEncontradoException {
        Producto producto = buscarPorId(id);
        productos.remove(producto);
        System.out.println("\n+ Producto '" + producto.getNombre() + "' eliminado exitosamente.");
    }

    /**
     * Obtiene la lista de todos los productos.
     * @return lista de productos
     */
    public List<Producto> obtenerTodosLosProductos() {
        return new ArrayList<>(productos);
    }

    /**
     * Obtiene la cantidad total de productos registrados.
     * @return cantidad de productos
     */
    public int getCantidadProductos() {
        return productos.size();
    }
}
