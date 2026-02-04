package guru.springframework;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class GreatingTest {

    private Greating greating;

    @BeforeAll
    public static void beforeAll() {
        System.out.println("In BeforeAll...");
    }

    @BeforeEach
    void setUp() {
        System.out.println("In BeforeEach...");

        greating = new Greating();
    }

    @Test
    void helloWorld() {

        // Act
        String message = greating.helloWorld();

        // Assert
        assertEquals("Hello World", message);
    }

    @Test
    void testHelloWorld() {

        // Act
        String message = greating.helloWorld("Bass");

        // Assert
        assertEquals("Hello Bass", message);
    }

    @AfterEach
    void tearDown() {
        System.out.println("In AfterEach...");
    }

    @AfterAll
    public static void afterAll() {
        System.out.println("In AfterAll...");
    }
}