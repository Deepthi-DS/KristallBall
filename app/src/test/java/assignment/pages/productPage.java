package assignment.pages;

import static assignment.utils.seleniumUtils.*;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

public class productPage {
    private static final String pageEndPoint = "/product";
    String productName;

    public productPage(String productName, ChromeDriver driver) 
    {
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 30), this);
        this.productName = productName;
    }
    @FindBy(xpath="//div[contains(@class,'items-center')]//p[contains(@class,'text-white text')]")
    private WebElement productTitleElement;
    @FindBy(xpath="//div[text()='Overall Rating']/ancestor::div/div[contains(@class,'font-main')]")
    private WebElement ratingAvgElement;
    
    @FindBy(xpath="//p[text()='Share Feedback']")
    private WebElement shareFeedbackBtn;
    @FindBy(xpath="//p[contains(@class ,'text-xs')]")
    private List<WebElement> ratingsList;
    @FindBy(xpath="//div[text()='Overall Rating']/ancestor::div/div[contains(@class,'text-white')]")
    private WebElement overallRatingElement;


    public boolean isProductPageTransitionSuccess(ChromeDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until((ExpectedCondition<Boolean>) wd ->
   ((JavascriptExecutor) wd).executeScript("return document.readyState").equals("complete"));
        return pageTransitionSuccess(driver, pageEndPoint);
    }
    public boolean verifyProductName(ChromeDriver driver) {
        return validateProductName(driver, productName, productTitleElement);
    }
    public void clickShareFeedback(ChromeDriver driver) {
        clickElement(driver, shareFeedbackBtn);
    }  
    public boolean verifyRatingAdded(ChromeDriver driver, String name) { 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until((ExpectedCondition<Boolean>) wd ->
   ((JavascriptExecutor) wd).executeScript("return document.readyState").equals("complete"));
        WebElement nameRating = driver.findElement(By.xpath("//div[text()='" + name +"']"));
        return nameRating.isDisplayed();
    }
    public boolean getAverageRating(ChromeDriver driver) {
        double expectedAvgRating = Double.parseDouble(overallRatingElement.getText());
        return  ratingAvgCalculator(ratingsList, expectedAvgRating);
    }

}
