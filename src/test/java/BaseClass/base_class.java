package BaseClass;

import java.time.Duration;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class base_class {
public static WebDriver driver;
public  ResourceBundle rb; 					//to call data from one file to another
public Logger log;
@BeforeSuite
public  void openapplication() {
      driver=new ChromeDriver();
      driver.get("https://adactinhotelapp.com/index.php");
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      rb = ResourceBundle.getBundle("data");
      log = Logger.getLogger("Adactin");
      PropertyConfigurator.configure("Log4j.properties");
}
@AfterSuite
public void close() {
	driver.close();
}
}
