package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloControllerTest {

    @Test
    void applicationMessageTest() {
        HelloController controller = new HelloController();

        assertEquals(
            "Welcome to AWS Jenkins CI/CD Project!",
            controller.home()
        );
    }
}
