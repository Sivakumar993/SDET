package AutomatioQA.AutomationQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launchbrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

        // 2. Maximize the window
        driver.manage().window().maximize();

        // 3. Navigate to a URL
        driver.get("https://www.google.com");

	}

}
