package test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import page.cashpage;

public class cashtest{
	public static WebDriver driver;

	@BeforeTest
	public void Setup()
	{
		driver=new ChromeDriver();
		driver.get("https://cashonpick.com/");
	}
	@Test
	public void ctitle()
	{
		cashpage ob=new cashpage(driver);
		String expTitle="CashOnPick";
		String actTitle=driver.getTitle();
		if(actTitle==expTitle)
			{
			System.out.println("Title succefully verified");
			}
		else
			{
			System.out.println("Title verification failed-actual Title does't match to expected title"+actTitle);
			}
	}
	@Test
	public void countmethod() {
		List<WebElement> linklist=driver.findElements(By.tagName("a"));//findElements
		System.out.println("Total no.of links= "+linklist.size());
		if(linklist.size()==35)
		{
			System.out.println("Total link count is equals to 35"+linklist.size());
		}
		else
		{
			System.out.println("Total link count not equals to 35,the count of links = "+linklist.size());
		}
			}
	@Test
	public void logo() {
	
			boolean logo=driver.findElement(By.xpath("/html/body/div[7]/div[1]/div[2]/div[1]/a/img")).isDisplayed();
	if(logo) {
		System.out.println("Logo Present");
	}else {
		System.out.println("Logo not Present");
	}
	}
	@Test
	public void search() {
		driver.findElement(By.id("auto-searchterms1")).sendKeys("Samsung",Keys.ENTER);
		
		;
	}
	@Test
	public void sortbybox() {
		WebElement sortelement=driver.findElement(By.xpath("//*[@id=\"products-orderby\"]"));
		Select sortbox=new Select(sortelement);
		sortbox.selectByContainsVisibleText("Name:A-Z");}
	@Test
	public void dropdownbox() {
		WebElement Displayelement=driver.findElement(By.xpath("//*[@id=\"products-pagesize\"]"));
		Select Displaybox=new Select(Displayelement);
		String expValue="9";
		//boolean searchelmt="false";
		for(WebElement value:Displaybox.getOptions()) {
			if(value.getText().equals("9")) {
				System.out.println("Value 9 founded");
			}else
			{
				System.out.println("Value 9 not founded");
			}
		}
	}
	
}
