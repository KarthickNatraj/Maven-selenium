package com.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElements.ProductSearcgPageElements;
import com.reusuableclass.Base_Class;
import com.utility.FileReaderManager;

public class ProductSearchModel extends Base_Class implements ProductSearcgPageElements{
	@FindBy(xpath =Laptops_xpath )
	private WebElement laptops;
	@FindBy(linkText=Sonyvaioi5_linktext )
	private WebElement Sonyvaioi5 ;
	@FindBy(linkText=Macbookpro_linktext  )
	private WebElement Macbookpro ;
	@FindBy(linkText=AddToCart_linktext )
	private WebElement AddToCart ;
	@FindBy(linkText=Cart_linktext  )
	private WebElement Cart ;
	public ProductSearchModel() {
		PageFactory.initElements(driver, this);}
		
		public void getSearchPage() {
			elementClick(laptops);
			elementClick(Sonyvaioi5);
			elementClick(Macbookpro);
			elementClick(AddToCart);
			alerthandle("accept");
			elementClick(Cart);
			}
	}
	
	
	


