package Pages;

import java.time.DateTimeException;
import java.time.Duration;
import java.time.Month;
import java.time.YearMonth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseDriver;

public class DatePickerPage extends BaseDriver {
	int day = 31;
	int month = 2;
	int year = 2023;
	String monthWord = Month.of(month).name().substring(0, 1).toUpperCase() + Month.of(month).name().substring(1).toLowerCase();
	private final By dateInputBox = By.xpath("//*[@id=\"basicDate\"]");
	private final By completeBox = By.xpath("//div[contains(@class,'flatpickr-calendar') and contains(@class,'open')]");
	private final By yearBox = By.xpath("//input[contains(@class,'cur-year')]");
	private final By monthBox =  By.xpath("//span[contains(@class, 'cur-month')]");
	private final By yearArrowUp = By.xpath("//span[contains(@class, 'arrowUp')]");
	private final By yearArrowDown = By.xpath("//span[contains(@class, 'arrowDown')]");
	private final By monthArrowBack = By .xpath("//span[contains(@class, 'flatpickr-prev-month')]");
	private final By monthArrowForward = By.xpath("//span[contains(@class, 'flatpickr-next-month')]");
	private final By date = By.xpath("//span[contains(@class,'flatpickr-day') and @aria-label='" + monthWord + " " + Integer.toString(day) + ", " + Integer.toString(year) + "']");	
	
	private void selectInputBox() {
		WebElement dateInputTextBox =  wait.until(ExpectedConditions.elementToBeClickable(dateInputBox));
		dateInputTextBox.click();
	}
	
	private void checkCalendar() {
		WebElement calendar = wait.until(ExpectedConditions.visibilityOfElementLocated(completeBox));
	}
	
	private void selectYear() {
		WebElement yearBoxOutput =  wait.until(ExpectedConditions.elementToBeClickable(yearBox));
		String getYearString = yearBoxOutput.getAttribute("value");
		int getYear = Integer.parseInt(getYearString); 
		action.moveToElement(yearBoxOutput).perform();
		if(Math.abs(getYear-year)<11) {
			if(year>getYear) {
				for (int i=0;i<Math.abs(getYear-year);i++) {
					wait.until(ExpectedConditions.elementToBeClickable(yearArrowUp)).click();
				}
			}else {
				for (int i=0;i<Math.abs(getYear-year);i++) {
					wait.until(ExpectedConditions.elementToBeClickable(yearArrowDown)).click();
				}
			}
		}else {
			yearBoxOutput.click();
			yearBoxOutput.sendKeys(Integer.toString(year));
		}
	}
	
	private void selectMonth() {
		WebElement monthBoxElement = wait.until(ExpectedConditions.visibilityOfElementLocated(monthBox));
		String getMonth = monthBoxElement.getText().trim();
		int monthNumber = Month.valueOf(getMonth.toUpperCase()).getValue();
		int diffMonth =  Math.abs(monthNumber-month);
		if(month>monthNumber) {
			for (int i=0;i<diffMonth;i++) {
				wait.until(ExpectedConditions.elementToBeClickable(monthArrowForward)).click();
			}
		}else {
			for (int i=0;i<diffMonth;i++) {
				wait.until(ExpectedConditions.elementToBeClickable(monthArrowBack)).click();
			}
		}
	}
	
	private void selectDate() {
		wait.until(ExpectedConditions.elementToBeClickable(date)).click();
	}
	
	private boolean checkDate() {
		YearMonth ym = YearMonth.of(year, month);
	    return day >= 1 && day <= ym.lengthOfMonth();
	}
	
	@Test
	public void datePicking() {
		Assert.assertTrue(checkDate(), "Invalid Date");
		selectInputBox();
		checkCalendar();
		selectYear();
		selectMonth();
		selectDate();
	}
}
