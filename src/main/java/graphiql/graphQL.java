package graphiql;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.FileNotFoundException;
import java.io.PrintStream;

import static dk.brics.automaton.StringUnionOperations.build;
import static io.restassured.RestAssured.given;

public class graphQL {

    static PrintStream ps;
    static PrintStream ps1;

    public static void main(String[] args) throws FileNotFoundException {

        String query = given().spec(reqspec()).body("{\"query\":\"query ($locationid: Int!, $charid: Int!, $epiid: Int!) {\\n  location(locationId: $locationid) {\\n    name\\n    type\\n    dimension\\n    residents {\\n      name\\n      type\\n    }\\n  }\\n  character(characterId: $charid) {\\n    location {\\n      name\\n    }\\n    name\\n    gender\\n    status\\n  }\\n  episode(episodeId: $epiid) {\\n    name\\n    air_date\\n  }\\n}\\n\",\"variables\":{\"locationid\":33627,\"charid\":24820,\"epiid\":22715}}").
                when().post("/gq/graphql").then().spec(responsespec(200)).extract().asString();

        String mutation = given().spec(reqspec()).body("{\"query\":\"mutation($locationname:String!,$charactername:String!,$episodename:String!) {\\n  createLocation(location: {name: $locationname, type: \\\"SouthIndia\\\", dimension: \\\"2345.897\\\"}) {\\n    id\\n  }\\n  \\n createCharacter(character: {name:$charactername,type:\\\"alive\\\",status:\\\"unmarried\\\",species:\\\"human\\\",gender:\\\"Male\\\",image:\\\"jpeg\\\",originId:33628,locationId:33628}){\\n  id\\n} \\n  \\n  createEpisode(episode:{name:$episodename,air_date:\\\"10/02/2028\\\",episode:\\\"finding muzan part2\\\"}){\\n    id\\n  }\\n  \\n}\\n\",\"variables\":{\"locationname\":\"canada\",\"charactername\":\"dani daniesl\",\"episodename\":\"Spiderman2\"}}").
                when().post("/gq/graphql").then().spec(responsespec(200)).extract().asString();

    }

    public static RequestSpecification reqspec() throws FileNotFoundException {
        if(ps==null){
            ps=new PrintStream("graphqllogging.txt");
        }
        RequestSpecification reqresponse = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType("Application/json").addFilter(RequestLoggingFilter.logRequestTo(ps)).addFilter(ResponseLoggingFilter.logResponseTo(ps)).build();
        return reqresponse;
    }

    public static ResponseSpecification responsespec(int number){
       ResponseSpecification responsespec = new ResponseSpecBuilder().expectStatusCode(number).build();
        return responsespec;
    }
}
