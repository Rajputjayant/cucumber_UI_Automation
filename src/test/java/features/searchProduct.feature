Feature: Search and Place the order for Products
Scenario: Search Experience for product search in both homew and Offers page
Given User is on GreenCart Landing page 
When  user searched with shortname "Tom" and extracted actual name of product
Then  user searched for "Tom" shortname in offers page 
And validate product name in offer page matches with Landing Page