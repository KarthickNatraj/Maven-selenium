package com.runner;

import com.pageObjectModel.LoginPageModel;
import com.pageObjectmanager.PageObjectManager;
import com.reusuableclass.Base_Class;
import com.utility.FileReaderManager;

public class TestRunner extends Base_Class {
	public static void main(String[] args) throws Throwable {
		browserlaunch(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("browser"));
		urllaunch(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("url"));
		PageObjectManager.getPageObjectManager().getLoginPageManager().getLoginpage();
		PageObjectManager.getPageObjectManager().getProductSearchManager().getSearchPage();
		PageObjectManager.getPageObjectManager().getAddToCartManager().ProductCartModel();
		

		
	}
	
}