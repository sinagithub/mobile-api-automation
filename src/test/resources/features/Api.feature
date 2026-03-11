Feature: Api cases are tested

  @apiCase1 @api
  Scenario: Access token is gathered successfully from login api with user credentials
    When The user gets users list from users api
    And Username and password extracted for the first user from users response
    When Login request is made to Login Api with extracted credentials
    Then Access token returned from api and successfully stored

  @apiCase2 @api
  Scenario Outline: Products response contains exact number of items as specified in limit value in response
    Given User gets access token from login api
    When Request is made to products api to gather all products with limit <limit>
    Then Products response contains exact number of items specified in limit
    Examples:
      | limit |
      | 5     |
      | 0     |

  @apiCase3 @api
  Scenario: First products title is updated then product deleted
    Given User gets access token from login api
    And Request is made to products api to gather first products id
    When Request is made to update product title of the first product
    Then Product title updated successfully
    And Product deleted successfully
