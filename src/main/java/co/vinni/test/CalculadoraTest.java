package co.vinni.test;

import co.vinni.util.Operaciones;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class CalculadoraTest {
    @Test
    public void testSumarStrings(){
        Operaciones calc =  new Operaciones();
        long resultado = calc.sumar("2","3");
        assertEquals(String.valueOf(5), resultado, "La suma de ´2´ y ´3´ deberia ser ´5´");
    }
}
