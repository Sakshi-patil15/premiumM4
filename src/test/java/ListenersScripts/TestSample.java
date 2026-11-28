package ListenersScripts;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.UtilityClass.DwsBaseClass;

@Listeners(com.crm.UtilityClass.TakeScreenShotWithListeners.class)
public class TestSample extends DwsBaseClass{
	@Test
public void tc_001() {
	Reporter.log("i am tc_001");
}
	@Test
public void tc_002() {
	Reporter.log("i am tc_002");
	fail();
}
	@Test(dependsOnMethods = "tc_002")
public void tc_003() {
	Reporter.log("i am tc_001");
}
	
}
