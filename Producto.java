// Clase abstracta que representa cualquier producto del inventario
public abstract class Producto {

    protected int id;
    protected String nombre;
    protected double precio;
    protected int stock;

    // Constructor
    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Método para calcular el valor total del inventario
    public double calcularValorInventario() {
        return precio * stock;
    }

    // Método abstracto que cada subclase deberá implementar
    public abstract void mostrarInformacion();
}