package TestCase;

import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.search;

public class Search_Test extends Base {
	search searchPage;
	
	@Test(priority = 1)
	public void negetiveSearch() throws InterruptedException {
		
		searchPage = new search(driver);
		searchPage.validateNegativeSearch();
		
	}
	
	@Test(priority = 2)
	public void positiveSearch() throws InterruptedException {

		searchPage = new search(driver);
		searchPage.validatePositiveSearch();

	}
	
}
