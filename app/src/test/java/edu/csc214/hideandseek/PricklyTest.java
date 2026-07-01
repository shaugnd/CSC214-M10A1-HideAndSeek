package edu.csc214.hideandseek;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PricklyTest {
    @Test
    void interfaceDescriptionReturnsPokey() {
        Feeling prickly = new Prickly();

        assertEquals("Pokey!", prickly.description());
    }
}
