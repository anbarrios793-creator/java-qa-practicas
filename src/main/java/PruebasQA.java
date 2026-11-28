
public class PruebasQA {

    public static void main(String[] args) {

        validarProducto("PC");
        validarProducto("Audifonos");
        validarProducto("Cargador");
    }

    public static void validarProducto(String producto) {

        System.out.println("Producto: " + producto);
    }
}