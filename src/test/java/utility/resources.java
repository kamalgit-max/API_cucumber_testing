package utility;


public enum resources{

        login_API("api/ecom/auth/login"),
        All_Prodcut_API("api/ecom/product/get-all-products"),
        Create_Order_API("api/ecom/order/create-order"),
        Get_Order_Details("api/ecom/order/get-orders-details");
        private String resource;

        resources(String resource)
        {
         this.resource=resource;
        }
        public String getresource()
        {
            return resource;
        }
        }


