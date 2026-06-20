package pojo;

import java.util.List;

public class orderres {
    public List<ordersreq> getOrders() {
        return orders;
    }

    public void setOrders(List<ordersreq> orders) {
        this.orders = orders;
    }

    private List<ordersreq> orders;
}
