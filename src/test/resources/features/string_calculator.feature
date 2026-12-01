Feature: Add numbers from a string
  Scenario Outline: The sum of the number in the text
    Given the input "<numbers>"
    When I calculate the sum
    Then the result is <sum>

    Examples:
      | numbers | sum |
      |         |  0  |
      | 5       |  5  |
      | 1,2     |  3  |
      | 1,2,3   |  6  |

  Scenario: New lines can separate the numbers
    Given the input "1\n2,3"
    When I calculate the sum
    Then the result is 6


  Scenario: input has negative numbers
    Given the input "1,-2"
    When I calculate the sum
    Then an error is raised with the message "Negatives not allowed: -2"
