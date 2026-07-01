package edu.csc214.hideandseek;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FuzzyTest {
    @Test
    void interfaceDescriptionReturnsColor() {
        Fuzzy fuzzy = new Fuzzy("gold");

        assertEquals("gold", fuzzy.description());
        assertEquals("gold", fuzzy.color);
    }

    @Test
    void exceptionNullColorIsRejected() {
        assertThrows(NullPointerException.class, () -> new Fuzzy(null));
    }
}
