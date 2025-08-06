package Runner;

import Utility.EnvConfig;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        //features = {"src/main/java/FeatureFile/Login.feature"},
        features = {"src/main/java/FeatureFile"},
        glue = "StepDefinition",
        //tags = "@Smoke or @excludeFromAfterHook",
      	//tags = "@Smoke or @AccountSmoke or @PhoneSmoke or @DeviceSmoke or @VoIPUserSmoke or @DashBoardSmoke or @MediaSmoke or @TemporalRuleSmoke or @CallGroupSmoke",
		//tags = "@Smoke or @AccountSmoke or @AccountSmoke_Staging or @PhoneSmoke or @PhoneSmoke_Staging or @DeviceSmoke or @DeviceSmoke_Staging or @VoIPUserSmoke or @VoIPUserSmoke_Staging",
		//tags = "@Smoke or @AccountSmoke or @AccountSmoke_Beta or @PhoneSmoke or @PhoneSmoke_Beta or @DeviceSmoke or @DeviceSmoke_Beta or @VoIPUserSmoke or @VoIPUserSmoke_Beta",
		//tags = " @VoIPUserSmoke or @VoIPUserSmoke_Beta ",
		//tags = "@smoke",
		//tags = "@TemporalRuleSmoke",
        plugin = {"pretty"}
)


public class Runner extends AbstractTestNGCucumberTests {
	static {
		String testSuiteEnvironment = "" + EnvConfig.getEnvironment();
		String TAG_SEPERATOR= " or ";
		String LOGIN_TAGS = "@smoke or @excludeFromAfterHook";
		String ACCOUNT_TAGS = "@AccountSmoke or  @AccountSmoke_" + testSuiteEnvironment;
		String CALL_GROUP_TAGS = "@CallGroupSmoke or @CallGroupSmoke_" + testSuiteEnvironment;
		String DASHBOARD_TAGS = "@DashBoardSmoke";
		String DEVICE_TAGS = "@DeviceSmoke or @DeviceSmoke_" + testSuiteEnvironment;
		String GLOSSARY_TAGS = "@GlossarySmoke";
		String MEDIA_TAGS = "@MediaSmoke_" + testSuiteEnvironment;
		String PHONE_NUMBER_TAG = "@PhoneSmoke or @PhoneSmoke_" + testSuiteEnvironment;
		String PROFILE_TAGS = "@Profile or @Profile_" + testSuiteEnvironment;
		String TEMPORAL_RULE_TAGS = "@TemporalRuleSmoke or @TemporalRuleSmoke_" + testSuiteEnvironment;
		String TEMPORAL_RULE_SET_TAGS = "@TemporalRuleSetSmoke or @TemporalRuleSetSmoke_" + testSuiteEnvironment;
		String USER_MANAGEMENT_TAGS = "@UserManagementSmoke or @UserManagementSmoke_" + testSuiteEnvironment;
		String VOIP_USER_TAGS = "@VoIPUserSmoke or @VoIPUserSmoke_" + testSuiteEnvironment;
		String API_KEYS_TAGS = "@APIkeysSmoke";
		String CallFlow_TAGS = "@CallflowSmoke or @CallflowSmoke_" + testSuiteEnvironment;
		String HelpSupport_TAGS = "@HelpSupportSmoke";
		String ApiDocAccount_TAGS = "@ApiDocAccount_" + testSuiteEnvironment;
		String VoipUserDoc_TAGS= "@ApiDocVOIPUser_"+testSuiteEnvironment;
		String TFA_TAGS="@TFA_"+ testSuiteEnvironment;
		String DEMO_TAGS="@DemoSmoke_"+testSuiteEnvironment;
		String CUCUMBER_OPTIONS_TAGS = LOGIN_TAGS + TAG_SEPERATOR + ACCOUNT_TAGS +  TAG_SEPERATOR + ApiDocAccount_TAGS + TAG_SEPERATOR +VoipUserDoc_TAGS +TAG_SEPERATOR+CALL_GROUP_TAGS + TAG_SEPERATOR + DASHBOARD_TAGS + TAG_SEPERATOR + DEVICE_TAGS + TAG_SEPERATOR + MEDIA_TAGS + TAG_SEPERATOR + PHONE_NUMBER_TAG + TAG_SEPERATOR + PROFILE_TAGS + TAG_SEPERATOR + TEMPORAL_RULE_TAGS + TAG_SEPERATOR + TEMPORAL_RULE_SET_TAGS + TAG_SEPERATOR + TFA_TAGS + TAG_SEPERATOR+ USER_MANAGEMENT_TAGS + TAG_SEPERATOR + VOIP_USER_TAGS + TAG_SEPERATOR + API_KEYS_TAGS + TAG_SEPERATOR + CallFlow_TAGS + TAG_SEPERATOR + HelpSupport_TAGS ;

		//String CUCUMBER_OPTIONS_TAGS = DEMO_TAGS;

		//String CUCUMBER_OPTIONS_TAGS = LOGIN_TAGS+ "or" +ACCOUNT_TAGS + "or " +ApiDocAccount_TAGS+ " or " + HelpSupport_TAGS;
		//String CUCUMBER_OPTIONS_TAGS = GLOSSARY_TAGS;
		//System.setProperty("cucumber.filter.tags", "@Smoke or @AccountSmoke or @AccountSmoke_"+testSuiteEnvironment+" or @CallGroupSmoke or @CallGroupSmoke_"+testSuiteEnvironment+" ");
		System.setProperty("cucumber.filter.tags", CUCUMBER_OPTIONS_TAGS);
		System.out.println("Static block---------------------------------------" + System.getProperty("cucumber.filter.tags"));
	}
}
