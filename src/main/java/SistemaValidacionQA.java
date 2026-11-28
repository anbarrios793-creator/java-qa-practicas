
public class SistemaValidacionQA {

    public static void main(String[] args){

        Usuario usuario1 = new Usuario();

        usuario1.nombre = "Carlos";
        usuario1.edad = 22;
        usuario1.activo = true;


        Usuario usuario2 = new Usuario();

        usuario2.nombre = "Angela";
        usuario2.edad = 17;
        usuario2.activo = true;

        Usuario usuario3 = new Usuario();

        usuario3.nombre = "Pedro";
        usuario3.edad = 25;
        usuario3.activo = false;

        Usuario usuario4 = new Usuario();

        usuario4.nombre = "Laura";
        usuario4.edad = 30;
        usuario4.activo = true;

        Usuario[] usuarios = new Usuario[4];

        usuarios[0] = usuario1;
        usuarios[1] = usuario2;
        usuarios[2] = usuario3;
        usuarios[3] = usuario4;

        for (int i = 0; i < usuarios.length; i++){

            validarUsuario(usuarios[i]);
        }

        
    }

    public static boolean esUsuarioValido(Usuario usuario){

        return usuario.edad >= 18 && usuario.activo;
    }

    public static void validarUsuario(Usuario usuario){

        if (usuario.edad >= 18 && usuario.activo){

            System.out.println(usuario.nombre + ": Acceso permitido");
        }else{

            System.out.println(usuario.nombre + ": Acceso rechazado");
        }
        
    }
    
}
