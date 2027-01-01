package org.drtshock;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class PotatoTest {
    @Test
    void bakedPotatoIsDelicious() {
        Potato potato = new Potato(false) {
            @Override public boolean isBaked() { return true; }
            @Override public boolean isBoiled() { throw new AssertionError("Should short circuit"); }
        };
        assertTrue(potato.isDelicious());
    }

    @Test
    void boilingCanRescueUnbakedPotato() {
        Potato potato = new Potato(true) {
            @Override public boolean isBaked() { return false; }
            @Override public boolean isBoiled() { return true; }
        };
        assertTrue(potato.isDelicious());
    }

    @Test
    void uncookedPotatoIsNotDelicious() {
        Potato potato = new Potato(false) {
            @Override public boolean isBaked() { return false; }
            @Override public boolean isBoiled() { return false; }
        };
        assertFalse(potato.isDelicious());
    }

    @Test
    void propagationCreatesNewPotato() {
        Potato potato = new Potato(true);
        assertNotSame(potato, potato.propagate());
    }
}
