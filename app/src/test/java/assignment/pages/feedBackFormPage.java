package assignment.pages;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import static assignment.utils.seleniumUtils.*;

public class feedBackFormPage {
    private static final String pageEndPoint = "/feedback";

    public feedBackFormPage(ChromeDriver driver) {
        // constructor
        // Intialize the elements when the page object is created using lazy loading
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 30), this);

    }
    @FindBy(xpath="//input[contains(@placeholder,'name')]")
    private WebElement nameInputBox;
    @FindBy(xpath="//input[contains(@placeholder,'email')]")
    private WebElement emailInputBox;

    @FindBy(xpath="//p[@class ='text-xl']")
    private List<WebElement> feedbackRating;
    @FindBy(xpath="//textarea[contains(@placeholder,'comments')]")
    private WebElement commentsTextArea;
    @FindBy(xpath="//p[text()='Submit']")
    private WebElement submitBtn;

    public void enterName(ChromeDriver driver, String name) {
       sendText(driver, nameInputBox, name);
    }  
    public void enterEmail(ChromeDriver driver, String email) {
        sendText(driver, emailInputBox, email);
     }  
     public void selectRating(ChromeDriver driver, int rating) {
        for (int i = 0; i < feedbackRating.size(); i++) {
           if (i == rating - 1) {
               clickElement(driver, feedbackRating.get(i));
               break;
           }    
        }
     }  
     public void enterComments(ChromeDriver driver, String comments) {
        sendText(driver, commentsTextArea, comments);
     }  
     public void clickSubmit(ChromeDriver driver) {
        clickElement(driver, submitBtn);
     }  
    // to validate completion of feedback form submission
      public boolean isFeedbackFormSubmissionSuccess(ChromeDriver driver) {
         WebElement thankYouMsg = driver.findElement(By.xpath("//div[text()='Thankyou!']"));
         waitForElementToBeVisible(driver, thankYouMsg);
         
         return thankYouMsg.isDisplayed();
      }


}
