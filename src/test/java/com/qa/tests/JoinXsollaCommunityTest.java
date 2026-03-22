package com.qa.tests;

import com.qa.config.Base;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.JoinXsollaCommunity;

public class JoinXsollaCommunityTest extends Base {

    JoinXsollaCommunity joinXsollaCommunity;

    public JoinXsollaCommunityTest() {
        super();
    }

    @BeforeMethod(alwaysRun=true)
    public void setUP() {
        initialization();
        joinXsollaCommunity=new JoinXsollaCommunity();
    }

    @Test(priority=1, groups={"qa", "uat"}, description="Verify user can join xsolla community using first name, last name and email address")
    public void validSignupTest() {
        joinXsollaCommunity.fillForm("John", "Doe", "john@test.com");
        joinXsollaCommunity.clickSignUp();
    }

    @Test(priority=2, groups={"qa", "uat"}, description="Verify user can not join xsolla community with invalid email address.")
    public void invalidEmailTest() {
        joinXsollaCommunity.fillForm("John", "Doe", "invalid123");
        joinXsollaCommunity.clickSignUp();
        Assert.assertTrue(
                joinXsollaCommunity.isErrorDisplayed(),
                "Error not shown for invalid email address");
    }
    @Test(priority=2, groups={"qa", "uat"}, description="Verify user can not join xsolla community using invalid email address.")
    public void emptyFormTest() {
        joinXsollaCommunity.clickSignUp();
        Assert.assertTrue(
                joinXsollaCommunity.isErrorDisplayed(),
                "No validation error shown for empty form"
        );
    }
    @AfterMethod(alwaysRun=true)
    public void tearDown() {
        driver.quit();
    }
}