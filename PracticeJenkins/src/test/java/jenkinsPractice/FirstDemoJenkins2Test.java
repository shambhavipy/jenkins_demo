package jenkinsPractice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class FirstDemoJenkins2Test {
		
	
	@Test
	public void jenkinsTest() {
		Reporter.log("*******&&&&&&Hello Jenkins&&&&&&********", true);
		
		Reporter.log("To check POLL SCM", true);
	}
	
}
