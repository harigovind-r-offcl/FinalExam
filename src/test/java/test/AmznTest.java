package test;

import java.io.IOException;

import org.testng.annotations.Test;

import base.AmznBase;
import page.AmznPage;

public class AmznTest extends AmznBase{
	
	@Test
	
	public void perform() throws IOException
	{
		AmznPage pg=new AmznPage(driver);
		pg.titlVerfy();
		pg.Search();
		pg.SwtchWind();
		pg.CrtView();
		pg.ScrnSht();
	}
	
	
	

}
