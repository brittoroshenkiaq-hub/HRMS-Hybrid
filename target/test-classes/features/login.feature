Feature: Login feature
Background:
Given Admin is on the login page
Scenario: Verify the login page heading is displayed correctly
Then Admin should be able to view appropriate login page heading


Scenario Outline: Verify the login with valid and Invalid credentials 
When Admin enters the "<Email>" and "<Password>" 
And Admin click Sign in to platform console button 
Then Admin should be navigated to dashboard page "<Result>" 
Examples:
| Email               | Password        | Result               |
| superadmin@         | SuperAdmin@123! | EmailToastMessage    |
| superadmin@hrms     | SuperAdmin@123! | EmailToastMessage    |
| Invalid             | SuperAdmin@123! | EmailToastMessage    |
| superadmin@hrms.com | Invalid         | InvalidMessage       |
| superadmin@hrms.com | 23456           | InvalidMessage       |
| admin@hrms.com      | abcd            | InvalidMessage       |
| 2345                | Invalid         | EmailToastMessage    |
|                     | SuperAdmin@123! | EmailToastMessage    |
| superadmin@hrms.com |                 | PasswordToastMessage |
| superadmin@hrms.com | SuperAdmin@123! | Success              |


 
 