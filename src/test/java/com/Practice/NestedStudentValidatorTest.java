package com.Practice;
import org.junit.jupiter.api.*;
public class NestedStudentValidatorTest {
    @Nested
    class Agevalidations{
        @BeforeAll
        public static void one(){
            System.out.println("The test to validate the age has started:");
        }
        @Test
        public void testvalidage(){
            Assertions.assertTrue(StudentValidater.ageValidation(16));
        }
         @Test
        public void testinvalidage(){
            Assertions.assertFalse(StudentValidater.ageValidation(-16));
        }
        @AfterAll
        public static void two(){
            System.out.println("The tests for age are completed:");
        }
    }
    @Nested
    class nameValidations{
         @BeforeAll
        public static void one(){
            System.out.println("The test to validate the name has started:");
        }
         @AfterAll
        public static void two(){
            System.out.println("The tests for name are completed:");
        }
        @Test
        public void testvalidName(){
            Assertions.assertTrue(StudentValidater.nameValidation("Khushi"));
        }
         @Test
        public void testinvalidName(){
            Assertions.assertFalse(StudentValidater.nameValidation("k"));
        }
    }
    @Nested
     class emailValidations{
         @BeforeAll
        public static void one(){
            System.out.println("The test to validate the email has started:");
        }
         @AfterAll
        public static void two(){
            System.out.println("The tests for email are completed:");
        }
        @Test
        public void testvalidEmail(){
            Assertions.assertTrue(StudentValidater.emailValidation("Khushi@gmail.com"));
        }
         @Test
        public void testinvalidEmail(){
            Assertions.assertFalse(StudentValidater.emailValidation("kiara@mrecw.edu.in"));
        }
    }
    
}
