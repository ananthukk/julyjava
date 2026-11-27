package logouttestpagedetails;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPageDetails {
    public WebDriver driver;

    @FindBy(xpath = "//a[contains(text(),'Log out')]")
    WebElement logoutBtn;

    @FindBy(className = "post-title")
    WebElement successHeader;

    public LogoutPageDetails(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickLogout() throws InterruptedException {
        Thread.sleep(1000);
        logoutBtn.click();
    }

    public String getHeaderText() {
        return successHeader.getText();
    }
}