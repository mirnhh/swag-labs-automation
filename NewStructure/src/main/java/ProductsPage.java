import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage {

    WebDriver browser;

    public ProductsPage(WebDriver browser) {
        this.browser = browser;
    }

    public final By dropdownlist = By.cssSelector(".product_sort_container");
    public final By menue_butt = By.cssSelector(".bm-burger-button");
    public final By AddToCart_butt = By.id("add-to-cart-sauce-labs-backpack");

    public void select_from_doropDown_list(String option){
        browser.findElement(dropdownlist).click();
        Select select = new Select(browser.findElement(dropdownlist));
        select.selectByContainsVisibleText(option);
    }

    public void OpenMenue (){
        browser.findElement(menue_butt).click();
    }

    public void Click_on_AddToCart_button(){
        browser.findElement(AddToCart_butt).click();
    }



}
