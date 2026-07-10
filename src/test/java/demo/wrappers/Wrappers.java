package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    WebDriverWait wait;
    WebDriver driver;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
    }

    public void openUrl(String url) {
        try {
            driver.get(url);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchProduct(By locator, String product) {
        try {
            WebElement searchProd = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            searchProd.sendKeys(product, Keys.ENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sortPopularity(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void itemCountbelowEqual(By locator, int rating) {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));

        int count = 0;

        for (WebElement item : items) {
            Double r = Double.parseDouble(item.getText());
            System.out.println(r);
            if (r <= rating) {
                count++;
            }
        }
        System.out.println("count of items with rating less than or equal to 4 stars " + count);
    }

    public void printTitles(By titlesLocator, By discountLocator, int discountPercen) {
        try {
            List<WebElement> parents = driver.findElements(By.xpath("//div[contains(@class, 'ZFwe0M')]"));

            for (WebElement parent : parents) {
                WebElement title = parent.findElement(titlesLocator);

                List<WebElement> discounts = parent.findElements(discountLocator);

                if (discounts.isEmpty()) {
                    continue;
                }

                String discountText = discounts.get(0).getText();

                System.out.println(discountText);

                int value = Integer.parseInt(discountText.replaceAll("[^0-9]", ""));
                //System.out.println(value);

                if (value > discountPercen) {
                    System.out.println(title.getText()+ " with discount of " +discountText);
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    //parentLocator -> identify parent locator whole customer rating sorting div
    //chkBoxLocator -> identify exact checkbox element -> this is child element of parentLocator
    public void custRatingcheckbox(By parentLocator, By chkBoxLocator,String custRating){
        try{
            List<WebElement> ratingNames = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(parentLocator));

            //input[@type = 'checkbox']/following-sibling::div[@class='ybaCDx']
            //div[text() = 'Customer Ratings']/../following-sibling::div/descendant::div[contains(@class, 'tx4xZf')]

            for(WebElement ratingName : ratingNames){
                //System.out.println(ratingName.getText());
                if(ratingName.getText().equals(custRating)){
                    WebElement checkBox = ratingName.findElement(By.xpath("//input[@type = 'checkbox']/following-sibling::div[@class='ybaCDx']"));
                    checkBox.click();
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    static class Product{
        int reviews;
        String title;
        String imageUrl;

        Product(int reviews, String title, String imageUrl) {
            this.reviews = reviews;
            this.title = title;
            this.imageUrl = imageUrl;
        }
    }

    public void custRating(By locator){
        try{
            List<Product> products = new ArrayList<>();

            List<WebElement> ratings = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));

            List<WebElement> titles = driver.findElements(By.xpath("//a[@class = 'pIpigb']"));

            List<WebElement> imageurlList = driver.findElements(By.xpath("//a[@class = 'GnxRXv']"));


            for (int i=0; i<ratings.size(); i++){
                int n = Integer.parseInt(ratings.get(i).getText().replaceAll("[^0-9]", ""));
                String title = titles.get(i).getText();
                String imageUrl = imageurlList.get(i).getAttribute("href");

                products.add(new Product(n, title, imageUrl));

            }

            products.sort(Comparator.comparingInt(p->p.reviews));
            Collections.reverse(products);

            for (int i=0; i<5; i++){
                Product p = products.get(i);

                System.out.println((i+1)+". "+"Title of product: "+p.title);
                System.out.println((i+1)+". "+"ImageUrl of product: "+p.imageUrl);
                System.out.println((i+1)+". "+"Number of Reviews "+p.reviews);
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
