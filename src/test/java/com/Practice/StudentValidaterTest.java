package com.Practice;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
public class StudentValidaterTest {
    //StudentValidater sv=new StudentValidater();
    @BeforeAll
    public static void befall(){
        System.out.println("The testing has been started:");
    }
    @BeforeEach
    public void bef(){
        System.out.println("The test has started:");
    }
    @AfterEach
    public void aft(){
        System.out.println("The test has ended:");
    }
    @Test
    public void validageTest(){
        int age=18;
        Assertions.assertTrue(StudentValidater.ageValidation(age));
    }

    @Test
    public void invalidageTest(){
        int age=-5;
        Assertions.assertFalse(StudentValidater.ageValidation(age));
    }
    @ParameterizedTest
@CsvSource({
    "20, true",
    "65, true",
    "-5, false",
    "150, false",
    "15, false",
    "100, true"
})
public void ageValidationTest(int age, boolean expected) {
    Assertions.assertEquals(
        expected,
        StudentValidater.ageValidation(age)
    );
}

    @Test
    public void validnameTest(){
        String name="khushi";
        Assertions.assertTrue(StudentValidater.nameValidation(name));
    }

    @Test
  public void invalidnameTest(){
    String name=" ";
        Assertions.assertFalse(StudentValidater.nameValidation(name));
    }
    @ParameterizedTest
@CsvSource({
    "Kiara, true",
    "Rahul, true",
    "A, false",
    "Rahul123, false",
    "'', false"
})
public void nameValidationTest(String name, boolean expected) {
    Assertions.assertEquals(
        expected,
        StudentValidater.nameValidation(name)
    );
}
 @Test
  public void validemailTest(){
    String email="khushi@gmail.com";
        Assertions.assertTrue(StudentValidater.emailValidation(email));
    }
     @Test
  public void invalidemailTest(){
    String email="kfg@gm.com";
        Assertions.assertFalse(StudentValidater.emailValidation(email));
    }
  @ParameterizedTest
@CsvSource({
    "kiara@gmail.com, true",
    "user123@yahoo.com, true",
    "invalidemail, false",
    "kiara@gmail, false",
    "@gmail.com, false",
    " a, false"
})
public void emailValidationTest(String email, boolean expected) {
    Assertions.assertEquals(
        expected,
        StudentValidater.emailValidation(email)
    );
}
 @Test
public void nullEmailTest() {
    Assertions.assertFalse(
        StudentValidater.emailValidation(null)
    );
}
 @AfterAll
    public static void aftall(){
        System.out.println("The testing has ended:");
    }

}
