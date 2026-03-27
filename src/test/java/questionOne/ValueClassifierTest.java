package questionOne;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValueClassifierTest {
    ValueClassifier valueClassifier;

    @BeforeEach
    public void setUp(){
        valueClassifier = new ValueClassifier();
    }

    @Test
    void deveRetornarAlto() {
        assertEquals("ALTO", valueClassifier.classifyValue(11));
    }

    @Test
    void deveRetornarMedio() {
        assertEquals("MÉDIO", valueClassifier.classifyValue(10));
    }

    @Test
    void deveRetornarBaixo() {
        assertEquals("BAIXO", valueClassifier.classifyValue(9));
    }

    @Test
    void deveRetornarCasoRaro(){
        assertEquals("CASO RARO", valueClassifier.classifyValue(-9999));
    }
}
