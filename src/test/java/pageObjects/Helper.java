package pageObjects;

import org.openqa.selenium.Alert;
import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Helper {

	public static WebDriver driver;

	public static void selectByVisibleTextFromDropdown(WebElement wb, String value) {
		Select dropdown = new Select(wb);
		dropdown.selectByVisibleText(value);
	}

	public static void acceptAlert() {
		Alert al = driver.switchTo().alert();
		al.accept();
	}

	

	public static void waitForSec(int seconds) { // 5
		try {
			Thread.sleep(seconds * 1000); // 5*1000=5000
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public String captureScreenshot(String screenshotName, String result) {
		String date = new SimpleDateFormat("yyyy_MM_dd_hh_mm_ss").format(new Date());

		TakesScreenshot ts = (TakesScreenshot) driver;
		File srcFile = ts.getScreenshotAs(OutputType.FILE);

		String destPath = "./screenshots/" + result + "/" + screenshotName + "_" + date + ".png";
		File destFile = new File(destPath);

		try {
			FileUtils.copyFile(srcFile, destFile);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return destPath;
	}

	public static String get_Month() {
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("MMMMMMMMM");
		return formatter.format(date);
	}

	public static long currentTimeStamp() {
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		return timestamp.getTime();
	}

	public static void clickUsingJS(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}

	public static void enterUsingActionClass() {
		Actions obj = new Actions(driver);
		obj.sendKeys(Keys.ENTER).build().perform();
	}

	public static void selectValueFromIndexBasedOnIndex(WebElement wb, int index) {
		Select obj = new Select(wb);
		obj.selectByIndex(index);
	}

	public static void scrollToWebElement(WebElement wb) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", wb);
	}

	public static void enterValueUsingJS(WebElement wb) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", wb);
	}
}