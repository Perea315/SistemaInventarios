// Clase derivada de Producto
public class Alimento extends Producto {

    private String fechaCaducidad;

    public Alimento(int id, String nombre, double precio, int stock, String fechaCaducidad) {
        super(id, nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== ALIMENTO ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Caducidad: " + fechaCaducidad);
        System.out.println("Valor Inventario: $" + calcularValorInventario());
        System.out.println();
    }
}