package sampleCoding1;

import java.util.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pom extends basecls {

	public pom() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@id ='email']")
	private WebElement enteremail;

	public WebElement getEnteremail() {
		return enteremail;
	}

	public WebElement getfName() {
		return fName;
	}

	@FindBy(xpath = "//input[@placeholder ='First Name']")
	private WebElement fName;

	@FindBy(xpath = "//input[@placeholder ='Last Name']")
	private WebElement lName;

	public WebElement getlName() {
		return lName;
	}

	@FindBy(xpath = "//textarea[contains(@class,'ng-pristine')]")
	private WebElement address;

	public WebElement getAddress() {
		return address;
	}

	@FindBy(xpath = "//input[@value='Male']")
	private WebElement male;

	@FindBy(xpath = "//input[@value='FeMale']")
	private WebElement female;

	public WebElement getMale() {
		return male;
	}

	public WebElement getFemale() {
		return female;
	}

	@FindBy(xpath = "//input[@type='checkbox']")
	private List<WebElement> hobbies;

	public List<WebElement> getHobbies() {
		return hobbies;
	}

	@FindBy(xpath = "//select[@id='Skills']/option")
	private List<WebElement> skillsList;

	public List<WebElement> getSkillsList() {
		return skillsList;
	}

	@FindBy(id = "yearDropdown") // Replace with actual id
	private WebElement year;

	@FindBy(xpath = "//select[@placeholder='Month']") // Replace with actual id
	private WebElement month;

	@FindBy(id = "dayDropdown") // Replace with actual id
	private WebElement day;

	public WebElement getYear() {
		return year;
	}

	public WebElement getMonth() {
		return month;
	}

	public WebElement getDay() {
		return day;
	}

	@FindBy(xpath = "//button[@onclick='alertbox()']")
	private WebElement alertcick;

	public WebElement getAlertcick() {
		return alertcick;
	}

	@FindBy(xpath = "//a[contains(text(),'SwitchTo')]")
	private WebElement switchto;

	@FindBy(xpath = "//a[contains(text(),'Alerts')]")
	private WebElement alert;

	public WebElement getSwitchto() {
		return switchto;
	}

	public WebElement getAlert() {
		return alert;
	}

	@FindBy(xpath = "//a[contains(text(),'Windows')]")
	private WebElement window;

	public WebElement getWindow() {
		return window;
	}

	@FindBy(xpath = "(//button[@class='btn btn-info'])[1]")
	private WebElement clcikokwindow;

	public WebElement getClcikokwindow() {
		return clcikokwindow;
	}

	@FindBy(xpath = "//a[@id='navbarDropdown']")
	private WebElement window2;

	public WebElement getWindow2() {
		return window2;
	}

	@FindBy(xpath = "//a[@class='dropdown-item']")
	private List<WebElement> dropdownOptions;

	public List<WebElement> getDropdownOptions() {
		return dropdownOptions;
	}

	@FindBy(xpath = "(//h5[text()='iFrame Demo'])[1]")
	private WebElement frame1;
	@FindBy(xpath = "(//input[@type='text'])[1]")
	private WebElement frame2;

	public WebElement getFrame1() {
		return frame1;
	}

	public WebElement getFrame2() {
		return frame2;
	}
	
@FindBy(xpath="//a[text()='Frames']")
private WebElement frma;

public WebElement getFrma() {
	return frma;
}

}
