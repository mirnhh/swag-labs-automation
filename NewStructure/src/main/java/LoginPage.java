import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver browser;

    public final By username_field = By.id("user-name");
    public final By password_field = By.id("password");

    public final By login_butt = By.id("login-button");

    public final By login_page_title = By.className("login_logo");

    public LoginPage(WebDriver browser) {
        this.browser = browser;
    }

   public void Enter_username(String username){
       browser.findElement(username_field).sendKeys(username);
   }

    public void Enter_password(String password){
       browser.findElement(password_field).sendKeys(password);

    }

    public void click_login_button(){
       browser.findElement(login_butt).click();
    }

}
