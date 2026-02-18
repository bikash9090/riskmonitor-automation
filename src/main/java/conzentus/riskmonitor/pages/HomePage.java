package conzentus.riskmonitor.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.riskmonitor.base.PageBase;

public class HomePage extends PageBase {
	
	@FindBy(id="pn_id_25_1_label")
	WebElement eventsListDropdown;
	
	@FindBy(xpath="//span[contains(text(),'Active Events')]")
	WebElement activeEventsOption;
	
	@FindBy(xpath="//span[contains(text(),'Expired Events')]")
	WebElement expiredEventsOption;
	
	@FindBy(xpath="//span[@class=\"p-paginator-current ng-star-inserted\"]")
	WebElement paginationInfo;
	
	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public ActiveEventsPage navigateToActiveEvents() {
		waitAndclickOn(eventsListDropdown);
		waitAndclickOn(activeEventsOption);
		
		if(isElementVisibleAfterPageLoad(paginationInfo)) {
			return new ActiveEventsPage(driver);
		} else {
			System.out.println("Failed to navigate to Active Events page.");
			return null;
		}
		
	}
}
