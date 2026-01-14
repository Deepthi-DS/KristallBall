package assignment.pages;
import static assignment.utils.seleniumUtils.*;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class alcoholTypeSelectionPage {
    private static final String pageEndPoint = "/alcohol-types";
    private static final List <String> ExpectedAlcoholTypes = List.of("Gin","Wine","Whisky","Beer","Rum","Vodka","Sake","Brandy","Tequila","Others");

    public  alcoholTypeSelectionPage(ChromeDriver driver) {
        // constructor
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 30), this);
    }
    @FindBy(xpath="//div[contains(@class,'text-white')]")
    private List<WebElement> ActualAlcoholTypesElements;
    @FindBy(xpath="//img[@alt='Gin']")
    private WebElement ginImage;
    @FindBy(xpath="//img[@alt='Wine']")
    private WebElement wineImage;
    @FindBy(xpath="//img[@alt='Whisky']")
    private WebElement whiskyImage;
    @FindBy(xpath="//img[@alt='Beer']")
    private WebElement beerImage;
    @FindBy(xpath="//img[@alt='Rum']")
    private WebElement rumImage;
    @FindBy(xpath="//img[@alt='Vodka']")
    private WebElement vodkaImage;
    @FindBy(xpath="//img[@alt='Sake']")
    private WebElement sakeImage;
    @FindBy(xpath="//img[@alt='Brandy']")
    private WebElement brandyImage;
    @FindBy(xpath="//img[@alt='Tequila']")
    private WebElement tequilaImage;
    @FindBy(xpath="//img[@alt='Others']")
    private WebElement othersImage;

    public boolean isAloholPageTransitionSuccess(ChromeDriver driver) {
            return pageTransitionSuccess(driver, pageEndPoint);
    }
    public boolean verifyAlcoholTypesDisplayed() {
        System.out.println("Inside verifyAlcoholTypesDisplayed method");
      List<String> ActualAlcoholTypes = new ArrayList<>();
        for (WebElement alcoholTypeElement : ActualAlcoholTypesElements) {
            System.out.println("Alcohol Type Displayed: " + alcoholTypeElement.getText());
            ActualAlcoholTypes.add(alcoholTypeElement.getText());

        }
        return validateList(ExpectedAlcoholTypes, ActualAlcoholTypes);
    
    }
    public void clickOnAlcoholType(ChromeDriver driver, String alcoholType) {
        switch(alcoholType.toLowerCase()) {
            case "gin":
                clickElement(driver, ginImage);
                break;
            case "wine":
                clickElement(driver, wineImage);
                break;
            case "whisky":
                clickElement(driver, whiskyImage);
                break;
            case "beer":
                clickElement(driver, beerImage);
                break;
            case "rum":
                clickElement(driver, rumImage);
                break;
            case "vodka":
                clickElement(driver, vodkaImage);
                break;
            case "sake":
                clickElement(driver, sakeImage);
                break;
            case "brandy":
                clickElement(driver, brandyImage);
                break;
            case "tequila":
                clickElement(driver, tequilaImage);
                break;
            case "others":
                clickElement(driver, othersImage);
                break;
            default:
                throw new IllegalArgumentException("Invalid alcohol type: " + alcoholType);
        }
    }
    


}
