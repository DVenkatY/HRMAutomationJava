package com.orange.automation.testSet1;

import com.orange.automation.base.Base;
import org.testng.annotations.Test;

/** Contains regression tests for the OrangeHRM automation workflow. */
public class CreateEmployee extends Base {

    /**
     * Verifies the employee-creation flow through the PIM user interface:
     * opens the form, enters employee details, saves, and checks soft assertions.
     *
     * @throws InterruptedException if an interrupt occurs during the test flow
     */
    @Test
    public void createEmployeeWithMandatory() throws InterruptedException {
        softAssertion.assertTrue(pimPage.clickPIM(), "PIM menu should be opened.");
        softAssertion.assertTrue(pimPage.clickAddEmployee(), "Add Employee page should be opened.");
        softAssertion.assertTrue(pimPage.fillEmployee(testData), "Employee information should be filled.");
        softAssertion.assertTrue(pimPage.clickSaveButton(), "Save button should be clicked.");
        softAssertion.assertTrue(pimPage.isEmployeeSavedMessageDisplayed(), "Successfully Saved message should be displayed.");
        softAssertion.assertAll();
    }
    @Test
    public void createEmployeeSkippingMandatory() throws InterruptedException {
        softAssertion.assertTrue(pimPage.clickPIM(), "PIM menu should be opened.");
        softAssertion.assertTrue(pimPage.clickAddEmployee(), "Add Employee page should be opened.");
        softAssertion.assertTrue(pimPage.fillEmployee(testData), "Employee information should be filled.");
        softAssertion.assertTrue(pimPage.clickSaveButton(), "Save button should be clicked.");
        softAssertion.assertTrue(pimPage.isLastNameRequiredMessageDisplayed(), "Required warning should be displayed for Last Name.");
        softAssertion.assertAll();
    }
}
