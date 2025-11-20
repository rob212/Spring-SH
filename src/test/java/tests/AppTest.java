package tests;

import config.ProjectConfig;
import main.Parrot;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = { ProjectConfig.class })
class AppTest {

    @Autowired
    private ApplicationContext context;

    @Test
    @DisplayName("Test that a Parrot instance " +
            "with the attribute name having the value Polly " +
            "has been added to the Spring context.")
    public void testPollyIsInTheSpringContext() {
        Parrot p = context.getBean(Parrot.class);

        assertEquals("Polly", p.getName());
    }

    @Test
    @DisplayName("Test that the String " +
            "with the value \"Hello\" has been added to the Spring context.")
    public void testHelloStringIsInTheSpringContext() {
        String s = context.getBean(String.class);

        assertEquals("Hello", s);
    }

    @Test
    @DisplayName("Test that the Integer with the value 10 has been added to the Spring context.")
    public void testTenIsInTheSpringContext() {
        Integer ten = context.getBean(Integer.class);

        assertEquals(10, ten);
    }

}