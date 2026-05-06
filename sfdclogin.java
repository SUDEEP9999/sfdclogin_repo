import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class sfdclogin {

	public static void main(String[] args)throws InterruptedException {
		 
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://dns000001tvjn2a0-dev-ed.develop.my.salesforce.com/");
		Thread.sleep(2000);
		
		WebElement username = driver.findElement(By.xpath("//input[@id='username']"));
		username.sendKeys("Sudeeppatil30@gmail.com");
		
		WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("Patil@0987");
		
		WebElement login = driver.findElement(By.xpath("//input[@name='Login']"));
		login.click();
		Thread.sleep(3000);
		
		WebElement verify = driver.findElement(By.xpath("//input[@type='text']"));
		verify.sendKeys("118997");
		
		WebElement verifybutton = driver.findElement(By.xpath("//input[@type='submit']"));
		verifybutton.click();
		
		
		

	}

}
