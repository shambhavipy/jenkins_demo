package jenkinsPractice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class FirstDemoJenkinsTest {
		
	
	@Test
	public void jenkinsTest() {
		Reporter.log("*******&&&&&&Hello Jenkins&&&&&&********", true);
		
		Reporter.log("To check POLL SCM", true);
	}
	
}
