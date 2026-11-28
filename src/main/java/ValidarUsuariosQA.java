
public class ValidarUsuariosQA {
    public static void main(String[] args){

        ValidarUsuariosQA("Carlos", 22, true);
        ValidarUsuariosQA("Angela", 17, true);
        ValidarUsuariosQA("Pedro", 25, false);


    }

    public static void ValidarUsuariosQA(String nombre, int edad, boolean activo){

        if ( edad >= 18 && activo ) {

            System.out.println(nombre + " Usuario válido");
            
        }else {
            System.out.println(nombre + " Usuario no válido");
        }
    }
}
