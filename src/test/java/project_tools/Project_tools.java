package project_tools;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Project_tools {
	WebDriver driver;
	
	@BeforeClass
	public  void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	@Test(priority = 0)
	public void registration() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practicesoftwaretesting.com/");
		WebElement signin=driver.findElement(By.linkText("Sign in"));
		signin.click();
		/*WebElement register=driver.findElement(By.linkText("Register your account"));
		register.click();
		driver.findElement(By.id("first_name")).sendKeys("minnu");
		driver.findElement(By.id("last_name")).sendKeys("ks");
		driver.findElement(By.id("dob")).sendKeys("2000-08-26");
		driver.findElement(By.id("street")).sendKeys("cherai");
		driver.findElement(By.id("postal_code")).sendKeys("2566666");
		driver.findElement(By.id("city")).sendKeys("ooty");
		driver.findElement(By.id("state")).sendKeys("kashmir");
		WebElement ind=driver.findElement(By.id("country"));
		Select country=new Select(ind);
		country.selectByVisibleText("India");
		driver.findElement(By.id("phone")).sendKeys("9562037717");
		driver.findElement(By.id("email")).sendKeys("kschippy93@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Chippy@25");
		WebElement see=driver.findElement(By.xpath("//button[@class='btn btn-outline-secondary']//fa-icon[@class='ng-fa-icon']//*[name()='svg']"));
		see.click();
		WebElement register1=driver.findElement(By.xpath("//button[normalize-space()='Register'] "));
		register1.click();*/
	}
	@Test(priority = 1)
	public void login() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		//driver.get("https://practicesoftwaretesting.com/auth/login");
		driver.findElement(By.id("email")).sendKeys("kschippy93@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Chippy@25");
		//driver.findElement(By.xpath(" //button[normalize-space()='Sign in with Google'] "));
		WebElement log=driver.findElement(By.xpath("//input[@value='Login']"));
		log.click();
		Thread.sleep(5000);
		}
	@Test(priority = 2)
	public void home() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		WebElement home1=driver.findElement(By.linkText("Home"));
		home1.click();
		WebElement filter1=driver.findElement(By.xpath("//select[@aria-label='sort']"));
		Select filter2=new Select(filter1);
		filter2.selectByContainsVisibleText("Name (A - Z)");
		Thread.sleep(2000);
		WebElement bag=driver.findElement(By.xpath("//*[@id=\"filters\"]/div[1]/ngx-slider/span[6]"));
		Actions over=new Actions(driver);
		Thread.sleep(2000);
		over.dragAndDropBy(bag, 50,0).perform();
		WebElement filter21=driver.findElement(By.xpath("//select[@aria-label='sort']"));	
		Select filter3=new Select(filter21);
		filter3.selectByContainsVisibleText("Name (Z - A)");
		Thread.sleep(2000);
		WebElement bag1=driver.findElement(By.xpath("//*[@id=\"filters\"]/div[1]/ngx-slider/span[6]"));
		Actions over1=new Actions(driver);
		Thread.sleep(2000);
		over1.dragAndDropBy(bag1, -100,0).perform();
		WebElement filter212=driver.findElement(By.xpath("//select[@aria-label='sort']"));	
		Select filter31=new Select(filter212);
		filter31.selectByContainsVisibleText("Price (Low - High)");
		Thread.sleep(2000);
		WebElement bag3=driver.findElement(By.xpath("//*[@id=\"filters\"]/div[1]/ngx-slider/span[6]"));
		Actions over3=new Actions(driver);
		Thread.sleep(2000);
		over3.dragAndDropBy(bag3, 200,0).perform();
		WebElement filter214=driver.findElement(By.xpath("//select[@aria-label='sort']"));	
		Select filter33=new Select(filter214);
		filter33.selectByContainsVisibleText("Price (High - Low)");
		Thread.sleep(2000);
		driver.findElement(By.id("search-query")).sendKeys("hammer");
		WebElement search=driver.findElement(By.xpath("//*[@id=\"filters\"]/form[2]/div/button[2]"));
		search.click();
		Thread.sleep(2000);
		WebElement cancel=driver.findElement(By.xpath("//*[@id=\"filters\"]/form[2]/div/button[1]"));
		cancel.click();
		Thread.sleep(2000);
		JavascriptExecutor ob=(JavascriptExecutor) driver;
	    ob.executeScript("window.scrollBy(0,1000)");//executestringscript,varies xaxis 1000,2000
		ob.executeScript("window.scrollTo(0,document.body.scrollHeight)");//fullscroll
        Thread.sleep(3000);
        WebElement hand1=driver.findElement(By.xpath("//*[@id=\"filters\"]/fieldset[1]/div[1]/label/input"));
		hand1.click();
		Thread.sleep(2000);
		 WebElement hamme=driver.findElement(By.xpath("//*[@id=\"filters\"]/fieldset[1]/div[1]/ul/fieldset/div[1]/label/input"));
		hamme.click();
		Thread.sleep(2000);
		WebElement chisels=driver.findElement(By.xpath("//*[@id=\"filters\"]/fieldset[1]/div[1]/ul/fieldset/div[6]/label/input"));
		chisels.click();
		Thread.sleep(2000);
		 WebElement hand2=driver.findElement(By.xpath("//*[@id=\"filters\"]/fieldset[1]/div[1]/label/input"));
		hand2.click();
		}
        
        
      
	   @Test(priority = 3 )
	   public void pagination() throws Exception {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		   WebElement n=driver.findElement(By.xpath("//span[normalize-space()='»']"));
	        n.click();
	        Thread.sleep(4000);
	        WebElement nw=driver.findElement(By.xpath("//span[normalize-space()='»']"));
	        nw.click();
	        Thread.sleep(4000);
	        WebElement n1=driver.findElement(By.xpath("//span[normalize-space()='»']"));
	        n1.click();
	        Thread.sleep(4000);
	        WebElement n2=driver.findElement(By.xpath("//span[normalize-space()='»']"));
	        n1.click();
	        Thread.sleep(4000);
	        WebElement n3=driver.findElement(By.xpath("//span[normalize-space()='«']"));
	        n3.click();
	        Thread.sleep(4000);
	        WebElement n4=driver.findElement(By.xpath("//span[normalize-space()='«']"));
	        n4.click();
	        Thread.sleep(4000);
	        WebElement n5=driver.findElement(By.xpath("//span[normalize-space()='«']"));
	        n5.click();
	        Thread.sleep(4000);
	       /* WebElement n6=driver.findElement(By.xpath("//span[normalize-space()='«']"));
	        n6.click();
	        Thread.sleep(4000);*/
	        WebElement slip=driver.findElement(By.xpath("//h5[normalize-space()='Slip Joint Pliers']"));
	        slip.click();
	        Thread.sleep(4000);
	        driver.navigate().back();
	        JavascriptExecutor ob1=(JavascriptExecutor) driver;
			ob1.executeScript("window.scrollBy(0,-5000)");
			Thread.sleep(4000);
	       
	      }
	   @Test(priority = 4)
	   public void categories() throws Exception {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		   WebElement c=driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[2]/a"));
		   Actions o1=new Actions(driver);
			Thread.sleep(2000);
			o1.moveToElement(c).click().perform();
			WebElement c1=driver.findElement(By.xpath("//a[normalize-space()='Hand Tools']"));
			Thread.sleep(4000);
			   Actions o2=new Actions(driver);
				Thread.sleep(2000);
				o2.moveToElement(c1).click().perform();
				WebElement comb=driver.findElement(By.xpath("//h5[normalize-space()='Combination Pliers']"));
				comb.click();
				Thread.sleep(2000);
				WebElement fav=driver.findElement(By.xpath("//button[@id='btn-add-to-favorites']"));
				fav.click();
				Thread.sleep(2000);
				WebElement increase=driver.findElement(By.xpath("//button[@id='btn-increase-quantity']//fa-icon[@class='ng-fa-icon']//*[name()='svg']//*[name()='path' and contains(@fill,'currentCol')]"));
				increase.click();
				Thread.sleep(2000);
				WebElement cart=driver.findElement(By.xpath("//button[@id='btn-add-to-cart']"));
		        cart.click();
		        Thread.sleep(8000);
		      //  driver.navigate().back();
	   }
	   @Test(priority = 5)
	   public void shoppingcart() throws Exception {
		   JavascriptExecutor js= (JavascriptExecutor)driver;
		   WebElement carticon=driver.findElement(By.xpath("//span[@id='lblCartCount']"));
		   js.executeScript("arguments[0].click;", carticon);
		   Thread.sleep(2000);
		   carticon.click();
	   }
	   @Test(priority = 6)
	   public void shipping() throws Exception {
		   WebElement sp1=driver.findElement(By.xpath("//div[@class='ng-star-inserted']//button[@type='button'][normalize-space()='Proceed to checkout']"));
		   sp1.click();
		   WebElement sp2=driver.findElement(By.xpath("//div[@class='col-md-6 offset-md-3 login-form-1']//div[@class='float-end ng-star-inserted']//button[@type='button'][normalize-space()='Proceed to checkout']"));
		   sp2.click();
		   WebElement sp3=driver.findElement(By.xpath("//div[@class='float-end']//button[@type='button'][normalize-space()='Proceed to checkout']"));
		   sp3.click();
		   WebElement pay=driver.findElement(By.xpath("//select[@id='payment-method']"));
		   Select pay1=new Select(pay);
		   pay1.selectByContainsVisibleText("Cash on Delivery");
		   WebElement confirm=driver.findElement(By.xpath("//div[@class='col-md-6 offset-md-3 login-form-1 ng-star-inserted']//div[@class='float-end']"));
		   confirm.click();
		   Thread.sleep(1000);
		 
		   JavascriptExecutor js= (JavascriptExecutor)driver;
		   WebElement carticon1=driver.findElement(By.xpath("//button[normalize-space()='Confirm']"));
		   Thread.sleep(2000);
		   carticon1.click();
		 
		   }
       @Test(priority = 7)
	   public void contact() throws Exception {
    	   JavascriptExecutor js= (JavascriptExecutor)driver;
		   WebElement carticon=driver.findElement(By.xpath("//span[@id='lblCartCount']"));
		   js.executeScript("arguments[0].click;", carticon);
		   Thread.sleep(2000);
		   carticon.click();
		   WebElement cont=driver.findElement(By.linkText("Contact"));
		   cont.click();
		   WebElement cdrop=driver.findElement(By.xpath("//*[@id=\"subject\"]"));
		   Select pro=new Select(cdrop);
		   pro.selectByContainsVisibleText("Warranty");
		   driver.findElement(By.xpath("//textarea[@id='message']")).sendKeys("The product is still under its warranty period, meaning it is eligible for free repair, replacement, or service as per the warranty terms. ");
		   Thread.sleep(3000);
		   WebElement file1=driver.findElement(By.id("attachment"));
			String vac="C:\\Users\\kschi\\OneDrive\\Desktop\\file\\demo.txt";
			file1.sendKeys(vac);
			JavascriptExecutor ob=(JavascriptExecutor) driver;
		    ob.executeScript("window.scrollBy(0,1000)");
			WebElement send=driver.findElement(By.xpath("/html[1]/body[1]/app-root[1]/div[1]/app-contact[1]/div[1]/div[1]/div[1]/form[1]/div[1]/div[2]/div[4]/input[1]"));
		   Thread.sleep(3000);
		   send.click();
		   Thread.sleep(3000);
		   WebElement lan=driver.findElement(By.xpath("//button[@id='language']"));
		   lan.click();
		   Thread.sleep(4000);
		   WebElement es=driver.findElement(By.xpath("//a[normalize-space()='ES']"));
		   es.click();
		   Thread.sleep(4000);
		   WebElement lan1=driver.findElement(By.xpath("//button[@id='language']"));
		   lan1.click();
		   Thread.sleep(4000);
		   WebElement en=driver.findElement(By.xpath("//a[normalize-space()='EN']"));
		   en.click();
		   Thread.sleep(4000);
		   
		   
		    }
	   @Test(priority = 8)
	   public void profile() throws Exception {
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		   WebElement minn=driver.findElement(By.xpath("//*[@id=\"menu\"]"));
		   minn.click();
		   Thread.sleep(2000);
		   WebElement acc=driver.findElement(By.linkText("My account"));
		   acc.click();
		   Thread.sleep(2000);
		   WebElement ft=driver.findElement(By.xpath("/html/body/app-root/div/app-overview/div/a[1]"));
		   ft.click();
		   Thread.sleep(2000);
		   driver.navigate().back();
		   WebElement invoi=driver.findElement(By.xpath("/html/body/app-root/div/app-overview/div/a[3]"));
		   invoi.click();
		   Thread.sleep(2000);
		   driver.navigate().back();
		   WebElement mes=driver.findElement(By.xpath("/html/body/app-root/div/app-overview/div/a[4]"));
		   mes.click();
		   Thread.sleep(2000);
		   driver.navigate().back();
		   WebElement pro=driver.findElement(By.xpath("/html/body/app-root/div/app-overview/div/a[2]"));
		   pro.click();
		   Thread.sleep(2000);
		   driver.findElement(By.id("state")).clear();
		   Thread.sleep(2000);
		   driver.findElement(By.id("state")).sendKeys("karnataka");
		   Thread.sleep(2000);
		   WebElement update=driver.findElement(By.xpath("//button[normalize-space()='Update Profile'] "));
		   Thread.sleep(2000);
		   update.click();
		  /* WebElement body = driver.findElement(By.tagName("body"));
           body.sendKeys(Keys.ESCAPE);
		    after your update.click();
		   Actions actions = new Actions(driver);
		   actions.sendKeys(Keys.ESCAPE).perform();*/
		   WebElement minn1=driver.findElement(By.xpath("//*[@id=\"menu\"]"));
		   minn1.click();
		   Thread.sleep(2000);
	   }
	   		@Test(priority = 9)
		   public void signout() throws Exception {
		   WebElement signout1=driver.findElement(By.xpath("/html[1]/body[1]/app-root[1]/app-header[1]/nav[1]/div[1]/div[1]/ul[1]/li[4]/ul[1]/li[7]/a[1]"));
		   signout1.click();
		   Thread.sleep(2000);
		   }
	   @Test(priority = 10)
	   public void close() {
		   driver.close();
		   
	   }
				
				
			
}   
	   
	
        
      
       
       /* JavascriptExecutor ob1=(JavascriptExecutor) driver;
		ob1.executeScript("window.scrollBy(0,-5000)");//executestringscript,varies xaxis 1000,2000
		ob1.executeScript("window.scrollTo(-1000,document.body.scrollHeight)");//fullscroll*/
	
		

		
		
		
		
		
	
		
	
	
	


