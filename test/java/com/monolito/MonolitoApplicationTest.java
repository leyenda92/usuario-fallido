// test/java/com/monolito/MonolitoApplicationTest.java
package com.monolito;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MonolitoApplicationTest {
    
    @Test
    void deberiaCrearUsuario() {
        // RED - Este test falla porque no existe la clase Usuario
        Usuario usuario = new Usuario("Juan");
        assertEquals("Juan", usuario.getNombre());
    }
}