package assignment.utils;

import java.text.DecimalFormat;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class seleniumUtils {
    public static void openUrl(ChromeDriver driver, String url) {
        driver.get(url);
    }   
    
    public static void clickElement(ChromeDriver driver, WebElement element ) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }   
    public static boolean pageTransitionSuccess(ChromeDriver driver, String pageEndPoint) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.urlContains(pageEndPoint));
    }
    public static boolean validateList(List<String> expectedList, List<String> actualList) {
        System.out.println("Validating Lists");
        if(expectedList.size() != actualList.size()) {
            return false;
        }
        for(String item : expectedList) {
            if(!actualList.contains(item)) {
                return false;
            }
        }
        return true;
    }  
    public static boolean validateTitle(ChromeDriver driver, String expectedTitle, List<WebElement> titleElements) {
        for(WebElement titleElement : titleElements) {
            if(!titleElement.getText().equals(expectedTitle)) {
                return false;
            }
        }
        return true;
    }
   public static boolean validateProductName (ChromeDriver driver, String expectedProductName, WebElement productTitleElement) {
        return productTitleElement.getText().contains(expectedProductName);
    }
    public static void searchProduct(ChromeDriver driver, WebElement searchBox, String productName) {
        searchBox.clear();
        searchBox.sendKeys(productName, Keys.ENTER);
    }

    public static String getCurrentUrl(ChromeDriver driver) {
        return driver.getCurrentUrl();
    }
   
    public static boolean ratingAvgCalculator(List<WebElement> ratingsList, double expectedAvgRating) {
        int totalRating = 0;
        int noOfRatings = 0;
        for (int i=0; i < ratingsList.size(); i++) {
            int ratingcnt = Integer.parseInt(ratingsList.get(i).getText());
            int rate = i+1;
            totalRating += ratingcnt *rate;
            noOfRatings += ratingcnt;
        }
        DecimalFormat df = new DecimalFormat("0.0");
        double averageRating = (double) totalRating / noOfRatings;
        averageRating = Double.parseDouble(df.format(averageRating));
        System.out.println("Calculated Average Rating: " + averageRating + ", Expected Average Rating: " + expectedAvgRating);
        
        return (averageRating == expectedAvgRating);
    }
    public static void waitForElementToBeVisible(ChromeDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    public static void sendText(ChromeDriver driver, WebElement element, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }
    

}
