import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ProductsPageTests extends BaseClass{
    ProductsPage getMyProductPage;
    LoginPage myLoginPage;

    @BeforeTest
    public void Setup_Before_ProductsTests(){
        myLoginPage = new LoginPage(browser);
        myLoginPage.Enter_username("standard_user");
        myLoginPage.Enter_password("secret_sauce");
        myLoginPage.click_login_button();
    }

    @Test
    public void Verify_select_from_dropdownlist(){
        getMyProductPage= new ProductsPage(browser);
        getMyProductPage.select_from_doropDown_list("Price (high to low)");
    }

    @Test
    public void open_Menue(){
        getMyProductPage= new ProductsPage(browser);
        getMyProductPage.OpenMenue();
    }

    @Test
    public void Verify_to_AddtoCart(){
        getMyProductPage= new ProductsPage(browser);
        getMyProductPage.Click_on_AddToCart_button();
    }





}
