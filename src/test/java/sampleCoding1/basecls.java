package sampleCoding1;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class basecls  {

	public static WebDriver driver;

	public static void openchrome() {
		driver = new ChromeDriver();
	}

	public static void openedge() {
		driver = new EdgeDriver();
	}

	public static void openfirefox() {
		driver = new FirefoxDriver();
	}

	public static void maximize() {
		driver.manage().window().maximize();
	}

	public static void implicitlyWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public static void url(String value) {
		driver.get(value);
	}

	public static String currentUrl() {
		return driver.getCurrentUrl();
	}

	public static String  getTitle() {
		return  driver.getTitle();
	}

	public static void closee() {
		driver.close();
	}

	public static void quitt() {
		driver.quit();
	}

	public static void getTextt(WebElement ref) {
		String text = ref.getText();
		System.out.println(text);
	}

	public static void getAttrib(WebElement ref, String attributename) {
		String val = ref.getAttribute(attributename);
		System.out.println(val);
	}

	public static void input(WebElement ref, String value) {
		ref.sendKeys(value);
	}

	public static void clik(WebElement ref) {
		ref.click();
	}

	public static void jsinput(WebElement ref, String value) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','" + value + "');", ref);
	}

	public static void jsClick(WebElement ref) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", ref);
	}

	public static void moveTOElement(WebElement ref) {

		Actions action = new Actions(driver);
		action.moveToElement(ref).perform();
		;
	}

	public static void doubleClik(WebElement ref) {

		Actions action = new Actions(driver);
		action.doubleClick(ref).perform();
		;
	}

	public static void keyUp(Keys key) {
		Actions action = new Actions(driver);
		action.keyUp(key).perform();
	}

	public static void keyDown(Keys key) {
		Actions action = new Actions(driver);
		action.keyDown(key).perform();
	}

	public static void dragAndDrop(WebElement source, WebElement target) {
		Actions action = new Actions(driver);
		action.dragAndDrop(source, target).perform();
	}

	public static void contextClk(WebElement ref) {
		Actions action = new Actions(driver);
		action.contextClick(ref).perform();
		;
	}

	public static void screenShot(String value) throws IOException {
		TakesScreenshot shot = (TakesScreenshot) driver;
		File source = shot.getScreenshotAs(OutputType.FILE);

		File destination = new File("C:\\Screenshots\\" + value + ".png");

		FileUtils.copyFile(source, destination);
	}

	public static void robotKeyPress(int key) throws AWTException {
		Robot robot = new Robot();
		robot.keyPress(key);
		robot.keyRelease(key);
	}

	public static void frameByIndex(int index) {
		driver.switchTo().frame(index);
	}

	public static void frameByName(String name) {
		driver.switchTo().frame(name);
	}

	public static void frameByElement(WebElement element) {
		driver.switchTo().frame(element);
	}

	public static void SelectIndx(WebElement ref, int index) {
		Select select = new Select(ref);
		select.selectByIndex(index);
	}

	public static void SelectVisiblText(WebElement ref, String value) {
		Select select = new Select(ref);
		select.selectByVisibleText(value);
	}

	public static void SelectByValu(WebElement ref, String value) {
		Select select = new Select(ref);
		select.selectByValue(value);
	}

	public static boolean checkMultiple(WebElement element) {
		Select s = new Select(element);
		return s.isMultiple();
	}

	public static void getOptions(WebElement element) {

		Select s = new Select(element);

		List<WebElement> options = s.getOptions();

		for (WebElement option : options) {
			System.out.println(option.getText());
		}
	}

	public static void getAllOptions(WebElement ref) {

		Select s = new Select(ref);

		List<WebElement> list = s.getAllSelectedOptions();

		for (WebElement e : list) {
			System.out.println(e.getText());
		}
	}

	public static void deSelect(WebElement ref) {
		Select s = new Select(ref);
		s.deselectAll();

	}

	public static void deSelectByIndex(WebElement ref, int index) {
		Select s = new Select(ref);
		s.deselectByIndex(index);
	}

	public static void deSlectByVisibleText(WebElement ref, String value) {
		Select s = new Select(ref);
	}

	public static void deSlectByValue(WebElement ref, String value) {
		Select s = new Select(ref);
		s.deselectByValue(value);
	}

	public static void acceptAlert() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.alertIsPresent());

		driver.switchTo().alert().accept();
	}

	public static void waitForAlert() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.alertIsPresent());

	}

	public static void dismissAlert() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.alertIsPresent());

		driver.switchTo().alert().dismiss();
	}

	public static void printAlertText() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.alertIsPresent());

		String text = driver.switchTo().alert().getText();

		System.out.println("Alert Text: " + text);
	}

	public static void sendTextToAlert(String value) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.alertIsPresent());

		driver.switchTo().alert().sendKeys(value);

		driver.switchTo().alert().accept();
	}

	public static void waitUntilSelected(WebElement ref) { // --------------------->wait untill elemnt select

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		wait.until(ExpectedConditions.elementSelectionStateToBe(ref, true));
	}

	// Generic WebDriverWait method
	public static WebDriverWait getWait(int seconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(seconds));
	}

	// 1️⃣ Wait until element is visible
	public static void waitForVisibility(WebElement element, int seconds) {
		getWait(10).until(ExpectedConditions.visibilityOf(element));
	}
  //waitForClickable(s.getWindow2(), 10);  window slow
	// 2️⃣ Wait until element is clickable
	public static void waitForClickable(WebElement element, int seconds) {
		getWait(seconds).until(ExpectedConditions.elementToBeClickable(element));
	}

	// 3️⃣ Wait until element is present in DOM by locator
	public static void waitForPresence(By locator, int seconds) {
		getWait(seconds).until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	// 4️⃣ Wait for alert to appear
	public static void waitForAlert(int seconds) {
		getWait(seconds).until(ExpectedConditions.alertIsPresent());
	}

	// 5️⃣ Wait until page title matches
	public static void waitForTitle(String title, int seconds) {
		getWait(seconds).until(ExpectedConditions.titleIs(title));
	}

	// 6️⃣ Wait until page title contains text
	public static void waitForTitleContains(String text, int seconds) {
		getWait(seconds).until(ExpectedConditions.titleContains(text));
	}

	// 7️⃣ Wait until checkbox/radio is selected or not
	public static void waitForSelectionState(WebElement element, boolean selected, int seconds) {
		getWait(seconds).until(ExpectedConditions.elementSelectionStateToBe(element, selected));
	}

	// 8️⃣ Wait until element contains text
	public static void waitForText(WebElement element, String text, int seconds) {
		getWait(seconds).until(ExpectedConditions.textToBePresentInElement(element, text));
	}

	// 9️⃣ Wait until frame is available and switch to it
	public static void waitForFrame(WebElement element, int seconds) {
		getWait(seconds).until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
	}

	public static void waitForFrame(String nameOrId, int seconds) {
		getWait(seconds).until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(nameOrId));
	}

	public static void waitForFrame(int index, int seconds) {
		getWait(seconds).until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(index));
	}

	public static WebElement fluentWait(By locator, int timeout, int pollingTime) {

		Wait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(timeout)) // total wait time
				.pollingEvery(Duration.ofSeconds(pollingTime)) // polling interval
				.ignoring(NoSuchElementException.class); // ignore exception

		return wait.until(d -> d.findElement(locator));
	}

	public static String readData(String value, int row, int col, String sheet) throws Exception {

		// File("C:\\Users\\amar4\\eclipse-workspace\\2ndins\\excel\\2ndbook.xlsx");
		File f = new File(value);
		FileInputStream read = new FileInputStream(f);

		Workbook access = new XSSFWorkbook(read);

		Sheet sh1 = access.getSheet(sheet);

		Row r = sh1.getRow(row); // --> String username= readData(
									// "C:\\Users\\amar4\\eclipse-workspace\\2ndins\\excel\\DATA1.xlsx",0,1,"sheet1");

		Cell c = r.getCell(col); // ---> System.out.println(data);
		DataFormatter df = new DataFormatter(); // ---> driver.findElement(By.id("username")).sendKeys(username);
		String value1 = df.formatCellValue(c);

		access.close();
		return value1;
	}

	public static String readData(String filePath, String sheetName, int rowIndex, int cellIndex) throws IOException {// 2nd
																														// way
																														// to
																														// get
																														// input
																														// from
																														// excel
																														// sheet.

		File f = new File(filePath);
		FileInputStream fil = new FileInputStream(f);
		Workbook work = new XSSFWorkbook(fil);

		Sheet sheet = work.getSheet(sheetName); // String filePath = "C:\\Users\\Admin\\Desktop\\Book1.xlsx";

		Row row = sheet.getRow(rowIndex); // String sheetName = "Sheet1";
		Cell cell = row.getCell(cellIndex); // String data = readData(filePath, sheetName, 1, 0);

		String value = ""; // System.out.println("Value is: " + data);

		if (cell.getCellType() == CellType.STRING) { // driver.findElement(By.id("username")).sendKeys(data);

			value = cell.getStringCellValue();

		} else if (DateUtil.isCellDateFormatted(cell)) {

			Date date = cell.getDateCellValue();
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			value = sdf.format(date);

		} else if (cell.getCellType() == CellType.NUMERIC) {

			double d = cell.getNumericCellValue();
			long l = (long) d;
			value = String.valueOf(l);
		}

		work.close();
		fil.close();

		return value;
	}
	// working fine
	public static void parentWin() {

		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		for(String all : child) {
			if(all!= parent) {
				driver.switchTo().window(all);
			}
		}		
	}
// working fine
	public static void swithcWindow(int index) {
		 Set<String> windowHandles = driver.getWindowHandles(); //driver.findElement(By.id("windowButton")).click();
		 ArrayList<String> arrayList = new ArrayList<String>();// Thread.sleep(2000);
		arrayList.addAll(windowHandles);                       //  switchWindow(1);
		String windowId = arrayList.get(index);
	driver.switchTo().window(windowId);
	

	}

	
	

}
