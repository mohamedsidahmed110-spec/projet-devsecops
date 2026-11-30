package com.epi.democyber;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloControllerTest {

    @Test
    void pingRetournePong() {
        assertEquals("pong", new HelloController().ping());
    }

    @Test
    void homeNestPasVide() {
        assertEquals(false, new HelloController().home().isEmpty());
    }
}
