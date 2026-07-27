public class Main {

    public static void main(String[] args) {

        // Creación de objetos
        Electronico laptop = new Electronico(
                1,
                "Laptop HP",
                15000,
                5,
                24);

        Alimento leche = new Alimento(
                2,
                "Leche",
                30,
                50,
                "15/12/2026");

        Ropa camiseta = new Ropa(
                3,
                "Playera",
                250,
                20,
                "M");

        // Aplicar descuentos
        laptop.aplicarDescuento(10);
        camiseta.aplicarDescuento(15);

        // Polimorfismo
        Producto[] inventario = {
                laptop,
                leche,
                camiseta
        };

        System.out.println("===== SISTEMA DE INVENTARIO =====\n");

        // Cada objeto ejecuta su propia versión del método
        for (Producto producto : inventario) {
            producto.mostrarInformacion();
        }
    }
}
