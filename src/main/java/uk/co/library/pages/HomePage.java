package uk.co.library.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import uk.co.library.utility.Utility;

public class HomePage extends Utility {

    @FindBy(id = "keywords")
    WebElement titleJob;

    public void enterJobTitle(String jobTitle) {
        sendTextToElement(titleJob, jobTitle);
    }

    @FindBy(id = "location")
    WebElement findLocation;

    public void enterLocation(String location) {
        sendTextToElement(findLocation, location);
    }

    @FindBy(id = "distance")
    WebElement distanceDropDown;

    public void selectDistance(String distance) {
        selectByVisibleTextFromDropDown(distanceDropDown, distance);

    }

    @FindBy(id = "salarymax")
    WebElement salaryMax;

    public void enterMaxSalary(String maxSalary) {
        sendTextToElement(salaryMax, maxSalary);
    }

    @FindBy(id = "tempperm")
    WebElement typeJob;

    public void selectJobType(String jobType) {
        selectByVisibleTextFromDropDown(typeJob, jobType);
    }


    @FindBy(id = "toggle-hp-search")
    WebElement moreSearchOption;

    public void clickOnMoreSearchOptionLink() {
        clickOnElement(moreSearchOption);
    }

    @FindBy(id = "salarymin")
    WebElement salaryMin;

    public void enterMinSalary(String minSalary) {
        sendTextToElement(salaryMin, minSalary);
    }


    @FindBy(id = "salarytype")
    WebElement salaryType;

    public void selectSalaryType(String sType) {
        selectByVisibleTextFromDropDown(salaryType, sType);
    }


    @FindBy(id = "hp-search-btn")
    WebElement findJobButton;

    public void clickOnFindJobsButton() {
        clickOnElement(findJobButton);
    }

}
