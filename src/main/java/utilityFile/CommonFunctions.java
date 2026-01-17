package utilityFile;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import core.StepBaseClass;

public class CommonFunctions extends StepBaseClass{
	WebDriverWait wait;

	/* This function is used to click on Web Element
	 * Return type: void
	 * Parameters: User has to send the Web element & Explicit wait in sec.
	 */
	public void clickOnWebElement(WebElement element, long waitTimeInSeconds) {
		try {
			wait = new WebDriverWait(driver, Duration.ofSeconds(waitTimeInSeconds));
			WebElement elements = null;
			elements = wait.until(ExpectedConditions.elementToBeClickable(element));
			elements.click();
		} catch (Exception e) {
			System.out.println("Element not clickable with time: " + e.toString() );
		}
		
	}

	/* This function is used to send keys in text box
	 * Return type: void
	 * Parameters:[2]- User has to send the Web element & text as a string.
	 */
	public void sendKeysWebElement(WebElement element, String text) {
		try {
			clickOnWebElement(element, 5);
			element.clear();
			element.sendKeys(text);
		} catch (Exception e) {
			System.out.println("Failed to send keys in textbox: " +e.toString());
		}

	}



}
