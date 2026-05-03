Feature: API to UI Booking Flow with Authentication

  Scenario: API to UI Booking via API and verify on UI
    Given I have valid authentication token
    When I create a new booking using API with following details
      | firstname       | John       |
      | lastname        | Wick       |
      | totalprice      | 150        |
      | depositpaid     | true       |
      | checkin         | 2026-05-10 |
      | checkout        | 2026-05-15 |
      | additionalneeds | Breakfast  |

    Then the booking should be created successfully with status code 200
    And I should get a valid booking id

    When I navigate to the booking details
    And I search for the booking with firstname "John" and lastname "Wick"
    Then the booking should be visible in the booking list
    And the booking details should match the created booking