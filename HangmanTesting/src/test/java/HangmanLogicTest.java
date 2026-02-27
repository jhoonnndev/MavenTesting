import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HangmanLogicTest {

    private HangmanLogic logic;

    @BeforeEach
    void setUp() {
        logic = new HangmanLogic();
        // Inicializamos la palabra secreta antes de cada test
        logic.setSecret("JAVA");
    }

    @Test
    void testSetSecretYEstadoInicial() {
        // Comprobamos que guarda la palabra correctamente
        assertEquals("JAVA", logic.getSecret());
        // Al ser 4 letras, el estado inicial debe tener 4 guiones con espacios
        assertEquals("_ _ _ _ ", logic.getCurrentWordState());
    }

    @Test
    void testGuessLetterLetraCorrectaRepetida() {
        // Intentamos adivinar la 'A', que aparece dos veces en "JAVA"
        boolean acierto = logic.guessLetter("A");

        assertTrue(acierto, "Debe devolver true porque la 'A' es correcta");
        // Las posiciones 1 y 3 deben revelarse
        assertEquals("_ A _ A ", logic.getCurrentWordState());
    }

    @Test
    void testGuessLetterLetraIncorrecta() {
        // Intentamos una letra que no existe
        boolean acierto = logic.guessLetter("Z");

        assertFalse(acierto, "Debe devolver false porque la 'Z' no está");
        // El estado debe seguir intacto
        assertEquals("_ _ _ _ ", logic.getCurrentWordState());
    }

    @Test
    void testGuessLetterAcumulacionDeAciertos() {
        // Adivinamos la 'J'
        logic.guessLetter("J");
        assertEquals("J _ _ _ ", logic.getCurrentWordState(), "Debe revelar la J");

        // Adivinamos la 'V'
        boolean acierto = logic.guessLetter("V");
        assertTrue(acierto);
        // Debe conservar la 'J' que ya habíamos adivinado antes y añadir la 'V'
        assertEquals("J _ V _ ", logic.getCurrentWordState(), "Debe mantener la J y añadir la V");
    }
}