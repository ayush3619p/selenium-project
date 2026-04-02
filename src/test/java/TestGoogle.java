import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class TestGoogle {

    @Test
    public void testGoogleTitle() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // IMPORTANT for Jenkins
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.google.com");

        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        driver.quit();
    }
}