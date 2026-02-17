package sampleCoding1;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.WebElement;

import junit.framework.Assert;

public class junit extends basecls {

	@Before
	public void setup() {
		openchrome();
		maximize();
		url("https://demo.automationtesting.in/Register.html");
implicitlyWait();
	}
@Ignore
	@Test
	public void test1() throws Exception {
		pom m = new pom();
		String ActualValue = "amar";
		
		System.out.println(m.getTitle());
		System.out.println(m.currentUrl());
		input(m.getfName(), data.readData(1, 0));// -->data-->data class
		input(m.getlName(), data.readData(1, 1)); // readdata - > getdata
		input(m.getAddress(), data.readData(1, 2));
		 System.out.println("First Name: " + m.getfName().getAttribute("value"));
		clik(m.getMale());
		String expvalue= m.getfName().getAttribute("value");
		Assert.assertEquals(expvalue, ActualValue);
		jsClick(m.getHobbies().get(1));
		clik(m.getSkillsList().get(3));
		Assert.assertTrue("passes", true);
		System.out.println("passed");

	}
@Ignore
	@Test
	public void test4() {
		pom m = new pom();
		 List<WebElement> f = m.getSkillsList();
	    for (int i = 0; i < f.size(); i++) {
	        WebElement l = f.get(i);
	        System.out.println(l.getText());
	     clik(f.get(3));
		}
		SelectVisiblText(m.getMonth(), "September");

	}
	@Ignore
	@Test
	public void test6() {
		pom s = new pom();
		jsClick(s.getSwitchto());
		jsClick(s.getAlert());
		jsClick(s.getAlertcick());
		acceptAlert();
		
	}
	@Ignore
	@Test
	public void test7() throws InterruptedException {
		pom s = new pom();
		jsClick(s.getSwitchto());
		jsClick(s.getWindow());
		jsClick(s.getClcikokwindow());
	     swithcWindow(1);
	  waitForClickable(s.getWindow2(), 10);
		jsClick(s.getWindow2());
		
	List<WebElement> l = s.getDropdownOptions();
	for(int i=0;i<l.size();i++) {
		WebElement f = l.get(i);
		String d = f.getText();
		System.out.println(d);
	jsClick(l.get(3));
	}
      }
	@Test
	public void test8() {
		
		pom b = new pom();
		
		jsClick(b.getSwitchto());
		jsClick(b.getFrma());
	frameByElement(b.getFrame1());
		input(b.getFrame1(), "amar");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	

}