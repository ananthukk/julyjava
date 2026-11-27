package logintestdetails.pkg;

import loginteatenvdetails.pkg.LoginENvdeatails;
import logintestpagedetails.pkg.LoginPageDetails;
import org.testng.annotations.Test;

public class LoginTestDeatails extends LoginENvdeatails {
    @Test
    public void testLogin() throws InterruptedException {
        LoginPageDetails ob = new LoginPageDetails(driver);
        ob.setValues("student", "Password123");
        ob.loginBTN();
    }
}