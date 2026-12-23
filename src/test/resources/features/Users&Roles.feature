Feature: Users & Roles
 Background:
   Given the Super Admin is logged in to the HRMS Platform


  Scenario: Verify User Directory page heading and search
    When the Users & Roles section is accessible
    And the Super Admin opens User Directory
    Then the User Directory page heading should be displayed
    And the search field should be displayed
    And the All status filter should display the default status 

 Scenario Outline: Verify platform user creation with valid and invalid data

    Given the Super Admin is on User Directory
    When the Super Admin clicks Add Platform User
    Then the Add Platform User popup should open
    When the Super Admin enters the Email Address "<Email>"
    And the Super Admin enters the Initial Password "<Password>"
    And the Super Admin enters the Phone Number "<Phone>"
    And the Super Admin selects the Assigned Role "<Role>"
    And clicks Create User
    Then the user creation result should be "<Expected>"

Examples:
    | Email                  | Password       | Phone      | Role          | Expected       |
    | billingadmin           | Billing@123    | 8899876543 | BILLING_ADMIN | InvalidEmail   |
    | billing2@hrms.com      | short          | 8899876543 | BILLING_ADMIN | InvalidPassword|
    | billing3@hrms.com      |                | 8899876543 | BILLING_ADMIN | EmptyPassword  |
    | billingadmin@hrms.com  | Billing@123    | 8899876543 | BILLING_ADMIN | Valid          |

  
Scenario Outline: Create a platform role with valid details

    Given the Super Admin is on Role Management
    When the Super Admin clicks Create Platform Role
    Then the Create Platform Role popup should be displayed
    When the Super Admin enters the Role Name "<RoleName>"
    And the Super Admin enters the Description "<Description>"
    And the Super Admin selects the Permission "<Permission>"
    And the Super Admin clicks Save Role
    Then the error notification should display "<ExpectedMessage>"  

Examples:
    | RoleName       | Description          | Permission          |  ExpectedMessage |
    | ACCOUNTS_AUDIT | Accounts			    | platform_audit.read |  Failed to fetch |


  Scenario: Verify Role Management tabs and counts
    Given the Super Admin is on Role Management
    Then all available tabs should be displayed
    