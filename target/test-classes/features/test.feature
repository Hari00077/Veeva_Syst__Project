Feature: Amazon Flow
Scenario: Search and Add
Given user is on homepage
When user searches iphone
Then results should appear
When user adds product to cart
Then cart should update