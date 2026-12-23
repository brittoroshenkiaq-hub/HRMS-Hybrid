Feature: Dashboard feature
Background:
Given Admin is on the login page 
When Admin enters the "<Email>" and "<Password>" 
And Admin click Sign in to platform console button 
Then Admin should be navigated to dashboard page "<Result>" 

Scenario Outline: Verify the Dashboard search functionality
When Admin enters "<Search>" on search field
Then Search field should be enabled 
And Matching result should be "<Result>"
Examples:
| Search       | Result       |
| Users & Roles| Success      |
| Subscription | Success      |
| jbbbbcb      | Failure      |
| 3214         | Failure      |
| *()^^^       | Failure      | 
| RSVS         | Failure      |






