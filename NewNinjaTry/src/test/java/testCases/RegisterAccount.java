package testCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.RegisterAccountClass;
import testBase.BaseClass;
import utilities.DataProviders;

public class RegisterAccount extends BaseClass {

	RegisterAccountClass rac;

	// ---------------------------- Test Case 1: Mandatory Fields (DDT)
	// -----------------------
	@Test(priority = 1, dataProvider = "RegistrationData", dataProviderClass = DataProviders.class)
	public void reg_MandatoryFields(String fName, String lName, String email, String phn, String pwd) {

		logger.info("**** Starting TC_001_RegisterAccount_MandatoryFields ****");

		try {
			rac = new RegisterAccountClass(driver);

			logger.info("Clicked on Register Link");
			rac.primaryBtn();

			// Email Logic
			String uniqueEmail;
			if (email.contains("@")) {
				String[] parts = email.split("@");
				uniqueEmail = parts[0] + System.currentTimeMillis() + "@" + parts[1];
			} else {
				uniqueEmail = email + System.currentTimeMillis() + "@gmail.com";
			}

			logger.info("Entering mandatory details for user: " + fName);
			rac.mandFields(fName, lName, uniqueEmail, phn, pwd, pwd);

			logger.info("Selecting Privacy Policy");
			rac.agree();

			logger.info("Clicking Continue button");
			rac.Cont();

			String confMsg = rac.acmessage();

			// Validation with Logs
			if (confMsg.equals("Your Account Has Been Created!")) {
				logger.info("Test Passed: Account created successfully.");
				Assert.assertTrue(true);
			} else {
				logger.error("Test Failed: Account creation message mismatch.");
				Assert.fail("Test Failed: Account creation message mismatch.");
			}

		} catch (Exception e) {
			logger.error("Test Failed due to exception: " + e.getMessage());
			Assert.fail("Test Failed due to exception: " + e.getMessage());
		}

		logger.info("**** Finished TC_001_RegisterAccount_MandatoryFields ****");
	}

	// ------------------- Test Case 2: All Fields (DDT) -----------------------
	@Test(priority = 2, dataProvider = "RegistrationData", dataProviderClass = DataProviders.class)
	public void reg_AllFields(String fName, String lName, String email, String phn, String pwd) {

		logger.info("**** Starting TC_002_RegisterAccount_AllFields ****");

		try {
			rac = new RegisterAccountClass(driver);

			logger.info("Clicked on Register Link");
			rac.primaryBtn();

			// Email Logic
			String uniqueEmail;
			if (email.contains("@")) {
				String[] parts = email.split("@");
				uniqueEmail = parts[0] + System.currentTimeMillis() + "@" + parts[1];
			} else {
				uniqueEmail = email + System.currentTimeMillis() + "@gmail.com";
			}

			logger.info("Entering all details for user: " + fName);
			rac.mandFields(fName, lName, uniqueEmail, phn, pwd, pwd);

			logger.info("Selecting Newsletter");
			rac.newsltr();

			logger.info("Selecting Privacy Policy");
			rac.agree();

			logger.info("Clicking Continue button");
			rac.Cont();

			String confMsg = rac.acmessage();

			// Validation with Logs
			if (confMsg.equals("Your Account Has Been Created!.")) {
				logger.info("Test Passed: Account created successfully.");
				Assert.assertTrue(true);
			} else {
				logger.error("Test Failed: Account creation message mismatch.");
				Assert.fail("Test Failed: Account creation message mismatch.");
			}

		} catch (Exception e) {
			logger.error("Test Failed due to exception: " + e.getMessage());
			Assert.fail("Test Failed due to exception: " + e.getMessage());
		}

		logger.info("**** Finished TC_002_RegisterAccount_AllFields ****");
	}

	// --------------- Test Case 3: No Fields (Negative) --------------------------
	@Test(priority = 3)
	public void reg_NoFields() {

		logger.info("**** Starting TC_003_RegisterAccount_NoFields ****");

		try {
			rac = new RegisterAccountClass(driver);

			logger.info("Clicked on Register Link");
			rac.primaryBtn();

			logger.info("Clicking Continue with empty fields");
			rac.Cont();

			// Global Warning Validation
			String privacyWarn = rac.warPrivactPolicy();
			if (privacyWarn.equals("Warning: You must agree to the Privacy Policy!")) {
				logger.info("Privacy Policy warning matched.");
				Assert.assertTrue(true);
			} else {
				logger.error("Privacy Policy warning mismatch.");
				Assert.fail("Privacy Policy warning mismatch.");
			}

			// First Name Warning
			String warFirstName = driver
					.findElement(By.xpath("//div[contains(text(),'First Name must be between 1 and 32 characters!')]"))
					.getText();
			if (warFirstName.equals("First Name must be between 1 and 32 characters!")) {
				logger.info("First Name warning matched.");
			} else {
				logger.error("First Name warning mismatch.");
				Assert.fail("First Name warning mismatch.");
			}

			// Last Name Warning
			String warLastName = driver
					.findElement(By.xpath("//div[contains(text(),'Last Name must be between 1 and 32 characters!')]"))
					.getText();
			if (warLastName.equals("Last Name must be between 1 and 32 characters!")) {
				logger.info("Last Name warning matched.");
			} else {
				logger.error("Last Name warning mismatch.");
				Assert.fail("Last Name warning mismatch.");
			}

		} catch (Exception e) {
			logger.error("Test Failed due to exception: " + e.getMessage());
			Assert.fail("Test Failed due to exception: " + e.getMessage());
		}

		logger.info("**** Finished TC_003_RegisterAccount_NoFields ****");
	}
}