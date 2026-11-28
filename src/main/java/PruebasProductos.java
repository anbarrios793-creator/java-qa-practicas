

public class PruebasProductos {

    public static void main(String[] args){
        // Objetos1

        Producto producto1 = new Producto();

        producto1.nombre = "PC";
        producto1.precio = 2500000;
        producto1.cantidad = 5;

        // Objetos2

        Producto producto2 = new Producto();

        producto2.nombre = "Audifonos";
        producto2.precio = 45000;
        producto2.cantidad = 10;

        // Objetos3

        Producto producto3 = new Producto();

        producto3.nombre = "Cargador";
        producto3.precio = 50000;
        producto3.cantidad = 10;

        // Arreglo de Objectos

        Producto[] productos = new  Producto[3];

            productos[0] = producto1;
            productos[1] = producto2;
            productos[2] = producto3;

        // Recorrer el areglo con for

        for (int i = 0; i < productos.length; i++){

            validarProducto(productos[i].nombre);

            System.out.println("Precio: " + productos[i].precio);
            System.out.println("Cantidad: " + productos[i].cantidad);

            System.out.println("---------------------------");

            
        }

    }

    // Método para validar productos.....
    public static void validarProducto(String producto){

            System.out.println("Validando producto: " + producto);
        }
}