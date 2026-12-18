@Functional @Smoke @Regression
Feature: Login function test
#Backgroud: 

@Positive @Negative @TC_NO_JIRA
Scenario Outline: As a Used,need to test login function with credentials
Given Open the browser
And  Go to application
When use able to go login page
And put user "<User>"
And put password "<Password>"
And click login btn
Then user able to validate login success or fail based on "<User>" and "<Password>"
Then close all browser
Examples:

|User|Password|
|USER_Valid|PASSWORD_Valid|
|USER_invalid|PASSWORD_Valid|
|USER_Valid|PASSWORD_invalid|
|USER_invalid|PASSWORD_invalid|
|USER_null|PASSWORD_Valid|
|USER_Valid|PASSWORD_null|
|USER_null|PASSWORD_null|
