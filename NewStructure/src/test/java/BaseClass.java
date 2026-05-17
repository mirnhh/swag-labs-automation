import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseClass {
    WebDriver browser ;

    @BeforeTest
    public void setup(){
        browser = new ChromeDriver();
        browser.get("https://www.saucedemo.com/");;
        browser.manage().window().maximize();

    }

    /*@AfterTest
    public void Quite() throws InterruptedException {
        Thread.sleep(5000);
        browser.quit();
    }*/
}
