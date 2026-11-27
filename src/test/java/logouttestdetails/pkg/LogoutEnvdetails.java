package logouttestdetails.pkg;

import loginteatenvdetails.pkg.LoginENvdeatails;
import logintestpagedetails.pkg.LoginPageDetails;
import logouttestpagedetails.LogoutPageDetails;
import org.testng.annotations.Test;

public class LogoutEnvdetails extends LoginENvdeatails {

    @Test
    public void testLoginAndLogout() throws InterruptedException {

        LoginPageDetails loginPage = new LoginPageDetails(driver);
        loginPage.setValues("student", "Password123");
        loginPage.loginBTN();

        Thread.sleep(2000);

        LogoutPageDetails logoutPage = new LogoutPageDetails(driver);
        logoutPage.clickLogout();
    }
}