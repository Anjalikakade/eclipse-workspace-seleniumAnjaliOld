
Feature: Verify if Add Place API run Successfully

 @Addplace
  Scenario Outline: Google Map Scenario
    Given Add paylod to the body "<name>" "<Address>" "<Language>"
    When User calls "AddplaceAPI" with "POST" method
    Then API calls got sucess with Status code 200
    And "status" in resone body is "OK"
    And "scope" in resone body is "APP"
    And verify PlaceID created map to "<name>" by "getplaceAPI"
    
    Examples:
			|name   |Address                   | Language|
			|Anjali |29, side layout, cohen 09 |French-IN |
		#	|Shankar |29, side layout, India 09 |English |

 @DeletePlace
Scenario: Delete place from google
    Given Add Delete Paylod 
    When User calls "deletePlace" with "POST" method
    Then API calls got sucess with Status code 200
    And "status" in resone body is "OK"