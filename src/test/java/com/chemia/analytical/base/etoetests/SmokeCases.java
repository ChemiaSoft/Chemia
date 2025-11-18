package com.chemia.analytical.base.etoetests;

import java.util.ArrayList;

import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SmokeCases extends EBaseTest {

	@Test(priority=0)
	public void TC_chemia_5_1_validate_ard_analyst_work_area_tabs_navigations() {
		SoftAssert sa = new SoftAssert();
		try {
			login("analyst1");
			String expected, actual;
			landingPage.clickHomeIcon();
			ArrayList<String> failedNavigationTabs = new ArrayList<String>();
			expected = "Team Queue";
			landingPage.waitForOneSecond();
			landingPage.clickTeamQueueIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Assigned";
			landingPage.clickAssignedIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "In-Progress Tests";
			landingPage.clickInProgressIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Rework Tests";
			landingPage.clickTestReworkIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			// AD Experiment
			expected = "On Going Experiments";
			landingPage.clickOnGoingIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Unlocked Experiments";
			landingPage.clickUnlockIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Submited Experiments";
			landingPage.clickSubmittedIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Review Comments";
			landingPage.clickReworkIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add("Experiment Rework tab");
			}
			if (failedNavigationTabs.size() > 0) {
				throw new Exception(String.valueOf(failedNavigationTabs));
			}

		} catch (NoSuchElementException e) {
			System.out.println("Element not found " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Failed Navigation" + e.getMessage());
		} finally {
			sa.assertAll();
		}

	}

	@Test(priority=1)
	public void TC_chemia_5_1_validate_ard_tl_work_area_tabs_navigations() {
		SoftAssert sa = new SoftAssert();
		try {
			login("tl");
			String expected, actual;
			landingPage.clickHomeIcon();
			ArrayList<String> failedNavigationTabs = new ArrayList<String>();
			expected = "Unassigned Tests";
			landingPage.clickUnassignedIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Delegated tests";
			landingPage.clickDelegateToMeIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Tests Pending Verification";
			landingPage.clickVerificationRequestIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Queued ATR";
			landingPage.clickQueuedAtrIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Enhancement Requests";
			landingPage.clickEnhanReqIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			// AD Experiments
			expected = "On Going Experiments";
			landingPage.clickOnGoingIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Unlocked Experiments";
			landingPage.clickUnlockedIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Approval Requests";
			landingPage.clickApprovalIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Verification Requests";
			landingPage.clickVerificationIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}

			if (failedNavigationTabs.size() > 0) {
				throw new Exception(String.valueOf(failedNavigationTabs));
			}

		} catch (NoSuchElementException e) {
			System.out.println("Element not found " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Failed Navigation" + e.getMessage());
		} finally {
			sa.assertAll();
		}

	}
	
	@Test(priority=2)
	public void TC_chemia_5_1_validate_ard_hod_work_area_tabs_navigations() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			String expected, actual;
			landingPage.clickHomeIcon();
			ArrayList<String> failedNavigationTabs = new ArrayList<String>();
			expected = "Unassigned Tests";
			landingPage.clickUnassignedIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Assigned";
			landingPage.clickHodAssignedIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "In-Progress Tests";
			landingPage.clickHodInProgressIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Tests Pending Verification";
			landingPage.clickVerificationRequestIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Enhancement Requests";
			landingPage.clickEnhanReqIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			// AD Experiments
			expected = "Approval Requests";
			landingPage.clickApprovalIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Verification Requests";
			landingPage.clickVerificationIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Unlock Requests";
			landingPage.clickUnlockIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "On Going Experiments";
			landingPage.clickOnGoingIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}
			expected = "Submited Experiments";
			landingPage.clickSubmittedIcon();
			landingPage.waitForOneSecond();
			actual = landingPage.getWorkAreaTabTitle2();
			if (!actual.contains(expected)) {
				failedNavigationTabs.add(expected);
			}

			if (failedNavigationTabs.size() > 0) {
				throw new Exception(String.valueOf(failedNavigationTabs));
			}

		} catch (NoSuchElementException e) {
			System.out.println("Element not found " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Failed Navigation" + e.getMessage());
		} finally {
			sa.assertAll();
		}

	}
}
