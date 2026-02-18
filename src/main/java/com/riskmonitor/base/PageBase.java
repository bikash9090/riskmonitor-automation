package com.riskmonitor.base;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PageBase {
	protected WebDriver driver;
	WebDriverWait wait;

	public PageBase(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofMillis(Constants.WAIT_FOR_MILlI_SECONDS)); // Default wait time of
																								// 10 seconds
	}

	/*---------------------------------------Waits--------------------------------------*/
	/**
	 * Waits until the given element is visible on the page.
	 * 
	 * @param element The WebElement to wait for.
	 */
	protected void waitForElementToBeVisible(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	/**
	 * Waits until the page title matches the given title.
	 * 
	 * @param title The expected page title.
	 * @return true when the title matches.
	 */
	protected boolean waitForPageTitleToBeVisible(String title) {
		wait.until(ExpectedConditions.titleIs(title));
		return true;
	}

	/**
	 * Waits until all elements in the given list are visible on the page.
	 * 
	 * @param element The list of WebElements to wait for.
	 */
	protected void waitForListToBeVisible(List<WebElement> element) {
		wait.until(ExpectedConditions.visibilityOfAllElements(element));
	}

	/*------------------------------------Custom actions-----------------------------------*/
	/**
	 * Clicks on the given WebElement.
	 * 
	 * @param element The WebElement to click.
	 */
	protected void clickOn(WebElement element) {
		scrollIntoView(element);
		element.click();
	}

	/**
	 * Waits for the element to be visible and then clicks on it.
	 * 
	 * @param element The WebElement to click.
	 */
	protected void waitAndclickOn(WebElement element) {
		waitForElementToBeVisible(element);
		element.click();
	}

	/**
	 * Waits for the element to be visible and then enters the given text.
	 * 
	 * @param element The WebElement to send text to.
	 * @param text    The text to enter.
	 */
	protected void waitAndEnterTextTo(WebElement element, String text) {
		waitForElementToBeVisible(element);
		element.sendKeys(text);
	}

	/**
	 * Scrolls the given element into view using JavaScript.
	 * 
	 * @param element The WebElement to scroll into view.
	 */
	protected void scrollIntoView(WebElement element) {
		waitForElementToBeVisible(element);
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
	}

	protected void navigateBack() {
		driver.navigate().back();

	}

	protected void waitUntilPageLoadsFully() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_FOR_PAGE_LOAD));

		// Wait until the document.readyState is 'complete'
		wait.until(
				driver -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
	}

	// New helper: verify element visibility after ensuring the page has fully loaded
	/**
	 * Ensures the page is completely loaded and then checks whether the provided element is visible.
	 * Returns true when the element becomes visible within the given timeout, false otherwise.
	 *
	 * @param element The WebElement to verify visibility for.
	 * @param timeoutSeconds Timeout in seconds to wait for element visibility.
	 * @return true if visible within timeout, false otherwise.
	 */
	protected boolean isElementVisibleAfterPageLoad(WebElement element, int timeoutSeconds) {
		try {
			waitUntilPageLoadsFully();
			new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
					.until(ExpectedConditions.visibilityOf(element));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Overload that uses the default wait configured for this PageBase instance.
	 *
	 * @param element The WebElement to verify visibility for.
	 * @return true if visible within default wait, false otherwise.
	 */
	protected boolean isElementVisibleAfterPageLoad(WebElement element) {
		try {
			waitUntilPageLoadsFully();
			waitForElementToBeVisible(element);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	// New locator-based helpers

	/**
	 * Wait for element located by locator to be clickable and return it.
	 */
	protected org.openqa.selenium.WebElement waitForClickable(By locator, int seconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(seconds))
				.until(ExpectedConditions.elementToBeClickable(locator));
	}

	/**
	 * Wait for presence of element located by locator and return it.
	 */
	protected org.openqa.selenium.WebElement waitForPresence(By locator, int seconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(seconds))
				.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	
	/**
	 * Waits until Angular/PrimeNG spinner disappears and optionally
	 * waits for data list to be populated.
	 *
	 * @param spinner WebElement representing loading spinner
	 * @param dataList List of WebElements representing loaded data (table rows, items etc.)
	 */
	protected void waitForLoaderAndData(WebElement spinner, List<WebElement> dataList) {

	    try {
	        // Wait for spinner to disappear
	        wait.until(ExpectedConditions.invisibilityOf(spinner));
	    } catch (Exception ignored) {
	        // Spinner might not appear every time
	    }

	    // Wait until data list has elements
	    wait.until(driver -> dataList.size() > 0);

	    // Wait until data is visible
	    wait.until(ExpectedConditions.visibilityOfAllElements(dataList));
	}

	
	

	/**
	 * Returns true if element located by locator is present within the timeout (in seconds).
	 */
	protected boolean isElementPresent(By locator, int seconds) {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(seconds))
					.until(ExpectedConditions.presenceOfElementLocated(locator));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Returns true if element located by locator is visible within the timeout (in seconds).
	 */
	protected boolean isElementVisible(By locator, int seconds) {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(seconds))
					.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

}