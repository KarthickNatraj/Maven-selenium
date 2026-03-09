package com.pageObjectmanager;

import com.pageObjectModel.AddToCartModel;
import com.pageObjectModel.LoginPageModel;
import com.pageObjectModel.ProductSearchModel;
import com.utility.FileReaderManager;

public class PageObjectManager {
	private static PageObjectManager manager;
	private  LoginPageModel login;
	private ProductSearchModel product;
	private AddToCartModel cart;
	private FileReaderManager reader;
	private PageObjectManager() {
		
		} 
	public static PageObjectManager getPageObjectManager() {
		if (manager==null) {
			manager = new PageObjectManager();
		}return manager;
	}
	public  LoginPageModel getLoginPageManager() {
		if(login == null)
		{
			login = new LoginPageModel();
		} return login;
	}
	public ProductSearchModel getProductSearchManager() {
		if(product == null) {
			product = new ProductSearchModel();
		}return product;
	}
	public AddToCartModel getAddToCartManager() {
		if(cart==null) {
			cart = new AddToCartModel();
		}return cart;
	}
	public FileReaderManager getFileReaderManager() {
		if(reader == null) {
			reader = new FileReaderManager();
		}return reader;
	}
	
	
	

}
