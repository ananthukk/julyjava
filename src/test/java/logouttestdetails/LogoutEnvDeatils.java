package logouttestdetails;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class LogoutEnvDeatils {
    WebDriver driver;
    String url = "https://practicetestautomation.com/logged-in-successfully/";

    @BeforeClass
    public void preProcessor() {
        driver = new ChromeDriver();
        driver.get(url);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass
    public void postProcessor() {
    	 driver.close();
    }
}