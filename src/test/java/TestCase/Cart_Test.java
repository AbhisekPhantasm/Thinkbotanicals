package TestCase;

import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.Cart;

public class Cart_Test extends Base{

    Cart cart;
    
    @Test(priority = 2)
    public void testCart() throws InterruptedException {
    
        cart = new Cart(driver);  
        cart.addToCart();
        cart.CartToCheckout();
        
    }

    @Test(priority = 1)
    public void testCartTestCases() throws InterruptedException {
    
        cart = new Cart(driver);
        cart.CartTestCases();
        
    }

}
