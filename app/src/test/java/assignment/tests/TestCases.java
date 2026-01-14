package assignment.tests;



import static assignment.utils.seleniumUtils.*;

import java.io.File;
import java.util.logging.Level;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;



import assignment.pages.alcoholTypeSelectionPage;
import assignment.pages.feedBackFormPage;
import assignment.pages.homePage;
import assignment.pages.productListPage;
import assignment.pages.productPage;



import org.apache.commons.io.FileUtils;

public class TestCases {
    
    static ChromeDriver driver;
   
    @BeforeSuite
    public void startBrowser() {
        // setup code
         System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }
    
    @Test(enabled = true)
    public void testCase01() {
        /* Steps of test Case 01
        a. Open URL "https://smartpad-customer-feedback.vercel.app/" 
        b. click on Get Started in homepage
        c. check for page transition into alcohol type selection page
        d. Validate the list of alcohol types */
        
        // to validate use soft assert
        System.out.println("Executing Test Case 01");
        SoftAssert softAssert = new SoftAssert();
        String url = "https://smartpad-customer-feedback.vercel.app/";
        openUrl(driver, url);
        softAssert.assertTrue(pageTransitionSuccess(driver, url),"Page transition to home page failed");
        //click on Get Started
        // create an object of homePage, alcoholTypeSelectionPage
        homePage homePageObj = new homePage(driver);
        alcoholTypeSelectionPage alcoholTypeSelectionPageObj = new alcoholTypeSelectionPage(driver);
        homePageObj.clickGetStarted(driver);
        // validate page transition to alcohol type selection page  
        softAssert.assertTrue(alcoholTypeSelectionPageObj.isAloholPageTransitionSuccess(driver),"Page transition to alcohol type selection page failed");
        // validate the list of alcohol types   
        softAssert.assertTrue(alcoholTypeSelectionPageObj.verifyAlcoholTypesDisplayed(),"Validation of alcohol types failed");
        softAssert.assertAll();
        System.out.println("Test Case 01 executed successfully");
    
        
    }

    @Test(enabled = true)
    public void testCase02() throws InterruptedException {
        /* Steps of test Case 02
        a. Open URL "https://smartpad-customer-feedback.vercel.app/" 
        b. click on Get Started in homepage
        c. check for page transition into alcohol type selection page
        d. click on type of alcohol and validate the page transition to respective pages */
        
        System.out.println("Executing Test Case 02");
        String productName = "Beefeater Pink";
        String expectedTitle = "Gin";
        SoftAssert softAssert = new SoftAssert();
        String url = "https://smartpad-customer-feedback.vercel.app/";
        openUrl(driver, url);
        softAssert.assertTrue(pageTransitionSuccess(driver, url),"Page transition to home page failed");    
        //click on Get Started
        // create an object of homePage, alcoholTypeSelectionPage      
        homePage homePageObj = new homePage(driver);
        alcoholTypeSelectionPage alcoholTypeSelectionPageObj = new alcoholTypeSelectionPage(driver);
        productListPage productListPageObj = new productListPage(driver, productName, expectedTitle);
        homePageObj.clickGetStarted(driver);
        // validate page transition to alcohol type selection page      
        softAssert.assertTrue(alcoholTypeSelectionPageObj.isAloholPageTransitionSuccess(driver),"Page transition to alcohol type selection page failed");
        // click on type of alcohol and validate the page transition to respective pages
        alcoholTypeSelectionPageObj.clickOnAlcoholType(driver, expectedTitle);
        
        softAssert.assertTrue(productListPageObj.isGinPageTransitionSuccess(driver),"Page transition to product list page failed");
        // As Login is not implemented, click on Continue without an account
        productListPageObj.clickContinueWithoutAccount(driver);

        Thread.sleep(1000);
        // validate age bar and click Yes   
        productListPageObj.validateAgeBarDisplayed(driver);
        softAssert.assertTrue(productListPageObj.verifyGinPageTitle(driver),"Validation of product list page title failed");
        softAssert.assertAll(); 
        
        
        System.out.println("Test Case 02 executed successfully");
    }

    @Test(enabled = true)
    public void testCase03() throws InterruptedException {
        /* Steps of test Case 03
        a. Open URL "https://smartpad-customer-feedback.vercel.app/" 
        b. click on Get Started in homepage
        c. check for page transition into alcohol type selection page
        d. click on type of alcohol 
        e.click on search box which belongs to the alcohol type*/
        
        System.out.println("Executing Test Case 03");
         String productName = "Beefeater Pink";
        String expectedTitle = "Gin";
        SoftAssert softAssert = new SoftAssert();
        String url = "https://smartpad-customer-feedback.vercel.app/";
        openUrl(driver, url);
        softAssert.assertTrue(pageTransitionSuccess(driver, url),"Page transition to home page failed");    
        //click on Get Started
        // create an object of homePage, alcoholTypeSelectionPage      
        homePage homePageObj = new homePage(driver);
        alcoholTypeSelectionPage alcoholTypeSelectionPageObj = new alcoholTypeSelectionPage(driver);
        productListPage productListPageObj = new productListPage(driver, productName, expectedTitle);
       
        homePageObj.clickGetStarted(driver);
        // validate page transition to alcohol type selection page      
        softAssert.assertTrue(alcoholTypeSelectionPageObj.isAloholPageTransitionSuccess(driver),"Page transition to alcohol type selection page failed");
        // click on type of alcohol and validate the page transition to respective pages
        alcoholTypeSelectionPageObj.clickOnAlcoholType(driver, expectedTitle);
        
        softAssert.assertTrue(productListPageObj.isGinPageTransitionSuccess(driver),"Page transition to product list page failed");
        // As Login is not implemented, click on Continue without an account
        productListPageObj.clickContinueWithoutAccount(driver);

        
        // validate age bar and click Yes   
        productListPageObj.validateAgeBarDisplayed(driver);
        // search for a valid product in the search box
        productListPageObj.searchForProduct(driver, productName);
        // validate the results displayed are related to the searched product
       
        Thread.sleep(1000);
        //System.out.println(productListPageObj.validateSearchedProductDisplayed(driver, productName));
        softAssert.assertTrue(productListPageObj.validateSearchedProductDisplayed(driver, productName),"Validation of searched product failed");
       
        softAssert.assertAll();
        

        System.out.println("Test Case 03 executed successfully");
    }    
    
    @Test(enabled = true)
    public void testCase04() throws InterruptedException {
        /* Steps of test Case 03
        a. Open URL "https://smartpad-customer-feedback.vercel.app/" 
        b. click on Get Started in homepage
        c. check for page transition into alcohol type selection page
        d. click on type of alcohol 
        e. click on search box which doesn't belongs to the alcohol type*/
        
        System.out.println("Executing Test Case 04");
         String productName = "Beefeater Pink";
        String expectedTitle = "Whisky";
        SoftAssert softAssert = new SoftAssert();
        String url = "https://smartpad-customer-feedback.vercel.app/";
        openUrl(driver, url);
        softAssert.assertTrue(pageTransitionSuccess(driver, url),"Page transition to home page failed");    
        //click on Get Started
        // create an object of homePage, alcoholTypeSelectionPage      
        homePage homePageObj = new homePage(driver);
        alcoholTypeSelectionPage alcoholTypeSelectionPageObj = new alcoholTypeSelectionPage(driver);
        productListPage productListPageObj = new productListPage(driver, productName, expectedTitle);
       
        homePageObj.clickGetStarted(driver);
        // validate page transition to alcohol type selection page      
        softAssert.assertTrue(alcoholTypeSelectionPageObj.isAloholPageTransitionSuccess(driver),"Page transition to alcohol type selection page failed");
        // click on type of alcohol and validate the page transition to respective pages
        alcoholTypeSelectionPageObj.clickOnAlcoholType(driver, expectedTitle);
        
        softAssert.assertTrue(productListPageObj.isGinPageTransitionSuccess(driver),"Page transition to product list page failed");
        // As Login is not implemented, click on Continue without an account
        productListPageObj.clickContinueWithoutAccount(driver);
         productListPageObj.validateAgeBarDisplayed(driver);

        Thread.sleep(1000);
        // validate age bar and click Yes   
        //productListPageObj.validateAgeBarDisplayed(driver);
        // search for a valid product in the search box
        productListPageObj.searchForProduct(driver, productName);
        // validate the results displayed are related to the searched product
        softAssert.assertFalse(productListPageObj.validateSearchedProductDisplayed(driver, productName),"Validation of searched product failed");
       
        softAssert.assertAll();
        

        System.out.println("Test Case 04 executed successfully");
    }  
    @Test(enabled=true) 
    public void testCase05() throws InterruptedException {
        /* Steps of test Case 05
        a. Open URL "https://smartpad-customer-feedback.vercel.app/" 
        b. click on Get Started in homepage
        c. check for page transition into alcohol type selection page
        d. click on type of alcohol 
        e. select a product from the list
        f. validate product name in product page
        g. click on Share Feedback
        h. fill the feedback form and submit
        i. validate if the feedback is added
        j. validate the average rating */
        
        System.out.println("Executing Test Case 05");
        //
        String productName = "1800 Silver x Daniel Cord";
        String expectedTitle = "Tequila";
        SoftAssert softAssert = new SoftAssert();
        String url = "https://smartpad-customer-feedback.vercel.app/";
        openUrl(driver, url);
        softAssert.assertTrue(pageTransitionSuccess(driver, url),"Page transition to home page failed");    
        //click on Get Started
        // create an object of homePage, alcoholTypeSelectionPage      
        homePage homePageObj = new homePage(driver);
        alcoholTypeSelectionPage alcoholTypeSelectionPageObj = new alcoholTypeSelectionPage(driver);
        productListPage productListPageObj = new productListPage(driver, productName, expectedTitle);
        productPage productPageObj = new productPage(productName, driver);
        feedBackFormPage feedBackFormPageObj = new feedBackFormPage(driver);
       
        homePageObj.clickGetStarted(driver);
        // validate page transition to alcohol type selection page      
        softAssert.assertTrue(alcoholTypeSelectionPageObj.isAloholPageTransitionSuccess(driver),"Page transition to alcohol type selection page failed");
        // click on type of alcohol and validate the page transition to respective pages
        alcoholTypeSelectionPageObj.clickOnAlcoholType(driver, expectedTitle);
        
        softAssert.assertTrue(productListPageObj.isGinPageTransitionSuccess(driver),"Page transition to product list page failed");
        // As Login is not implemented, click on Continue without an account
        productListPageObj.clickContinueWithoutAccount(driver);
        productListPageObj.validateAgeBarDisplayed(driver);

        // select the product from the list
        productListPageObj.selectGinProduct(driver);
        // validate product page transition
        Thread.sleep(1000);
        softAssert.assertTrue(productPageObj.isProductPageTransitionSuccess(driver),"Page transition to product page failed");
        // validate product name   
        Thread.sleep(1000); 
        softAssert.assertTrue(productPageObj.verifyProductName(driver),"Validation of product name in product page failed");
        // click on Share Feedback     
        productPageObj.clickShareFeedback(driver);
        // fill the feedback form and submit
        String name = "newUser";
        String email = "testuser@example.com";
        feedBackFormPageObj.enterName(driver, name);
        feedBackFormPageObj.enterEmail(driver, email);
        feedBackFormPageObj.selectRating(driver, 3);
        String maxComment="Good Product\r\n" + //
                        "it tasted the best when had it with friends and loved the combination\r\n" + //
                        "validating the maximum string allowed in the comment section to test the same of\r\n" + //
                         "the random product and verify that it allows a formating for the same in case not validate \r\n" + //
                         "that it is not working as expected and check that the same has\r\n" + //
                         "come the display to validate the feedback  and check for the same  The product na";

        feedBackFormPageObj.enterComments(driver, maxComment);  
        feedBackFormPageObj.clickSubmit(driver);
        Thread.sleep(1000);
        // To validate the feedback is added will have to open the product page again
        //softAssert.assertTrue(feedBackFormPageObj.isFeedbackFormSubmissionSuccess(driver),"Feedback form submission failed");
        openUrl(driver, url);
        homePageObj.clickGetStarted(driver);
        alcoholTypeSelectionPageObj.clickOnAlcoholType(driver, expectedTitle);
        
        productListPageObj.clickContinueWithoutAccount(driver);
        productListPageObj.selectGinProduct(driver);
        Thread.sleep(1000);
        softAssert.assertTrue(productPageObj.isProductPageTransitionSuccess(driver),"Page transition to product page failed");
        //check for the added feedback
        Thread.sleep(1000);
        softAssert.assertTrue( productPageObj.verifyRatingAdded(driver, name),"Validation of added feedback failed");
        // validate average rating  
        softAssert .assertTrue(productPageObj.getAverageRating(driver),"Validation of average rating failed");
        softAssert.assertAll();

    }
    @Test(enabled = true) 
    public void testCase06() throws InterruptedException {
        /* Steps of test Case 06
        a. Open URL "https://smartpad-customer-feedback.vercel.app/" 
        b. click on Get Started in homepage
        c. check for page transition into alcohol type selection page
        d. click on type of alcohol 
        e. select a product from the list
        f. validate product name in product page
        g. validate average rating */
        
        System.out.println("Executing Test Case 06");
        //
        String productName = "Beefeater Pink";
        String expectedTitle = "Gin";
        SoftAssert softAssert = new SoftAssert();
        String url = "https://smartpad-customer-feedback.vercel.app/";
        openUrl(driver, url);
        softAssert.assertTrue(pageTransitionSuccess(driver, url),"Page transition to home page failed");    
        //click on Get Started
        // create an object of homePage, alcoholTypeSelectionPage      
        homePage homePageObj = new homePage(driver);
        alcoholTypeSelectionPage alcoholTypeSelectionPageObj = new alcoholTypeSelectionPage(driver);
        productListPage productListPageObj = new productListPage(driver, productName, expectedTitle);
        productPage productPageObj = new productPage(productName, driver);
        
       
        homePageObj.clickGetStarted(driver);
        // validate page transition to alcohol type selection page      
        softAssert.assertTrue(alcoholTypeSelectionPageObj.isAloholPageTransitionSuccess(driver),"Page transition to alcohol type selection page failed");
        // click on type of alcohol and validate the page transition to respective pages
        alcoholTypeSelectionPageObj.clickOnAlcoholType(driver, expectedTitle);
        
        softAssert.assertTrue(productListPageObj.isGinPageTransitionSuccess(driver),"Page transition to product list page failed");
        // As Login is not implemented, click on Continue without an account
        productListPageObj.clickContinueWithoutAccount(driver);
        productListPageObj.validateAgeBarDisplayed(driver);

        // select the product from the list
        productListPageObj.selectGinProduct(driver);
        // validate product page transition
        Thread.sleep(1000);
        softAssert.assertTrue(productPageObj.isProductPageTransitionSuccess(driver),"Page transition to product page failed");
        // validate product name    
        softAssert.assertTrue(productPageObj.verifyProductName(driver),"Validation of product name in product page failed");
        // verify avg rating
        softAssert .assertTrue(productPageObj.getAverageRating(driver),"Validation of average rating failed");
        softAssert.assertAll();
       
       
    }

  


    @AfterSuite
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
    public static void  takeScreenshot(WebDriver driver, String screenshotType, String description) {
        try {
            String screenShotDir = new File(System.getProperty("user.dir")).getAbsolutePath() + "/screenshots";
            
            File theDir = new File(screenShotDir);
            if (!theDir.exists()) {
                theDir.mkdirs();
            }
            String timestamp = String.valueOf(java.time.LocalDateTime.now());
            //String testName = String.format("screenshot_%s_%s_%s.png", timestamp, screenshotType, description);
            String fileName = screenshotType.replaceAll("[^a-zA-Z0-9_-]", "_") + 
                         "_" + timestamp + ".png";
            TakesScreenshot scrShot = ((TakesScreenshot) driver);
            File SrcFile = scrShot.getScreenshotAs(OutputType.FILE);
            File DestFile = new File(screenShotDir + "/" + fileName);
            FileUtils.copyFile(SrcFile, DestFile);
            
        } catch (Exception e) {
            e.printStackTrace();
           
        }
       
    }

}

