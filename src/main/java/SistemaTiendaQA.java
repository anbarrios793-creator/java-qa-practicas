public class SistemaTiendaQA {

    public static void main(String[] args) {

        ProductoTienda producto1 = new ProductoTienda();

        producto1.nombre = "Teclado";
        producto1.precio = 85000;
        producto1.cantidad = 0;

        System.out.println(producto1.nombre);
        System.out.println(producto1.precio);
        System.out.println(producto1.cantidad);

        boolean resultado = validarPrecio(producto1);

        System.out.println("¿El precio es válido? " + resultado);

        boolean cantidadValida = validarCantidad(producto1);

        System.out.println("¿Hay unidades disponibles? " + cantidadValida);

    }

    public static boolean validarPrecio(ProductoTienda producto){

        return producto.precio > 0;
    }

    public static boolean validarCantidad(ProductoTienda producto){

        return producto.cantidad > 0;
    }

    public static boolean productoDisponible(ProductoTienda producto) {

        boolean precio = validarPrecio(producto);
        boolean cantidad = validarCantidad(producto);

        return precio && cantidad;
    }
    
}
