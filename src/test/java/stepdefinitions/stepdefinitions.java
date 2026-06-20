package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pojo.finalordres;
import pojo.logres;
import utility.utility;
import utility.resources;
import utility.payload;

import java.io.IOException;

import static io.restassured.RestAssured.given;



public class stepdefinitions extends utility{
    String token;
    String getapi;
    static String  allprores;
    String proid;
    finalordres cartres;
    String allresponse;


    @Given("User need to call {string} {string} {string} with {string}")
    public void userNeedToCallWith(String API, String username, String password, String methods) throws IOException {

            getapi = resources.valueOf(API).getresource();

            if (methods.equals("POST")) {
               logres logres = given().spec(requestspec()).body(payload.logpayload(username,password)).when().post(getapi).then().spec(responsespec(200))
                        .extract().as(logres.class);
                token = logres.getToken();

            } else {
              logres logres = given().spec(requestspec()).body(payload.logpayload(username,password)).when().get(getapi).then().spec(responsespec(200))
                        .extract().as(logres.class);
                token = logres.getToken();

            }


    }


    @When("User need to fetch all product details using {string} with {string}")
    public void userNeedToFetchAllProductDetailsUsingWith(String API, String methods) throws IOException
    {
        getapi = resources.valueOf(API).getresource();
        if (methods.equals("POST")) {
             allprores = given().spec(requestspec()).header("Authorization",token).when().post(getapi).then().spec(responsespec(200)).extract().asString();
        }
        else {

             allprores = given().spec(requestspec()).header("Authorization",token).when().get(getapi).then().spec(responsespec(200)).extract().asString();
        }


    }

    @When("User need to add {string} product in cart using {string} with {string}")
    public void userNeedToAddProductInCartUsingWith(String productname, String API, String methods) throws IOException {


        if (methods.equals("POST")) {
            userNeedToFetchAllProductDetailsUsingWith("All_Prodcut_API", methods);
            getapi = resources.valueOf(API).getresource();
            for(int i=0;i<jsonpath("data._id", allprores).size();i++)
            {
                if(jsonpath("data.productName",allprores).get(i).equalsIgnoreCase(productname))
                {
                   proid = jsonpath("data._id",allprores).get(i);
                   System.out.println(productname+" "+"proid=>"+" "+proid);
                }
            }
             cartres= given().spec(requestspec()).header("Authorization",token).body(payload.orderplacepayload("India",proid)).when().post(getapi).then().spec(responsespec(201)).extract().as(finalordres.class);
             System.out.println(cartres.getOrders());
             System.out.println(cartres.getProductOrderId());
             System.out.println(cartres.getMessage());
        }

    }

    @And("User need to fetch placed order details using {string} with {string}")
    public void userNeedToFetchPlacedOrderDetailsUsingWith(String API, String methods) throws IOException {
        getapi= resources.valueOf(API).getresource();
        if(methods.equals("GET"))
        {
           allresponse = given().spec(requestspec()).queryParam("id",cartres.getOrders().get(0)).header("Authorization",token).when().get(getapi).then().spec(responsespec(200)).extract().asString();
           System.out.println(jspath("data.productName",allresponse));
           System.out.println(jspath("data.orderPrice",allresponse));
        }


    }

    @Then("User need to validate")
    public void userNeedToValidate() {

        Assert.assertEquals(jspath("data.productName",allresponse),"iphone 13 pro");
        Assert.assertEquals(jspath("data.orderPrice",allresponse),"55000");

    }


}
