import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ZebraLearnLogin {

    public static void main(String[] args) {

        // 1️⃣ Automatically handles ChromeDriver setup
   //     WebDriverManager.chromedriver().setup();

        // 2️⃣ Launch Chrome
        WebDriver driver = new ChromeDriver();

        // 3️⃣ Open application
        driver.get("https://staging.zebralearn.com");
        driver.manage().window().maximize();

        // 4️⃣ Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // click the signUp button in the home page.
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[normalize-space()='Sign In']]"))).click();
        System.out.println("✅ Sign In button clicked successfully");
        
        // 5️⃣ Locate Email field & enter value
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email' and @name='email']")));

        emailField.click();
        emailField.sendKeys("aceerp.suraj@gmail.com");
        System.out.println("✅ Email entered successfully");

        // Optional pause to see result
        

        // 6️⃣ Enter Password
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password' and @name='password']")));
        passwordField.click();
        passwordField.sendKeys("Abcd@123");
        System.out.println("✅ Email & Password entered successfully");
        
        // 7️⃣ Click Login button
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[normalize-space()='Login']]"))).click();

        System.out.println("✅ Login flow executed successfully");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 6️⃣ Close browser
        // driver.quit();
    }
}
