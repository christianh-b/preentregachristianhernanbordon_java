package src.crudpoo;

public class Producto {
    private static int CONTADOR = 0;
    private final int id;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.id = ++CONTADOR;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = (precio < 0) ? 0 : precio;
    }

    @Override
    public String toString() {
        return "Producto {" +
                "\n\tid = " + id +
                ",\n\tnombre = " + nombre +
                ",\n\tprecio = $" + precio +
                ",\n\tstock = " + stock +
                "\n}";
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}