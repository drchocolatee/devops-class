
package com.academy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AppTest {

    @Test
    void testApplicationVersion() {
        assertEquals("1.0.0", App.getVersion());
    }

    @Test
    void testVersionIsNotNull() {
        assertNotNull(App.getVersion());
    }
}

