package eclipsengit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class EclipsenGit {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			System.setProperty("webdriver.gecko.driver","C:\\Users\\devis\\Downloads\\geckodriver-v0.26.0-win64\\geckodriver.exe");
			WebDriver driver=new FirefoxDriver();
			
			
			driver.get("http://ecommerce-playground.lambdatest.io/index.php?route=account/login");
		
			
			driver.findElement(By.xpath("//*[@id=\"input-email\"]")).sendKeys("deviskumar07@gmail.com");
			driver.findElement(By.xpath("//*[@id=\"input-password\"]")).sendKeys("Gurudevan@22");
	
	}

}