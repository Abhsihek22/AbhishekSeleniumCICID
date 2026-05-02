
@tag
Feature: Purchase the order from Ecommerce Website
  I want to use this template for my feature file

Background:
Given I landed on Ecommerce Page

  @tag1
  Scenario Outline: Positive Test of Submitting the order
    Given I landed on Ecommerce Page
    And Login with username "<username>" and password "<password>"
    Then "Incorret email or password." message is displayed 
   
  

    Examples: 
      |      username        |   password    | 
      | AnkitaNa@gmail.com    | Welcome@12345 |
      | ArunShetty@gmail.com | Welcome@12300  |
