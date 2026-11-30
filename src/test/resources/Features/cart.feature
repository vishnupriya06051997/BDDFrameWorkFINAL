Feature: cart page validation


    Scenario: remove a product from listed products
    Given user should be  navigate successfully to cart page with "standard_user" and "secret_sauce"
    When remove product from cart page
    Then should be removed successfully and user should go back to product page while clicking continue shopping



    Scenario: checkout navigation
        Given the user should be  navigate successfully to cart page with "standard_user" and "secret_sauce"
      When user clicks checkout with firstname "vishnupriya" lastname "s" postalcode "1234"
     Then user should navigate checkout and information should be displayed successfully
