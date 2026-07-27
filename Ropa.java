// Clase derivada de Producto
public class Ropa extends Producto implements Descuento {

    private String talla;

    public Ropa(int id, String nombre, double precio, int stock, String talla) {
        super(id, nombre, precio, stock);
        this.talla = talla;
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== ROPA ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Talla: " + talla);
        System.out.println("Valor Inventario: $" + calcularValorInventario());
        System.out.println();
    }
}