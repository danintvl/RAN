
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class TestRan {

    @BeforeAll
    static public void beforeAllTests() {
        System.out.println("Begin");
    }

    @AfterAll
    static public void afterAllTests() {
        System.out.println("End");
    }

    @BeforeEach
    public void before() {
        System.out.println("Before a test");
    }

    @AfterEach
    public void after() {
        System.out.println("After a test");
    }

    @Test
    public void firstTest() {
        System.out.println("My first test...");
        int x = 10 + 20;
        assertEquals(30, x);
        assertTrue(x >= 30);
    }

    @Test
    public void getterTest(){
        Person testPerson = new Person(15,170,"Florent");
        assertEquals(15, testPerson.getAge());
        assertEquals("Florent", testPerson.getName());
        assertEquals(170, testPerson.getSize());
    }

    @Test
    public void setterTest(){
        Person testPerson = new Person(15,170,"Florent");
        testPerson.setAge(30);
        assertEquals("Florent", testPerson.getName());
        assertEquals(30, testPerson.getAge());
        testPerson.setSize(180);
        assertEquals(180, testPerson.getSize());
    }

    @Test
    public void studentInstanceOfPersonTest(){
        Person testPerson = new Person(15,170,"Florent");
        assertTrue(testPerson instanceof Person);
    }

    @Test
    public void personInstanceOfINamed(){
        Person testPerson = new Person(15,170,"Florent");
        assertTrue(testPerson instanceof INamed);
    }
}

