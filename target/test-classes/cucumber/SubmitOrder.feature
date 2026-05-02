
@tag
Feature: Purchase the order from Ecommerce Website
  I want to use this template for my feature file

Background:
Given I landed on Ecommerce Page

  @tag1
  Scenario Outline: Positive Test of Submitting the order
    Given Login with username "<username>" and password "<password>"
    When I add product "<productName>" from Cart
    When Checkout "<productName>" and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on confirmationPage
  

    Examples: 
      |      username        |   password    | productName      |
      | AnkitaN@gmail.com    | Welcome@12345 | ZARA COAT 3      |
      | ArunShetty@gmail.com | Welcome@123   | ADIDAS ORIGINAL  |
