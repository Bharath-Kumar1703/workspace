package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class BaseClass {
    public static WebDriver driver;
    public Logger logger;
    public Properties P;

    @BeforeClass(groups= {"sanity","smoke","regression","master"})
    @Parameters({"OS","browser"})
    public void setup(String os,String br) throws IOException 
    {
    	//loading config.property files
    	FileReader file= new FileReader("./src//test//resources//config.properties");
    	P=new Properties();
    	P.load(file);
    	
    	logger=LogManager.getLogger(this.getClass());
    	
    	switch(br.toLowerCase())
    	{
	      case "chrome":ChromeOptions options = new ChromeOptions();
	      options.addArguments("--disable-save-password-bubble");
	      options.addArguments("--disable-password-manager");
	      driver=new ChromeDriver(options);
	      break;
	      case "edge":driver= new EdgeDriver();
	      break;
	      case "firefox": driver= new FirefoxDriver();
	      break;
	      default: System.out.println("Invaid Browser Name:");
	      return;
	     }   
	        driver.manage().deleteAllCookies();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        driver.get(P.getProperty("appUrl"));
	    }

    @AfterClass(groups= {"sanity","smoke","regression","master"})
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
    @SuppressWarnings("deprecation")
	public String randomstring() {
        return RandomStringUtils.randomAlphabetic(10);
    }
    @SuppressWarnings("deprecation")
	public String randomstringfname() {
        return RandomStringUtils.randomAlphabetic(5);
    }
    @SuppressWarnings("deprecation")
	public String randomstringlname() {
        return RandomStringUtils.randomAlphabetic(5);
    }
    @SuppressWarnings("deprecation")
	public String randomstringpwd() 
    {
        String pass= RandomStringUtils.randomAlphabetic(3);
        String word= RandomStringUtils.randomNumeric(3);
        return pass+word;
    }
    public static String captureScreen(String tname) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String destination = System.getProperty("user.dir") + "\\screenshots\\" + tname + ".png";
        File finalDestination = new File(destination);
        FileUtils.copyFile(source, finalDestination);
        return destination;
    }
    @FindBy(xpath=("//img[@alt='Bagisto']"))WebElement Home;
    
    public void NavigatetoHome()
    {
    	Home.click();
    }
}
