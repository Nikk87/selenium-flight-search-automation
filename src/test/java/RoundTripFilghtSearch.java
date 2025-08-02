import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;

public class RoundTripFilghtSearch {
  public static void main( String[]args)throws InterruptedException, IOException{
	   System.setProperty("Webdriver.chrome.driver","chromedriver.exe");
	   
	   WebDriver driver= new ChromeDriver();
	   driver.manage().window().maximize();
	   
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   
	   
	   driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	   String title= driver.getTitle();
	   if(title.contains("Practice Page")) {
		   System.out.println("Title Verified");
	   }
	   
	   WebElement roundTrip= driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1"));
	   roundTrip.click();
	   if(roundTrip.isSelected()) {
		   System.out.println("Round Trip Selected");
	   }
	   
	   driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
	   
	   driver.findElement(By.xpath("//a[@value='DEl']")).click();
	    
	   Thread.sleep(1000);
	   driver.findElement(By.xpath("//a[@value='BLR'])[2]")).click();
	   
	   driver.findElement(By.cssSelector(".ui-datepicker.group-lasttd[data-handeler='selectDay']:not(.ui-datepicker-unselecteable) a")).click();
	   
	   WebElement seniorCitizen= driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount`"));
	   seniorCitizen.click();
	   if(seniorCitizen.isSelected()) {
		   System.out.println("senior Citizen Checkbox selected");
	   }
	   
	   driver.findElement(By.id("divpaxinfo")).click();
	   Thread.sleep(1000);
	   driver.findElement(By.id("hrefIncAdt")).click();
	   driver.findElement(By.id("hrefIncAdt")).click();
	   
	   driver.findElement(By.id("btnclosepaxoption")).click();
	   
	   String passengerInfo=  driver.findElement(By.id("divpaxinfo")).getText();
	   if(passengerInfo.contains("3 Adult")) {
		   System.out.println("3 Adults selected");
	   }
	   
	   WebElement searchBtn= driver.findElement(By.id("ctl00_mainContent_btn_FindFlights"));
	   
	   wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
	   
	   TakesScreenshot ts= (TakesScreenshot) driver;
	   
	   File srcFile=ts.getScreenshotAs(OutputType.FILE);
	   FileUtils.copyFile(srcFile, new File("flight_search.png"));
	   System.out.println("Scrrrnshot capture");
	   
	   JavascriptExecutor js= (JavascriptExecutor) driver;
	   js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	   System.out.println("Page Scrolled");
	   
	   driver.quit();
  }
}
