package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

		Properties properties;
		
		String path = ".\\src\\test\\resources\\config.properties";
		
		public ConfigReader() throws Exception
		{
			properties = new Properties();
			
			try(FileInputStream fileinputstream = new FileInputStream(path))
			{
				properties.load(fileinputstream);
			}
			catch(Exception e)
			{
				e.printStackTrace();	
				
				throw new Exception ("File loading failed....");
			}
			
		}
		
		public String getProperty(String key)
		{
			return properties.getProperty(key);
		}
		
		public int getInProperty(String key)
		{
			return Integer.parseInt(getProperty(key));
		}


}
