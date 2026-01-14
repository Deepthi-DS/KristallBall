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

public class productListPage {
private static final String pageEndPoint = "/products?alcoholType";
//private static final String expectedTitle = "Gin";
String productName;
String expectedTitle;



    public productListPage(ChromeDriver driver, String productName, String expectedTitle) {
        // wait for page to load completely
        this.expectedTitle = expectedTitle;
        this.productName = productName;
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until((ExpectedCondition<Boolean>) wd ->
   ((JavascriptExecutor) wd).executeScript("return document.readyState").equals("complete"));
   // intialize page elements
   PageFactory.initElements(new AjaxElementLocatorFactory(driver, 30), this);
    }
    @FindBy(xpath="//div[text()='Continue without an account']")
    private WebElement continueWithoutAccountBtn;
    @FindBy(xpath="//p[contains(@class,'text-right')]")
    private List<WebElement> ginPageTitle;
    @FindBy(xpath="//div[contains(text(),'Showing')]")
    private WebElement pageSearchText;
    @FindBy(xpath="//input[contains(@placeholder,'Search')]")
    private WebElement searchBox;
    // the xpath for selecting a product is dynamic and cannot be initialized by page factory
    
     
    


    // validate age bar element is displayed
  
    public boolean isGinPageTransitionSuccess(ChromeDriver driver) {
        waitForElementToBeVisible(driver, ginPageTitle.get(0));
        return pageTransitionSuccess(driver, pageEndPoint);
    }
    public void clickContinueWithoutAccount(ChromeDriver driver) {
        clickElement(driver, continueWithoutAccountBtn);
    }

    public boolean verifyGinPageTitle(ChromeDriver driver) {
        return (validateTitle(driver, expectedTitle, ginPageTitle) && pageSearchText.getText().contains(expectedTitle));
    }
    public void validateAgeBarDisplayed(ChromeDriver driver) throws InterruptedException {
        try {
        WebElement ageBarElement = driver.findElement(By.xpath("//div[contains(text(),'21')]"));
        waitForElementToBeVisible(driver, ageBarElement);
        if (ageBarElement.isDisplayed()) {
            clickElement(driver, driver.findElement(By.xpath("//button[contains(text(),'Yes')]")));
        }
        } catch (Exception e) {
            System.out.println("Exception while validating age bar: " + e.getMessage());
        
    }
}
    public void selectGinProduct(ChromeDriver driver) {
        String productXpath= "//h2[contains(text(),\""+productName+"\")]";
        System.out.println("Selecting product: " + productXpath);
        WebElement ProductElemnet = driver.findElement(By.xpath(productXpath));
        clickElement(driver, ProductElemnet);
    }
    public void searchForProduct(ChromeDriver driver, String productName) {
        searchProduct(driver, searchBox, productName);
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until((ExpectedCondition<Boolean>) wd ->
   ((JavascriptExecutor) wd).executeScript("return document.readyState").equals("complete"));
    }
    public boolean validateSearchedProductDisplayed (ChromeDriver driver, String productName) throws InterruptedException {
        waitForElementToBeVisible(driver, driver.findElement(By.xpath("//h2")));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until((ExpectedCondition<Boolean>) wd ->
   ((JavascriptExecutor) wd).executeScript("return document.readyState").equals("complete"));
        List<WebElement> ProductElement = driver.findElements(By.xpath("//h2"));
        if (ProductElement.size() == 0) {
            return false;
        }
       
        // wait for the element to be visible
        waitForElementToBeVisible(driver, ProductElement.get(0));
        for (WebElement product : ProductElement) {
            
            if (product.getText().contains(productName)) {
                continue;
            }
            else {
                return false;
            }

        }
        return true;
    }
}

