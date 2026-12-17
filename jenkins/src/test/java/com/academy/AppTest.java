package com.academy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testApplicationClassExists() throws ClassNotFoundException {
        assertNotNull(Class.forName("com.academy.App"));
    }

    @Test
    void testApplicationHasMainMethod() throws NoSuchMethodException {
        assertNotNull(App.class.getMethod("main", String[].class));
    }
}
