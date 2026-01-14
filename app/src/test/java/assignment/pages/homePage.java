package assignment.pages;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import static assignment.utils.seleniumUtils.*;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;


public class homePage {
    
    public homePage(ChromeDriver driver) {
        // Intialize the elements when the page object is created using lazy loading
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 30), this);
    } 
    @FindBy(xpath="//div[text()='Get started']") 
    private WebElement getStartedBtn;


    // create a method to click on get started button
    public void clickGetStarted(ChromeDriver driver) {
        clickElement(driver, getStartedBtn);
    }

     
}

