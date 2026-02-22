package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager; // Import LogManager
import org.apache.logging.log4j.Logger;     // Import Logger
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

	public static WebDriver driver;
	public Properties p;
	public Logger logger; // Logger variable declare kiya

	@BeforeMethod
	public void setup() throws IOException {
		
		// Loading properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		
		// Loading Logger
		logger = LogManager.getLogger(this.getClass()); // Logger Initialize kiya

		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(p.getProperty("url1"));
		
		logger.info("Browser launched and URL opened."); // Example Log
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
		logger.info("Browser closed."); // Example Log
	}
	
	
	// Screenshot Capture Method
		public String captureScreen(String tname) throws IOException {

			String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
			
			// Screenshot lena
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			
			// Target file path (Screenshots folder me save hoga)
			String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
			File target = new File(targetFilePath);
			
			// File ko copy karna
			FileUtils.copyFile(source, target);
			
			return targetFilePath; // Path return karega taaki Report me attach ho sake
		}
	}

	