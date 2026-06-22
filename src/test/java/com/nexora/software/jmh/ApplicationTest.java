package com.nexora.software.jmh;

import org.junit.jupiter.api.Test;

import java.io.IOException;

class ApplicationTest {

    @Test
    void whenRunningApplicationClass_thenItShouldWork() throws IOException {
        Application.main(new String[] {});
    }
}