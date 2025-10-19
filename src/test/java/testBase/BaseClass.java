package testBase;

import java.io.File;

import java.nio.file.StandardCopyOption;
import java.io.FileReader;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public Properties p;
	public static WebDriver driver;
	public Logger logger= LogManager.getLogger(BaseClass.class);
	
	
	@BeforeClass(groups= {"Sanity","Regression", "Master"})
	@Parameters({"browser","os"})
	public void Setup(String br, String os) throws IOException
	{	
		//Loading Properties File
		FileReader file =new FileReader(".\\src\\test\\resources\\config.properties");
		p=new Properties();
		p.load(file);
		
		logger=LogManager.getLogger(this.getClass());
		
		//RemoteSetup
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			String huburl="http://localhost:4444/wd/hub";
			
			DesiredCapabilities cap=new DesiredCapabilities();
			//os
			if (os.equalsIgnoreCase("Windows"))
			{
				cap.setPlatform(Platform.WIN11);
			}
			else if (os.equalsIgnoreCase("Mac"))
			{
				cap.setPlatform(Platform.MAC);
			}
			else if (os.equalsIgnoreCase("Linux"))
			{
				cap.setPlatform(Platform.LINUX);
			}
			else
			{
				System.out.println("No Matching OS");
				return;
			}
			//browser
		switch(br.toLowerCase())	
		{
		case "chrome":cap.setBrowserName("chrome");;break;
		case "firefox":cap.setBrowserName("Firefox");break;
		case "edge":cap.setBrowserName("MicrosoftEdge");break;
		default: System.out.println("InvalidBRowserName");return;
		}
		
		/*ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-dev-shm-usage"); // prevent tab crash
		options.addArguments("--no-sandbox");
		*/
		//driver = new RemoteWebDriver(new URL("http://selenium-hub:4444/wd/hub"), options);
		driver=new RemoteWebDriver(new URL(huburl),cap);
		
		
		}
		
		
		//LocalSetup
		else if (p.getProperty("execution_env").equalsIgnoreCase("local"))
				{		
		switch(br.toLowerCase())
		{
		case "chrome":driver=new ChromeDriver();break;
		
		case "firefox":driver=new FirefoxDriver();break;
		default: System.out.println("InvalidBRowserName");return;
		}
				}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		
		
	}
	
	@AfterClass(groups= {"Sanity","Regression", "Master"})
	public void TearDown() throws InterruptedException
	{	
		Thread.sleep(1000);
		driver.quit();
	}
	
	
	public String RandomeStringData()
	{
		String StringData=RandomStringUtils.randomAlphabetic(5);
		return StringData;
	}
	
	public String RandomeNumericData()
	{
		String NumericData=RandomStringUtils.randomNumeric(10);
		return NumericData;
	}
	
	public String RadnomeAplhaNumeric()
	{
		String StringData=RandomStringUtils.randomAlphabetic(3);
		String NumericData=RandomStringUtils.randomNumeric(3);
		String AlphaNumeric=StringData+NumericData;
		return AlphaNumeric;
	}
	
	public String captureScreen(String tname)
	{
		String timeStampt= new SimpleDateFormat("yyyMMddhhmmss").format(new Date());
		TakesScreenshot takesScreenshot=(TakesScreenshot)driver;
		File sourcefile= takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tname+"_"+timeStampt+".png";
		File targetFile=new File(targetFilePath);
		
		 try {
		        Files.createDirectories(targetFile.getParentFile().toPath());
		        Files.copy(sourcefile.toPath(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
		    } catch (IOException e) {
		        e.printStackTrace();
		    }
		
		return targetFilePath;
		
	}
	
	
}
