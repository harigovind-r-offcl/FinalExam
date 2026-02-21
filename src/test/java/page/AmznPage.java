package page;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmznPage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"twotabsearchtextbox\"]")
	WebElement Srch;
	
	@FindBy(xpath="//*[@id=\"nav-search-submit-button\"]")
	WebElement SrchBtn;
	
	@FindBy(xpath="//*[@id=\"anonCarousel3\"]/ol/li[1]/div/div/div[1]/a/div/div[1]/img")
	WebElement Prod;
	
	@FindBy(xpath="//*[@id=\"add-to-cart-button\"]")
	WebElement Crt;
	
	@FindBy(xpath="//*[@id=\"nav-cart-count-container\"]/span[2]")
	WebElement CrtIcn;
	
	@FindBy(xpath="//*[@id=\"sc-active-15a15cef-bcee-4a53-a73c-c68fe584804a\"]/div[4]/div/div[2]/div[1]/span[1]/span[1]/fieldset/div[2]/div/button[1]/span")
	WebElement RemvCrt;
	
	public AmznPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	public void titlVerfy()
	{
		String srh=driver.getTitle();
		System.out.println(srh);
		String srh2="Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";
		if(srh2.equalsIgnoreCase(srh))
		{
			System.out.println("Title Verified...");
		}
		
		else
		{
			System.out.println("xxx...Title Not Matching...xxx");
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
	}
	
	public void Search() 
	{
		Srch.sendKeys("Laptop");
		SrchBtn.click();
		Prod.click();
	}
	
	public void SwtchWind()
	{
		String parentWindow=driver.getWindowHandle();
		System.out.println("Parent window title"+driver.getTitle());
		//driver.findElement(By.xpath("/html/body/p[1]/a")).click();

		Set<String> allWindows=driver.getWindowHandles();
		for(String handle:allWindows)
		{
			if(!handle.equalsIgnoreCase(parentWindow))
			{
				driver.switchTo().window(handle);
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollBy(0,3000)");

				Crt.click();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				driver.close();
			}
		}
	}

	public void CrtView()
	{
		CrtIcn.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		RemvCrt.click();
	}
	
	public void ScrnSht() throws IOException
	{
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c,new File("C:\\Users\\harig\\OneDrive\\Pictures\\Screenshots\\ScrnShotCart.png"));
	}
}
