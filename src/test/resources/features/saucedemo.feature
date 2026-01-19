Feature: SauceDemo Highest Price Product Selection

  Scenario: Select highest priced item and add to cart
    Given I navigate to SauceDemo website
    When I login with valid credentials
    And I select the highest priced item
    And I add the item to the cart
    Then the cart item count should be 1