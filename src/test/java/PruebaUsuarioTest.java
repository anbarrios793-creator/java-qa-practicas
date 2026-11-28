import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PruebaUsuarioTest {

    @Test
    public void usuarioMayorDeEdad() {

        int edad = 22;

        assertTrue(edad >= 18);
    }
    
    @Test
    public void usuarioMenorDeEdad() {

        int edad = 17;

        assertFalse(edad >= 18);
    }

    @Test
    public void usuarioActivoMayorDeEdad() {
        
        int edad = 22;
        boolean activo = true;

        assertTrue( edad >= 18 && activo);

    }

    @Test
    public void usuarioInactivo() {

        int edad = 25;
        boolean activo = false;

        assertFalse(edad >= 18 && activo);
    }

    @Test 
    public void usuarioTieneEdadLimite() {

        int edad = 18;

        assertTrue(edad >= 18);
    }

    @Test 
    public void usuarioJusto18Anios() {

        int edad = 18;

        assertTrue(edad >= 18);
    }

    @Test 
    public void validarUsuarioCarlos() {

        Usuario carlos = new Usuario();

        carlos.nombre = "Carlos";
        carlos.edad = 22;
        carlos.activo = true;

        assertTrue(SistemaValidacionQA.esUsuarioValido(carlos));
    }

    @Test 
    public void validarUsuarioAngela() {

        Usuario angela = new Usuario();

        angela.nombre = "Angela";
        angela.edad = 17 ;
        angela.activo = true;

        assertFalse(SistemaValidacionQA.esUsuarioValido(angela));
    }

     @Test 
    public void validarUsuarioPedro() {

        Usuario pedro = new Usuario();

        pedro.nombre = "Pedro";
        pedro.edad = 25 ;
        pedro.activo = false;

        assertFalse(SistemaValidacionQA.esUsuarioValido(pedro));
    }

     @Test 
    public void validarUsuarioLaura() {

        Usuario laura = new Usuario();

        laura.nombre = "Laura";
        laura.edad = 30 ;
        laura.activo = true;

        assertTrue(SistemaValidacionQA.esUsuarioValido(laura));
    }
}
