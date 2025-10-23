package src.crudpoo;

public class Mensaje {

    public static String cierreDePrograma() {
        return "¡Hasta pronto!";
    }

    public static String opcionInvalida() {
        return "Opcion invalida!";
    }

    public static String productoEliminado() {
        return "producto eliminado correctamente!";
    }

    public static String productoEncontrado() {
        return "producto encontrado!";
    }

    public static String productoNoExiste() {
        return "El producto no existe!";
    }

    public static String productoExiste() {
        return "El producto ya existe";
    }

    public static String precioDebeSerMayorACero() {
        return "Debe ingresar un precio mayor a 0";
    }

    public static String stockDebeSerMayorOIgualACero() {
        return "Debe ingresar un stock mayor o igual a 0";
    }

    public static String stockActualizado() {
        return "Stock actualizado correctamente!";
    }

    public static String precioActualizado() {
        return "Precio actualizado correctamente!";
    }

    public static String nombreActualizado() {
        return "Nombre actualizado correctamente!";
    }

    public static String errorStockInvalido() {
        return "Error debe ingresar un stock valido";
    }

    public static String errorPrecioInvalido() {
        return "Error debe ingresar un precio valido";
    }

    public static String noHayProductos() {
        return "No hay productos registrados para listar";
    }

    public static String pedirNombreProducto() {
        return "Ingresa el nombre del producto: ";
    }

    public static String pedirPrecioProducto() {
        return "\nIngresa el precio del producto: ";
    }

    public static String pedirStockProducto() {
        return "\nIngresa el stock del producto: ";
    }

    public static String menu() {
        return """
                ===================================
                *  SISTEMA DE GESTIÓN - TECHLAB   *
                ===================================
                *        1) Crear producto        *
                *        2) Listar productos      *
                *        3) Buscar producto       *
                *        4) Actualizar producto   *
                *        5) Eliminar producto     *
                *        6) Salir                 *
                ===================================
                Elija una opción:\s""";
    }

    public static String menuDeActualizacionProducto() {
        return """
                ***************************************
                *   1) Actualizar nombre de producto  *
                *   2) Actualizar precio de producto  *
                *   3) Actualizar stock de producto   *
                *   4) Terminar                       *
                ***************************************
                Elija una opcion:\s""";
    }
}
