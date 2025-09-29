package testcases;
import static io.restassured.RestAssured.*;//for accessing gherkin keywors
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;//validation
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojo.Product;
import routes.Routes;

public class ProductDataDrivenTesting extends BaseClass {
	@Test(dataProvider ="jsonDataProvider", dataProviderClass = utils.DataProviders.class)
	public void addNewProduct (Map<String, String> data)
	{
		String title = data.get("title");
		double price = Double.parseDouble(data.get("price"));
		String description = data.get("description");
		String category = data.get("category");
		String image = data.get("image");
		
		Product product = new Product (title,price, description, image, category);
		
		int productId = given()
				.body(product)
				.contentType(ContentType.JSON)
				
			.when()	
			 	.post(Routes.PRODUCT_CREATE)
			 	
			 .then()

			 	.statusCode(201)
			 	.body("id", notNullValue())
			 	.body("title", equalTo(product.getTitle()))
			 	.extract().jsonPath().getInt("id");// get id from response
				//.log().all();
		System.out.println("Product Id:=====>>>>"+ productId);
	}
	
	
}
