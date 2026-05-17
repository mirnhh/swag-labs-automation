import org.testng.annotations.Test;

public class LoginPageTests extends BaseClass{

    LoginPage myLogin;

    @Test(priority = 1, groups = "Regression")
    public void Check_login_with_Happy_Scenario() throws InterruptedException {
        myLogin = new LoginPage(browser);
        myLogin.Enter_username("standard_user");
        myLogin.Enter_password("secret_sauce");
        Thread.sleep(3000);
        myLogin.click_login_button();

    }

    @Test
    public void Check_login_with_Sad_Scenario(){
        myLogin = new LoginPage(browser);
        myLogin.Enter_username(" ");
        myLogin.Enter_password("secret_sauce1");
        myLogin.click_login_button();
    }


}
