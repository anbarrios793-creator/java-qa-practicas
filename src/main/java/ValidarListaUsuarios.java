
public class ValidarListaUsuarios {
    
    public static void main(String[] args){

        String[] usuarios = {"Laura", "Daniel", "Sofia", "Andres"};

        for(int i = 0; i < usuarios.length; i++){

           validarUsuario(usuarios[i]);
        }
        
    }

    public static void validarUsuario(String nombre){

        System.out.println("Usuario validado: " + nombre);
    }

    
}
