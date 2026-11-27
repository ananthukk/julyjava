package logintestpagedetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageDetails {
   public WebDriver driver;

    @FindBy(name = "username")
    WebElement username;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(id = "submit")
    WebElement login;

   
    public LoginPageDetails (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

   
    public void setValues(String UN, String PWD) throws InterruptedException {
        username.clear();
        username.sendKeys(UN);
        Thread.sleep(1000);
        password.clear();
        password.sendKeys(PWD);
        Thread.sleep(1000);
    }

    public void loginBTN() {
        login.click();
    }
}