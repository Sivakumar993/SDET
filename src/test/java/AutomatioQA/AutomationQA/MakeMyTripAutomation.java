package AutomatioQA.AutomationQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MakeMyTripAutomation {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();
            driver.get("https://www.makemytrip.com/");

            // 1. Handle the login/discount pop-up if it appears
            try {
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='commonModal__close']"))).click();
            } catch (Exception e) {
                System.out.println("No pop-up appeared.");
            }

            // 2. Select Round Trip
            WebElement roundTrip = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@data-cy='roundTrip']")));
            roundTrip.click();

            // 3. Enter FROM Location (HYD)
            driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[1]/div[1]/label")).click();
            WebElement fromInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='From']")));
            fromInput.sendKeys("HYD");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li//span[contains(text(),'Hyderabad')]"))).click();

            // 4. Enter TO Location (MAA)
            // Note: MakeMyTrip often automatically opens the 'To' field after 'From' is selected
            WebElement toInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='To']")));
            toInput.sendKeys("MAA");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li//span[contains(text(),'Chennai')]"))).click();

            // 5. Select Departure and Return Dates
            // Selecting current date for Departure and a few days later for Return
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='dayPickerDay'])[1]"))).click(); 
            // Note: XPath for dates varies; usually, we target a specific aria-label or index
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='dayPickerDay'])[5]"))).click();

            // 6. Click Search
            driver.findElement(By.xpath("//a[text()='Search']")).click();

            // 7. Verify Search Page
            boolean isResultPageDisplayed = wait.until(ExpectedConditions.urlContains("flight/listing"));
            if (isResultPageDisplayed) {
                System.out.println("Success: Search page is displayed.");
            } else {
                System.out.println("Failure: Search page not reached.");
            }

        } finally {
            driver.quit();
        }
    }
}
