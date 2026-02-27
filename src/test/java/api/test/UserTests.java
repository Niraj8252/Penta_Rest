package api.test;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests {
	
	Faker faker;
	User userPayload;
	
	public Logger logger;
	
	@BeforeClass
	public void setupData() {
		faker = new Faker();
		userPayload = new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUserName(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
	
	
		//logs
		logger =LogManager.getLogger(this.getClass());
	}
	
	@Test(priority = 1)
	public void testPostUser() {
		logger.info("******Creating user *******");
		
		Response response = UserEndpoints.createUser(userPayload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("****** user is created *******");
	}
	
	@Test(priority = 2)
	public void testGetUserByName() {
		logger.info("******reading user info *******");
		
		Response response = UserEndpoints.readUser(this.userPayload.getUserName());
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		logger.info("******User info is displayed *******");
	}
	@Test(priority = 3)
	public void testUpdateUser() {
		logger.info("******Updating user *******");
		
		// Update data using payload
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		Response response = UserEndpoints.updateUser(this.userPayload.getUserName(),userPayload);
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		// Cheking data after update
		
		Response responseAfterUpdate = UserEndpoints.readUser(this.userPayload.getUserName());
		Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
		logger.info("****** user is updated *******");
	}
	
	@Test(priority = 4)
	public void testDeleteUserByName() {
		logger.info("******Deleting user *******");
		
		Response response = UserEndpoints.deleteUser(this.userPayload.getUserName());
		
		Assert.assertEquals(response.statusCode(), 200);
		logger.info("****** user deleted *******");
	}

}
