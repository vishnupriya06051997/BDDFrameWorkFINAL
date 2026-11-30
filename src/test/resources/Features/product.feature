Feature: navigate to product page

  Scenario: adding product to cart
    Given on my cart page by login successfully with standard_user and secret_sauce
    When selecting product and adding to cart
    Then selected  to cart page

