package org.example.test.MiniSpringTest;
import org.example.MiniSpring.MiniApplicationContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MiniApplicationContextTest {
    private MiniApplicationContext context;

    @BeforeEach
    void setUp() {
        context = new MiniApplicationContext("org.example.test");
    }
    @Test
    void testContextLoadsBeans() {
        assertNotNull(context.getBean(UserService.class));
        assertNotNull(context.getBean(UserController.class));
    }

     @Test
    void testDependencyInjection() {
        UserController controller = context.getBean(UserController.class);
        UserService service = controller.getUserService();

        assertNotNull(service);
        assertEquals("Test User", service.getUserName());
    }

     @Test
    void testLifecycleCallback() {
        UserController controller = context.getBean(UserController.class);
        String message = controller.getInitMessage();

        assertNotNull(message);
        assertTrue(message.contains("Test User"));
    }

    @Test
    void testPrototypeScope() {
        PrototypeService service1 = context.getBean(PrototypeService.class);
        PrototypeService service2 = context.getBean(PrototypeService.class);
        assertNotSame(service1, service2);
        assertNotEquals(service1.getId(), service2.getId());
    }

}
