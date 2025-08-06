package Utility;

import java.io.IOException;
public class EnvConfig {
	// this class can be used to select environment of the application ex:Stage/ live

	public static String geturl()
	{
		//String Environment= EnvironmentConfigurations.getProperty(Proprtykeys.ENVIRONMENT);
		String Environment= getEnvironment();

		String EnvURL=null;
		try {

			if("Staging".equalsIgnoreCase(Environment))
			{
				EnvURL=EnvironmentConfigurations.getProperty(Proprtykeys.STAGEURL);

			}
			else if("Production".equalsIgnoreCase(Environment)) {
				EnvURL=EnvironmentConfigurations.getProperty(Proprtykeys.PRODUCTIONURL);

			}
			else if("Beta".equalsIgnoreCase(Environment)) {
				EnvURL=EnvironmentConfigurations.getProperty(Proprtykeys.BETAURL);

			}
			else if("Stg3".equalsIgnoreCase(Environment)) {
				EnvURL=EnvironmentConfigurations.getProperty(Proprtykeys.STG3URL);

			}
		}

		catch(Exception e)
		{
			e.getMessage();
		}
		return EnvURL;
	}
	//getUsername(}{
	//environemt=en
	//string username=null;
	//is(sta.e(env){
	//select stagng usernamve
	// this class can be used to select environment of the application ex:Stage/ live
	
//	public static String Environment;
//	public static String geturl()
//	{
//
//		return  EnvironmentConfigurations.getProperty(Proprtykeys.URL);
//
//	}
	
	
	// write a method for username and password
	//"Staging".startsWith(INAVALIDUSERNAME
// Method to get the username based on environment
	public static String getUsername(String condition) {
		//String environment = EnvironmentConfigurations.getProperty(Proprtykeys.ENVIRONMENT);
		String environment= getEnvironment();

		String username = null;
		try {
			if ("Staging".equalsIgnoreCase(environment)) {
				if (condition.startsWith("Invalid")) {
					username = EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_STAGING_USERNAME);
				} else {
					username = EnvironmentConfigurations.getProperty(Proprtykeys.STAGE_USERNAME);
				}			}
			else if ("Production".equalsIgnoreCase(environment)) {
				if (condition.startsWith("Invalid")) {
					username = EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_PRODUCTION_USERNAME);
				} else {
					username = EnvironmentConfigurations.getProperty(Proprtykeys.PRODUCTION_USERNAME);
				}
			}
			else if ("Beta".equalsIgnoreCase(environment)) {
				if (condition.startsWith("Invalid")) {
					username = EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_BETA_USERNAME);
				} else {
					username = EnvironmentConfigurations.getProperty(Proprtykeys.BETA_USERNAME);
				}
			}
			else if ("Stg3".equalsIgnoreCase(environment)) {
				if (condition.startsWith("Invalid")) {
					username = EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_STG3_USERNAME);
				} else {
					username = EnvironmentConfigurations.getProperty(Proprtykeys.STG3_USERNAME);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return username;
	}

	// Method to get the password based on environment
	public static String getPassword(String condition) {
		//String environment = EnvironmentConfigurations.getProperty(Proprtykeys.ENVIRONMENT);
		String environment =getEnvironment();
		String password = null;
		try {
			if ("Staging".equalsIgnoreCase(environment)) {

				if (condition.startsWith("Invalid")) {
					password = EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_STAGING_PASSWORD);
				} else {
					password = EnvironmentConfigurations.getProperty(Proprtykeys.STAGE_PASSWORD);
				}
			} else if ("Production".equalsIgnoreCase(environment)) {

				if (condition.startsWith("Invalid")) {
					password = EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_PRODUCTION_PASSWORD);
				} else {
					password = EnvironmentConfigurations.getProperty(Proprtykeys.PRODUCTION_PASSWORD);
				}
			}
			else if ("Beta".equalsIgnoreCase(environment)) {

				if (condition.startsWith("Invalid")) {
					password = EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_BETA_PASSWORD);
				} else {
					password = EnvironmentConfigurations.getProperty(Proprtykeys.BETA_PASSWORD);
				}
			}
			else if ("Stg3".equalsIgnoreCase(environment)) {

				if (condition.startsWith("Invalid")) {
					password = EnvironmentConfigurations.getProperty(Proprtykeys.INVALID_STG3_PASSWORD);
				} else {
					password = EnvironmentConfigurations.getProperty(Proprtykeys.STG3_PASSWORD);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return password;
	}
	/**
	 * Environment to Run the scripts
	 */
	public static String getEnvironment(){
		String environment=System.getenv("Environment");
		try{
			environment = (environment != null)	? environment : EnvironmentConfigurations.getProperty(Proprtykeys.ENVIRONMENT);
			System.out.println("Test suite Running for the  Environment : "+environment);
		}
		catch (Exception e){
		e.printStackTrace();
		}
		return environment;
	}
}
