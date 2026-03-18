package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;


public class cashpage {
	WebDriver driver;
	public cashpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		System.out.println(driver);
	}
	public String title()
	{
		System.out.println("title= ");
		return driver.getTitle();
	}
}
