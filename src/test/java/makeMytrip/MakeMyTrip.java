package makeMytrip;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/*
 * makemytrip
 * enter to - handle auto suggestions
 * enter from - handle auto suggestions
 * handle date
 * 
 */

public class MakeMyTrip {
	

	public static void main(String[] args) throws InterruptedException {
		
		Scanner sc = new Scanner(System.in);
		
		WebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		driver.manage().window().maximize();

		driver.get("https://www.makemytrip.com/flights/");
		Thread.sleep(5000);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

//		wait till the cross-icon is fully visible
		WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-cy='closeModal']")));
		closeBtn.click();
		
		driver.findElement(By.tagName("body")).click();
		
		
//		---------------------------- From section ----------------------------
		
// 		Wait until the "From" city label is clickable and click it
		WebElement fromLabel = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@for='fromCity']")));
		fromLabel.click();
		
// 		Wait until the "From" input field becomes interactable
// 		Then enter the city name to trigger auto-suggestions
		WebElement fromInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='From']")));
		fromInput.sendKeys("Hyderabad");
		
//		wait till all the auto-suggestion options are loaded properly
		List<WebElement> fromList = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//ul[@class='react-autosuggest__suggestions-list']//li//div[@class='revampedSearchSuggestionMain' or @class='revampedGroupDataItem']"),10));
		
		WebElement option = wait.until(ExpectedConditions.elementToBeClickable(fromList.get(5)));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", option);
		option.click();
		
		Thread.sleep(3000);
		
		
//		------------------------------------- To section ------------------------------------
		
//		Wait until the "TO" city label is clickable and click it
		By toCityLabelLocator = By.xpath("//label[@for='toCity']");
		WebElement toCityLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityLabelLocator));
		toCityLabel.click();
		
// 		Wait until the "TO" input field becomes interactable
// 		Then enter the city name to trigger auto-suggestions
		By toCityInputTextBoxLocator = By.xpath("//input[@placeholder='To']");
		WebElement toInput = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityInputTextBoxLocator));
		toInput.sendKeys("Bengaluru");
		
//		wait for auto-suggestion to get properly loaded
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@class='react-autosuggest__suggestions-list']//li//div[@class='revampedSearchSuggestionMain' or @class='revampedGroupDataItem']")));
		
//		fetch full suggestion list after loaded properly
		List<WebElement> toList = driver.findElements(By.xpath("//ul[contains(@class,'suggestions-list')]//li"));

		
//		select the option
//		WebElement selected = toList.get(toOption - 1);		
		WebElement selected = wait.until(ExpectedConditions.elementToBeClickable(toList.get(4)));

		js.executeScript("arguments[0].scrollIntoView(true);", selected);
		
		selected.click();
		
		Thread.sleep(3000);
		
		
//		------------- Departure Time ------------------
//		System.out.println("Enter Your Departure Time in (DD-MM-YYYY) : ");
//		String[] departureTime = sc.next().split("-");
		String[] departureTime = "2-June-2026".split("-");
		String departureYear = departureTime[2];
		String departureMonth = departureTime[1];
		String departureDate = departureTime[0];
		
		System.out.println(departureYear + " " +  departureMonth + " " + departureDate);
		
//		select the month and year
		selectMonthAndYear(wait, action, departureMonth, departureYear);
		
//		select the date
		selectDate(driver, departureDate);
		
		
//		----------- Return time ---------------
		WebElement returnTimeModal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@data-cy='returnDefaultText']")));
		returnTimeModal.click();
		
//		System.out.println("Enter Your Return Time in (DD-MM-YYYY) : ");
//		String[] returnTime = sc.next().split("-");
		String[] returnTime = "10-August-2026".split("-");
		String returnYear = returnTime[2];
		String returnMonth = returnTime[1];
		String returnDate = returnTime[0];

//		select return month and year
		selectMonthAndYear(wait, action, returnMonth, returnYear);
		
//		select return date
		selectDate(driver, returnDate);
		
//		click on search button
//		WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text() = 'Search']")));
//		searchBtn.click();
	}
	
	
	public static void selectMonthAndYear(WebDriverWait wait, Actions action, String month, String year) {
		while(true) {
			WebElement daypickerCaption = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(By.className("DayPicker-Caption")));
					
			System.out.println(daypickerCaption.getText());
			String[] splitData = daypickerCaption.getText().replaceAll("([a-zA-Z]+)(\\d+)", "$1 $2").split(" ");
			String currentMonth = splitData[0];
			String currentYear = splitData[1];
					
			if(currentMonth.equals(month) && currentYear.equals(year)) {
				break;
			}
					
			WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@aria-label='Next Month']")));
			action.moveToElement(nextBtn).click().perform();
					
		}
			
	}
	
	public static void selectDate(WebDriver driver, String date) {
		List<WebElement> allDates = driver.findElements(By.xpath("(//div[@class='DayPicker-Body'])[1]//preceding-sibling::p"));
		
		for(WebElement dt : allDates) {
			
			if(dt.getText().equals(date)) {
				dt.click();
				break;
			}
		}
	}

}




































