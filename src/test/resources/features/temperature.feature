Feature: Temperature Conversion

  Scenario Outline: Convert Celsius to Fahrenheit
    Given I prepare SOAP request with temperature <celsius>
    When I send request to CelsiusToFahrenheit API
    Then I should get Fahrenheit value as <fahrenheit>

    Examples:
      | celsius | fahrenheit |
      | 30      | 86         |
      | 0       | 32         |
      | 100     | 212        |
      | -10     | 14         |