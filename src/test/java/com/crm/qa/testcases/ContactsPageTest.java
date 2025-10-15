package com.crm.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.qa.base.TestBase;
import com.crm.qa.pages.ContactsPage;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import com.crm.qa.util.TestUtil;

public class ContactsPageTest extends TestBase {

	LoginPage loginPage;
	HomePage homePage;
	TestUtil testUtil;
	ContactsPage contactsPage;

	String sheetName = "contacts";

	public ContactsPageTest() {
		super();
	}

	@BeforeMethod
	public void setUp() {
		initialization();
		loginPage = new LoginPage();
		testUtil = new TestUtil();
		contactsPage = new ContactsPage();
		homePage = loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
		testUtil.switchToFrame();
		contactsPage = homePage.clickOnContactsLink();
	}

	@Test(priority = 1)
	public void verifyContactsPageLabel() {
		boolean label = contactsPage.verifyContactsLabel();
		Assert.assertTrue(label, "Contacts label is missing from the page");
	}

	@Test(priority = 2)
	public void selectSingleContactsTest() {
		contactsPage.selectContactsByName("Anguri Tiwari");
	}

	@Test(priority = 3)
	public void selectMultipleContactsTest() throws InterruptedException {
//		driver.findElement(By.xpath("//tbody/tr[25]/td[1]/div[1][1]/a[1]")).click();
		contactsPage.selectContactsByName("Anguri Tiwari");
		contactsPage.selectContactsByName("David Mishra");
		contactsPage.selectContactsByName("Tom Peter");
//		Thread.sleep(3000);
	}

	@DataProvider
	public Object[][] getCRMTestData() {
		Object[][] data = TestUtil.getTestData(sheetName);
		return data;
	}

	@Test(priority = 4, dataProvider = "getCRMTestData", enabled = false)
	public void validateCreateNewContact(String title, String firstName, String lastName, String companyName)
			throws InterruptedException {
		homePage.clickOnNewContactLink();
		/*
		 * String title = prop.getProperty("title"); String firstName =
		 * prop.getProperty("fName"); String lastName = prop.getProperty("lName");
		 * String companyName = prop.getProperty("cName");
		 * contactsPage.createNewContact(title, firstName, lastName, companyName);
		 */
		contactsPage.createNewContact(title, firstName, lastName, companyName);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
