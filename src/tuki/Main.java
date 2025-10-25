package tuki;

import tuki.productos.*;
import tuki.pedidos.Pedido;
import tuki.servicios.ProductoService;
import tuki.servicios.PedidoService;
import tuki.excepciones.*;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal de TUKI - Gestor de Productos y Pedidos
 * Proporciona un menú interactivo para gestionar productos y pedidos.
 */
public class Main {
    private static ProductoService productoService = new ProductoService();
    private static PedidoService pedidoService = new PedidoService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarBienvenida();

        boolean salir = false;

        while (!salir) {
            try {
                mostrarMenu();
                int opcion = leerEntero("Seleccione una opción: ");

                switch (opcion) {
                    case 1:
                        agregarProducto();
                        break;
                    case 2:
                        productoService.listarProductos();
                        break;
                    case 3:
                        buscarActualizarProducto();
                        break;
                    case 4:
                        eliminarProducto();
                        break;
                    case 5:
                        crearPedido();
                        break;
                    case 6:
                        pedidoService.listarPedidos();
                        break;
                    case 7:
                        salir = true;
                        mostrarDespedida();
                        break;
                    default:
                        System.out.println("\nX Opcion invalida. Por favor seleccione una opcion del 1 al 7.");
                }

                if (!salir && opcion >= 1 && opcion <= 6) {
                    esperarEnter();
                }

            } catch (InputMismatchException e) {
                System.out.println("\nX Error: Debe ingresar un numero valido.");
                scanner.nextLine(); // Limpiar buffer
                esperarEnter();
            } catch (Exception e) {
                System.out.println("\nX Error inesperado: " + e.getMessage());
                esperarEnter();
            }
        }

        scanner.close();
    }

    private static void mostrarBienvenida() {
        System.out.println("\n===================================================");
        System.out.println("|                                                 |");
        System.out.println("|            BIENVENIDO A TUKI                    |");
        System.out.println("|       Tu Gestor de Productos y Pedidos          |");
        System.out.println("|                                                 |");
        System.out.println("===================================================\n");
    }

    private static void mostrarMenu() {
        System.out.println("\n=====================================");
        System.out.println("|         MENU PRINCIPAL            |");
        System.out.println("=====================================");
        System.out.println("| 1. Agregar Producto               |");
        System.out.println("| 2. Listar Productos               |");
        System.out.println("| 3. Buscar/Actualizar Producto     |");
        System.out.println("| 4. Eliminar Producto              |");
        System.out.println("| 5. Crear Pedido                   |");
        System.out.println("| 6. Listar Pedidos                 |");
        System.out.println("| 7. Salir                          |");
        System.out.println("=====================================");
    }

    private static void mostrarDespedida() {
        System.out.println("\n===================================================");
        System.out.println("|                                                 |");
        System.out.println("|    Gracias por usar TUKI!                       |");
        System.out.println("|    Hasta pronto                                 |");
        System.out.println("|                                                 |");
        System.out.println("===================================================\n");
    }

    private static void agregarProducto() {
        System.out.println("\n========== AGREGAR PRODUCTO ==========");
        System.out.println("Tipo de producto:");
        System.out.println("1. Producto genérico");
        System.out.println("2. Bebida");
        System.out.println("3. Comida");

        int tipo = leerEntero("Seleccione el tipo: ");

        System.out.print("Nombre del producto: ");
        scanner.nextLine(); // Limpiar buffer
        String nombre = scanner.nextLine();

        double precio = leerDouble("Precio: $");
        int stock = leerEntero("Stock inicial: ");

        try {
            Producto producto = null;

            switch (tipo) {
                case 1:
                    producto = new Producto(nombre, precio, stock);
                    break;
                case 2:
                    double volumen = leerDouble("Volumen en litros: ");
                    System.out.print("Es gaseosa (s/n): ");
                    boolean esGaseosa = scanner.next().toLowerCase().startsWith("s");
                    producto = new Bebida(nombre, precio, stock, volumen, esGaseosa);
                    break;
                case 3:
                    System.out.print("Tipo de comida (ej: Snack, Postre): ");
                    scanner.nextLine(); // Limpiar buffer
                    String tipoComida = scanner.nextLine();
                    System.out.print("Fecha de vencimiento (YYYY-MM-DD): ");
                    String fechaStr = scanner.next();
                    LocalDate fechaVencimiento = LocalDate.parse(fechaStr);
                    producto = new Comida(nombre, precio, stock, fechaVencimiento, tipoComida);
                    break;
                default:
                    System.out.println("\nX Tipo de producto invalido.");
                    return;
            }

            productoService.agregarProducto(producto);

        } catch (Exception e) {
            System.out.println("\nX Error al crear el producto: " + e.getMessage());
        }
    }

    private static void buscarActualizarProducto() {
        System.out.println("\n========== BUSCAR/ACTUALIZAR PRODUCTO ==========");
        System.out.println("Buscar por:");
        System.out.println("1. ID");
        System.out.println("2. Nombre");

        int opcion = leerEntero("Seleccione opcion: ");

        try {
            Producto producto = null;

            if (opcion == 1) {
                int id = leerEntero("Ingrese el ID del producto: ");
                producto = productoService.buscarPorId(id);
            } else if (opcion == 2) {
                System.out.print("Ingrese el nombre (o parte del nombre): ");
                scanner.nextLine(); // Limpiar buffer
                String nombre = scanner.nextLine();
                List<Producto> encontrados = productoService.buscarPorNombre(nombre);

                if (encontrados.isEmpty()) {
                    System.out.println("\nX No se encontraron productos con ese nombre.");
                    return;
                } else if (encontrados.size() == 1) {
                    producto = encontrados.get(0);
                } else {
                    System.out.println("\nSe encontraron multiples productos:");
                    for (Producto p : encontrados) {
                        System.out.println(p.toStringDetallado());
                    }
                    int id = leerEntero("\nIngrese el ID del producto deseado: ");
                    producto = productoService.buscarPorId(id);
                }
            } else {
                System.out.println("\nX Opcion invalida.");
                return;
            }

            // Mostrar informacion del producto
            System.out.println("\n--- Producto Encontrado ---");
            System.out.println(producto.toStringDetallado());

            // Preguntar si desea actualizar
            System.out.println("\nQue desea actualizar?");
            System.out.println("1. Precio");
            System.out.println("2. Stock");
            System.out.println("3. Nada (solo consultar)");

            int accion = leerEntero("Seleccione opcion: ");

            if (accion == 1) {
                double nuevoPrecio = leerDouble("Ingrese el nuevo precio: $");
                productoService.actualizarPrecio(producto.getId(), nuevoPrecio);
            } else if (accion == 2) {
                int nuevoStock = leerEntero("Ingrese el nuevo stock: ");
                productoService.actualizarStock(producto.getId(), nuevoStock);
            }

        } catch (ProductoNoEncontradoException e) {
            System.out.println("\nX " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\nX Error: " + e.getMessage());
        }
    }

    private static void eliminarProducto() {
        System.out.println("\n========== ELIMINAR PRODUCTO ==========");

        if (productoService.getCantidadProductos() == 0) {
            System.out.println("\nX No hay productos registrados.");
            return;
        }

        productoService.listarProductos();
        int id = leerEntero("\nIngrese el ID del producto a eliminar (0 para cancelar): ");

        if (id == 0) {
            System.out.println("\nOperacion cancelada.");
            return;
        }

        try {
            Producto producto = productoService.buscarPorId(id);
            System.out.println("\nProducto a eliminar: " + producto.getNombre());
            System.out.print("Esta seguro (s/n): ");
            scanner.nextLine(); // Limpiar buffer
            String confirmacion = scanner.nextLine();

            if (confirmacion.toLowerCase().startsWith("s")) {
                productoService.eliminarProducto(id);
            } else {
                System.out.println("\nEliminacion cancelada.");
            }

        } catch (ProductoNoEncontradoException e) {
            System.out.println("\nX " + e.getMessage());
        }
    }

    private static void crearPedido() {
        System.out.println("\n========== CREAR NUEVO PEDIDO ==========");

        if (productoService.getCantidadProductos() == 0) {
            System.out.println("\nX No hay productos registrados. Agregue productos primero.");
            return;
        }

        Pedido pedido = pedidoService.crearPedido();
        boolean agregandoProductos = true;

        while (agregandoProductos) {
            productoService.listarProductos();

            System.out.println("\n--- Agregar producto al pedido ---");
            int idProducto = leerEntero("Ingrese el ID del producto (0 para finalizar): ");

            if (idProducto == 0) {
                agregandoProductos = false;
                continue;
            }

            try {
                Producto producto = productoService.buscarPorId(idProducto);
                System.out.println("Producto seleccionado: " + producto.getNombre());
                System.out.println("Stock disponible: " + producto.getStock());

                int cantidad = leerEntero("Cantidad deseada: ");

                pedidoService.agregarLineaAlPedido(pedido, producto, cantidad);

                System.out.print("\nAgregar otro producto (s/n): ");
                scanner.nextLine(); // Limpiar buffer
                String continuar = scanner.nextLine();

                if (!continuar.toLowerCase().startsWith("s")) {
                    agregandoProductos = false;
                }

            } catch (ProductoNoEncontradoException e) {
                System.out.println("\nX " + e.getMessage());
            } catch (StockInsuficienteException e) {
                System.out.println("\nX " + e.getMessage());
                System.out.println("Este producto NO se agregara al pedido.");
            } catch (Exception e) {
                System.out.println("\nX Error: " + e.getMessage());
            }
        }

        // Mostrar resumen del pedido
        if (pedido.getLineas().isEmpty()) {
            System.out.println("\nX No se agregaron productos al pedido.");
            pedidoService.cancelarPedido(pedido);
            return;
        }

        System.out.println(pedido);
        System.out.print("\nConfirmar pedido (s/n): ");
        scanner.nextLine(); // Limpiar buffer si es necesario
        String confirmar = scanner.nextLine();

        if (confirmar.toLowerCase().startsWith("s")) {
            pedidoService.confirmarPedido(pedido);
        } else {
            pedidoService.cancelarPedido(pedido);
        }
    }

    // Metodos auxiliares para entrada de datos con manejo de excepciones

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = scanner.nextInt();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("X Error: Debe ingresar un numero entero valido.");
                scanner.nextLine(); // Limpiar buffer
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = scanner.nextDouble();
                if (valor < 0) {
                    System.out.println("X Error: El valor no puede ser negativo.");
                    continue;
                }
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("X Error: Debe ingresar un numero valido.");
                scanner.nextLine(); // Limpiar buffer
            }
        }
    }

    private static void esperarEnter() {
        System.out.println("\nPresione ENTER para continuar...");
        try {
            scanner.nextLine();
            scanner.nextLine();
        } catch (Exception e) {
            // Ignorar
        }
    }
}
