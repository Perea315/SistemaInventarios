// Clase derivada de Producto
public class Electronico extends Producto implements Descuento {

    private int garantiaMeses;

    public Electronico(int id, String nombre, double precio, int stock, int garantiaMeses) {
        super(id, nombre, precio, stock);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== ELECTRÓNICO ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("Valor Inventario: $" + calcularValorInventario());
        System.out.println();
    }
}