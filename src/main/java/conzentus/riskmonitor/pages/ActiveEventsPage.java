package conzentus.riskmonitor.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.riskmonitor.base.PageBase;

public class ActiveEventsPage extends PageBase {

	@FindBy(id = "pn_id_5950_tab_0")
	WebElement allEventsTab;

	@FindBy(id = "pn_id_5950_tab_1")
	WebElement eventsWathlistTab;

	@FindBy(css = "span.p-paginator-current")
	WebElement paginationInfo;
	
	@FindBy(id = "spinner")
    WebElement pageSpinner;

	// This locator is for all the events present in the active events page.
	@FindBy(xpath = "//span[@class=\"bdp-link ellipsisText\"]")
	List<WebElement> eventNamesList;

	public ActiveEventsPage(WebDriver driver) {

		super(driver);
		PageFactory.initElements(driver, this);
	}

	public void clickOnEvent(String eventName) throws InterruptedException {
		waitForLoaderAndData(pageSpinner, eventNamesList);
		for (WebElement event : eventNamesList) {
	        System.out.println(event.getText());

	        if (event.getText().trim().equalsIgnoreCase(eventName)) {
	            waitAndclickOn(event);
	            return;
	        }
	    }
		 throw new RuntimeException("Event not found : " + eventName);
	}

}
