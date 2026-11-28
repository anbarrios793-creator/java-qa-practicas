
public class ValidarProducto1 {

    public static void main(String[] args){

        String nombre = "Teclado";
        double precio = 85000;
        int cantidad = 5;

        if (precio > 0 && cantidad > 0){

            System.out.println("El producto " + nombre + " esta disponible para la venta");
        }else{
            System.out.println("El producto "+ nombre + " no disponible");
        }


    }

    
}
