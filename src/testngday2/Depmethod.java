package testngday2;

import org.testng.annotations.Test;

public class Depmethod {

    @Test(dependsOnMethods = "Register")
    void login() {
        System.out.println("Login Page");
    }

    @Test
    void Register() {
        System.out.println("Register");
    }
}
