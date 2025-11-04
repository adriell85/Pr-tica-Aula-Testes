package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.*;
import org.junit.jupiter.api.Test;

public class QuicksortOKTest {

    @Test
    public void teste1() {
        List<String> listaDesordenada = Arrays.asList("abc");
        List<String> oraculo = Arrays.asList("abc");
        List<String> resultado = new QuicksortOK().ordena(listaDesordenada);
        assertEquals(oraculo, resultado);
    }

    @Test
    public void teste2() {
        List<String> listaDesordenada = Arrays.asList("def", "abc");
        List<String> oraculo = Arrays.asList("abc", "def");
        List<String> resultado = new QuicksortOK().ordena(listaDesordenada);
        assertEquals(oraculo, resultado);
    }

    @Test
    public void teste3() {
        List<String> listaDesordenada = Arrays.asList("abc", "def");
        List<String> oraculo = Arrays.asList("abc", "def");
        List<String> resultado = new QuicksortOK().ordena(listaDesordenada);
        assertEquals(oraculo, resultado);
    }
}
