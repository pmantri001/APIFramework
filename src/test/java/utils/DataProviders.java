package utils;



import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataProviders {

	@DataProvider 
	public Object[][] jsonDataProvider() throws JsonParseException, JsonMappingException, IOException 
	{
		// Path to Json file
		String filepath = "src\\test\\resources\\product";
		//Read JSON file and map it to a list of map
		
		ObjectMapper objectmapper = new ObjectMapper();
		List<Map<String , String >> datalist = objectmapper.readValue(new File(filepath), new TypeReference<List<Map<String , String>>>(){});
		// Convert List<Map<String,String>> to Object[] [] 
				Object[][] dataArray = new Object [datalist.size()][];
		for(int i=0; i<datalist.size(); i++)
		{
			dataArray[i]= new Object[] {datalist.get(i)};
		}
		return dataArray;
	}
}
