package package1.AmazonProject;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenerLogic;
import utility.RetryLogic;
@Listeners(ListenerLogic.class)

public class TC_4SearchingAndAddToCartWithoutLogin extends BaseClass{
        @Test(retryAnalyzer=RetryLogic.class)
        public void searchingTheProduct_Cart() throws InterruptedException {
            Reporter.log("Browser and URL launched successfully");
            HomePage homepage=new HomePage(driver);		    
		    homepage.searchingProduct();
		    
		    SearchResultPage searchresultpage=new SearchResultPage(driver);
		    searchresultpage.clickFirstProduct_movingTheControl(driver);
		    Reporter.log("Searching the product(Laptop),clicking on the first result and moving the control to it is successful");
		    
		    ProductPage productpage= new ProductPage(driver);		    
		    productpage.addingToCart();
		    Thread.sleep(2000);
		    Reporter.log("click on add to cart is successful");
		    
		   	    
		    Assert.assertEquals(driver.getTitle(), "Amazon.in Shopping Cart");		    
		    Reporter.log("Test Case is Pass as Assertion is Pass");
		    
    }
}
