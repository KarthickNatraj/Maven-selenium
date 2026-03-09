package com.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v142.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElements.AddToCartElements;
import com.pageObjectmanager.PageObjectManager;
import com.reusuableclass.Base_Class;
import com.utility.FileReaderManager;

public class AddToCartModel extends Base_Class implements AddToCartElements {
	@FindBy(linkText=PlaceOrderBtn_linktext)
	private WebElement PlaceOrderBtn;
	@FindBy(id=Name_id)
	private WebElement Name;
	@FindBy(id=Country_id)
	private WebElement Country;
	@FindBy(id=City_id)
	private WebElement City;
	@FindBy(id=CreditCard_id)
	private WebElement CreditCard;
	@FindBy(id= Month_id)
	private WebElement Month;
	@FindBy(id= Year_id)
	private WebElement Year;
	@FindBy(linkText=Purchase_Btn_linktext)
	private WebElement Purchase_Btn;
	public AddToCartModel() {
		PageFactory.initElements(driver, this);
		}
		
		public void ProductCartModel() throws InterruptedException {
			elementClick(PlaceOrderBtn);
			Thread.sleep(3000);
			inputpassing(Name,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("Name"));
			inputpassing(Country,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("Country"));
			inputpassing(City,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("City"));
			inputpassing(CreditCard,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("CreditCard"));
			inputpassing(Month,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("Month"));
			inputpassing(Year,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("Year"));
			elementClick(Purchase_Btn);
		}

}
