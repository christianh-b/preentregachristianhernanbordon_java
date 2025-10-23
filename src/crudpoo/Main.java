package src.crudpoo;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final ArrayList<Producto> PRODUCTOS = new ArrayList<>();
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            try {
                mostrarMenu();
                opcion = SC.nextInt();
                SC.nextLine();

                switch (opcion) {
                    case 1 -> agregarProducto();
                    case 2 -> listarProductos();
                    case 3 -> buscarProducto();
                    case 4 -> actualizarProducto();
                    case 5 -> eliminarProducto();
                    case 6 -> System.out.println(Mensaje.cierreDePrograma());
                    default -> System.out.println(Mensaje.opcionInvalida());
                }

            } catch (InputMismatchException e) {
                System.out.println(Mensaje.opcionInvalida());
                SC.nextLine();
                opcion = 0;
            }

        } while (opcion != 6);

    }

    private static void agregarProducto() {
        String nombre = obtenerNombreDeProducto();
        Producto productoExistente = buscarProducto(nombre);

        if (productoExistente != null) {
            System.out.println(Mensaje.productoExiste());
            return;
        }

        double precio = obtenerPrecioProducto();
        int stock = obtenerStockProducto();
        PRODUCTOS.add(new Producto(nombre, precio, stock));
    }

    private static void listarProductos() {
        if (PRODUCTOS.isEmpty()) {
            System.out.println(Mensaje.noHayProductos() + "\n");
            return;
        }

        for (Producto producto : PRODUCTOS) {
            System.out.println(producto);
        }
    }

    private static void buscarProducto() {
        Producto producto = buscarProducto(obtenerNombreDeProducto());

        if (producto != null) {
            System.out.println(Mensaje.productoEncontrado());
            System.out.println(producto);
            return;
        }

        System.out.println(Mensaje.productoNoExiste());
    }

    private static void actualizarProducto() {
        int opcion;

        for (Producto producto : PRODUCTOS) {
            if (producto.getNombre().equals(obtenerNombreDeProducto())) {
                System.out.println(Mensaje.productoEncontrado());

                do {
                    try {
                        mostrarMenuDeActualizacionProducto();
                        opcion = SC.nextInt();
                        SC.nextLine();

                        switch (opcion) {
                            case 1 -> actualizarNombreDeProducto(producto);
                            case 2 -> actualizarPrecioDeProducto(producto);
                            case 3 -> actualizarStockDeProducto(producto);
                            case 4 -> System.out.println();
                            default -> System.out.println(Mensaje.opcionInvalida() + "\n");
                        }

                    } catch (InputMismatchException e) {
                        System.out.println(Mensaje.opcionInvalida());
                        SC.nextLine();
                        opcion = 0;
                    }

                } while (opcion != 4);

                return;
            }
        }

        System.out.println(Mensaje.productoNoExiste());
    }

    private static void eliminarProducto() {
        Producto producto = buscarProducto(obtenerNombreDeProducto());

        if (producto != null) {
            PRODUCTOS.remove(producto);
            System.out.println(Mensaje.productoEliminado());
            return;
        }

        System.out.println(Mensaje.productoNoExiste());
    }

    private static void actualizarNombreDeProducto(Producto producto) {
        producto.setNombre(obtenerNombreDeProducto());
        System.out.println(Mensaje.nombreActualizado());
    }

    private static void actualizarPrecioDeProducto(Producto producto) {
        producto.setPrecio(obtenerPrecioProducto());
        System.out.println(Mensaje.precioActualizado());
    }

    private static void actualizarStockDeProducto(Producto producto) {
        producto.setStock(obtenerStockProducto());
        System.out.println(Mensaje.stockActualizado());
    }

    private static void mostrarMenu() {
        System.out.print(Mensaje.menu());
    }

    private static void mostrarMenuDeActualizacionProducto() {
        System.out.print(Mensaje.menuDeActualizacionProducto());
    }

    private static Producto buscarProducto(String nombre) {
        for (Producto producto : PRODUCTOS) {
            if (producto.getNombre().equals(nombre)) {
                return producto;
            }
        }
        return null;
    }

    private static String obtenerNombreDeProducto() {
        String nombre;

        do {
            System.out.print(Mensaje.pedirNombreProducto());
            nombre = SC.nextLine().trim().toLowerCase();
        } while (nombre.isEmpty());

        return nombre;
    }

    private static double obtenerPrecioProducto() {
        double precio;

        do {
            try {
                System.out.print(Mensaje.pedirPrecioProducto());
                precio = SC.nextDouble();

                if (precio <= 0) {
                    System.out.println(Mensaje.precioDebeSerMayorACero());
                }

            } catch (InputMismatchException e) {
                System.out.print(Mensaje.errorPrecioInvalido());
                SC.nextLine();
                precio = 0;
            }

        } while (precio <= 0);

        return precio;
    }

    private static int obtenerStockProducto() {
        int stock;

        do {
            try {
                System.out.print(Mensaje.pedirStockProducto());
                stock = SC.nextInt();
                if (stock < 0) {
                    System.out.println(Mensaje.stockDebeSerMayorOIgualACero());
                }
            } catch (InputMismatchException e) {
                System.out.print(Mensaje.errorStockInvalido());
                SC.nextLine();
                stock = -1;
            }
        } while (stock < 0);

        return stock;
    }
}