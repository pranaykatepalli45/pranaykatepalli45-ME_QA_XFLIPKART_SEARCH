package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    @Test
    public void testCase01() throws InterruptedException {
        Wrappers w = new Wrappers(driver);

        w.openUrl("https://www.flipkart.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

        w.searchProduct(By.xpath("//input[@type = 'text' and  not(@readonly)]"), "Washing Machine");

        Thread.sleep(2000);

        w.sortPopularity(By.xpath("//div[text() = 'Popularity']"));

        w.itemCountbelowEqual(By.xpath("//span[contains(@id, 'productRating')]/div"), 4);
    }

    @Test
    public void testCase02() throws InterruptedException {
        Wrappers w = new Wrappers(driver);

        w.openUrl("https://www.flipkart.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

        w.searchProduct(By.xpath("//input[@type = 'text' and  not(@readonly)]"), "iPhone");

        Thread.sleep(2000);

        //provide Xpath of titles, xpath of discounts, discount percentage
        w.printTitles(By.xpath(".//div[contains(@class,'RG5Slk')]"), By.xpath(".//div[contains(@class,'HQe8jr')]/span"), 17);

    }

    @Test
    public void testCase03() throws InterruptedException {
        Wrappers w = new Wrappers(driver);

        w.openUrl("https://www.flipkart.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

        w.searchProduct(By.xpath("//input[@type = 'text' and  not(@readonly)]"), "Coffee Mug");

        Thread.sleep(2000);
        
        w.custRatingcheckbox(By.xpath("//div[text() = 'Customer Ratings']/../following-sibling::div/descendant::div[contains(@class, 'tx4xZf')]"), By.xpath("//input[@type = 'checkbox']/following-sibling::div[@class='ybaCDx']"), "4★ & above");

        Thread.sleep(2000);

        w.custRating(By.xpath("//span[@class = 'PvbNMB']"));
    }
     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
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

        System.out.println("Browser Launched");
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}