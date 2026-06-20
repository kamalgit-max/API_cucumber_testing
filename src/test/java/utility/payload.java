package utility;

import pojo.loginreq;
import pojo.orderres;
import pojo.ordersreq;

import java.util.ArrayList;
import java.util.List;

public class payload {

    public static loginreq logpayload(String username, String password){
        loginreq loginreq = new loginreq();
        loginreq.setUserEmail(username);
        loginreq.setUserPassword(password);
        return loginreq;
    }

    public static orderres orderplacepayload(String country, String productid)
    {

        ordersreq ordersreq = new ordersreq();
        ordersreq.setCountry(country);
        ordersreq.setProductOrderedId(productid);

        List<ordersreq> orderres= new ArrayList<>();
        orderres.add(ordersreq);

        orderres orderres1 =  new orderres();
        orderres1.setOrders(orderres);

        return orderres1;
    }


}
