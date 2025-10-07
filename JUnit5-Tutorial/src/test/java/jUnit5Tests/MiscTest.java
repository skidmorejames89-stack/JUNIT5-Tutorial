package jUnit5Tests;

import org.junit.jupiter.api.*;

public class MiscTest {

    @Test
    @Timeout(5)
    void timeout() throws InterruptedException {
        System.out.println("This is the test with the timeout");
        Thread.sleep(6000);
    }

    @Test
    @Timeout(90)
    @DisplayName("This is the nice method")
    @Tag("theTag")
    void annotatedMethod1(){
        System.out.println("This is the annotated method");
    }

    //Refer to MyAnnotation interface
    @MyAnnotation
    void annotatedMethod2(){
        System.out.println("This is the custom annotated method");
    }

    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @Nested
    class NestedTest{

        @BeforeAll
        void beforeAll(){
            System.out.println("Before all in nested test");
        }

        @Test
        void nestedTestMethod(){
            System.out.println("Nested test method");
        }
    }

}
