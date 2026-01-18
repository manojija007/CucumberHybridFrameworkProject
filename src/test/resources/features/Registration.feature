Feature: Registration functionality

Scenario: User create account with only mandatory fields
Given User navigate to Register account page
When User enters the below fields
|firstName|Manoj|
|lastName|kumar|
|email|manojija007@gmail.com|
|telephone|9566504567|
|password|12345|
And User select privacy policy
And User click on continue button
Then User account should get created succesfully

Scenario: User create account with all fields
Given User navigate to Register account page
When User enters the below fields
|firstName|Manoj|
|lastName|kumar|
|email|manojija@gmail.com|
|telephone|9566509567|
|password|12345|
And User select Yes for Newsletter
And User select privacy policy
And User click on continue button
Then User account should get created succesfully

Scenario: User create duplicate account
Given User navigate to Register account page
When User enters the below fields
|firstName|Manoj|
|lastName|kumar|
|email|manojija007@gmail.com|
|telephone|9566504767|
|password|12345|
And User select Yes for Newsletter
And User select privacy policy
And User click on continue button
Then User should get a proper warning message about duplicate email

Scenario: User creates an account without filling any details
Given User navigate to Register account page
When User dont enter any details into fields
And User click on continue button
Then User should get proper warning messages for every mandatory field