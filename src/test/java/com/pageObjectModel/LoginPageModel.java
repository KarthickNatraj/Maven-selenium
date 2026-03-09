package com.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.utility.FileReaderManager;

import junit.framework.Assert;

import com.interfaceElements.LoginPageElements;
import com.pageObjectmanager.PageObjectManager;
import com.reusuableclass.Base_Class;

public class LoginPageModel extends Base_Class implements LoginPageElements {
	@FindBy(id = Login_id)
	private WebElement Login;
	@FindBy(id = Username_id)
	private WebElement username;
	@FindBy(xpath =Password_xpath)
	private WebElement userpassword;
	@FindBy(xpath=LoginBtn_xpath)
	private WebElement loginbtn;
	@FindBy(id=UserNametext_id)
	private WebElement usernametext;
	
	public LoginPageModel() {
		PageFactory.initElements(driver, this);}

		public void getLoginpage() throws InterruptedException {
		elementClick(Login);
		Thread.sleep(4000);
		inputpassing(username,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("username"));
		
		inputpassing(userpassword,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("userpassword"));
		elementClick(loginbtn);
		
		
	}
	

}
