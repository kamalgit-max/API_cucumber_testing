package utility;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.List;
import java.util.Properties;


public class utility {

    public static PrintStream ps;
    public static RequestSpecification request;
    public static ResponseSpecification response;


    public static RequestSpecification requestspec() throws IOException
    {
        if(request==null) {
            ps = new PrintStream("logging.txt");
        }
        request= new RequestSpecBuilder().setBaseUri(baseurlreturn()).setContentType(ContentType.JSON)
                .addFilter(RequestLoggingFilter.logRequestTo(ps))
                .addFilter(ResponseLoggingFilter.logResponseTo(ps))
                .build();
        return request;
    }

    public ResponseSpecification responsespec(int number)
    {
         response = new ResponseSpecBuilder().expectStatusCode(number).build();
        return response;
    }

    public static String baseurlreturn() throws IOException
    {
        FileInputStream fis = new FileInputStream(new File("C:\\Users\\kamal\\Downloads\\APITESTING_CUCUMBER\\config.properties"));
        Properties prop = new Properties();
        prop.load(fis);
        return prop.getProperty("baseurl");
    }

    public static String jspath(String value, String res){
        JsonPath js = new JsonPath(res);
        return js.get(value).toString();
    }

    public static List<String> jsonpath(String value, String res){
        JsonPath js = new JsonPath(res);
        return js.getList(value);
    }


}
