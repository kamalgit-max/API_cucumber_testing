Feature: Validate Different API'S


  @samplerun
  Scenario Outline: This is the first test case
    Given User need to call "login_API" "<username>" "<password>" with "POST"
    When User need to fetch all product details using "All_Prodcut_API" with "POST"
    When User need to add "<product>" product in cart using "Create_Order_API" with "POST"
    And User need to fetch placed order details using "Get_Order_Details" with "GET"
    Then User need to validate
    Examples:
      |  username                 |password             | product |
      |  vegeta123@gmail.com      |  Vegeta@kamal123     | iphone 13 pro|
#      |  kamal123@gmail.com      |    kamal@goku         | zara coat 3|


