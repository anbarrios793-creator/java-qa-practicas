
public class ValidarRegistro {
    
    public static void main(String[] args){

        String nombre = "Angela";
        int edad = 17;
        boolean activo = true;

        if (edad >= 18 && activo ) {
            
            System.out.println("Usuario" +nombre +" Válido");

        }else{

            System.out.println("Usuario " +nombre + " no válido");
        }

    }
}
