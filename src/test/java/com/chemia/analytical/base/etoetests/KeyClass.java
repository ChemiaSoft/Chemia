package com.chemia.analytical.base.etoetests;

import java.io.IOException;
import org.testng.annotations.Test;
import com.chemia.analytical.constants.AppConstants;

public class KeyClass extends EBaseTest{
	
	
	@Test
	public void generating_unique_key() throws IOException {
		String key = getTodaysDateTime();
		excelUtil.writeToExcel(AppConstants.ARD_TEST_DATA,"MasterKey", 1, 0,key);
	}

}
