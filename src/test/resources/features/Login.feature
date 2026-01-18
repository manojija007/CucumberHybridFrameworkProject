Feature: Login Functionality

Scenario: Login with valid credentials
Given User has navigated to login page
When User enter valid email address "manojija007@gmail.com" into email field
And User enter valid password "Liyanshi@107" into password field
And User click on Login button
Then Useer should get successfully logged in

Scenario: Login with Invalid credentials
Given User has navigated to login page
When User enter Invalid email address "manojj@gmail.com" into email field
And User enter invalid password "123456789" into password field
And User click on Login button 
Then User should get a proper warning message about credentials mismatch
 
Scenario: Login with valid email and invalid password
Given User has navigated to login page
When User enter valid email address "manojija007@gmail.com" into email field
And User enter invalid password "123456789" into password field
And User click on Login button
Then User should get a proper warning message about credentials mismatch

Scenario: Login with invalid email and valid password
Given User has navigated to login page
When User enter Invalid email address "manojij@gmail.com" into email field
And User enter valid password "Liyanshi@107" into password field
And User click on Login button
Then User should get a proper warning message about credentials mismatch

Scenario: Login without providing any credentials
Given User has navigated to login page
When User do not enter email address into email field
And User do not enter password into password field
And User click on Login button
Then User should get a proper warning message about credentials mismatch
