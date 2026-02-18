package conzentus.riskmonitor.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.riskmonitor.base.PageBase;

public class RiskOverviewPage extends PageBase {
	
	@FindBy(xpath = "//span[contains(text(),'Event ID: ')]")
	WebElement eventIdText;
	
	public RiskOverviewPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

}
