package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;


public class InventoryPage {

    WebDriver driver;

    By prices = By.className("inventory_item_price");
    By items = By.className("inventory_item");
    By cartBadge = By.className("shopping_cart_badge");

    By itemName = By.className("inventory_item_name");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getHighestPricedItem() {

        List<WebElement> itemList = driver.findElements(items);
        WebElement highestItem = null;
        double highestPrice = 0.0;

        for (WebElement item : itemList) {
            String priceText = item.findElement(prices).getText();
            double price = Double.parseDouble(priceText.replace("$", ""));

            if (price > highestPrice) {
                highestPrice = price;
                highestItem = item;
            }
        }
        return highestItem;
    }

    public void addHighestItemToCart() {
        WebElement highestItem = getHighestPricedItem();
        highestItem.findElement(By.tagName("button")).click();
    }



    public String getHighestItemNameAndPrice() {

        WebElement highestItem = getHighestPricedItem();
        String name = highestItem.findElement(itemName).getText();
        String price = highestItem.findElement(prices).getText();

        return name + " - " + price;
    }

    public int getCartItemCount() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            WebElement badge = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(cartBadge)
            );
            return Integer.parseInt(badge.getText());

        } catch (Exception e) {
            // If badge is not present, cart count is 0
            return 0;
        }
    }

}