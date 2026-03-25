package TestCase;

import java.util.Locale.Category;

import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.Categories;

public class All_Category extends Base {
	
	Categories categoryPage;
	
	@Test
	public void allCategory() throws InterruptedException {
		
		categoryPage = new Categories(driver);
		categoryPage.CheckAllCategory();
		
	}

}
