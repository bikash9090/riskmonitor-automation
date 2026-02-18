package cozentus.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.riskmonitor.base.TestBase;

import conzentus.riskmonitor.pages.ActiveEventsPage;
import conzentus.riskmonitor.pages.HomePage;

public class ActiveEventsPageTest extends TestBase {

	HomePage hpage;
	ActiveEventsPage activeEventsPage;

	@BeforeMethod
	public void setUp() {
		setUpDriver();
		hpage = new HomePage(driver);
	}

	@Test
	public void testNavigateToActiveEvents() {
		activeEventsPage = hpage.navigateToActiveEvents();

	}

	@Test
	public void validateRiskCountsOfEachEventsOnActiveEventsPage() throws InterruptedException {

		activeEventsPage = hpage.navigateToActiveEvents();
		activeEventsPage.clickOnEvent("PC26000099");

	}
}
