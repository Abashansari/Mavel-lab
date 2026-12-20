Feature: SauceDemo Login Functionality

  Scenario: Valid user login
    Given the user is on the SauceDemo login page
    When the user enters username "standard_user" and password "secret_sauce"
    And clicks the login button
    Then the user should be redirected to the products page

  Scenario: Locked out user login
    Given the user is on the SauceDemo login page
    When the user enters username "locked_out_user" and password "secret_sauce"
    And clicks the login button
    Then an error message "Epic sadface: Sorry, this user has been locked out." should be displayed
