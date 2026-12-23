Feature: Tenant Management feature

Background:
Given Admin is on the Tenant Management page
Then Tenant Management page heading should be displayed

Scenario Outline: Verify Add New Tenant Company Information functionality

When Admin clicks Add New Tenant button
Then Add New Tenant popup should be displayed
And Add New Tenant popup title should be "<PopupTitle>"
And Company Information heading should be "<CompanyHeading>"

Then Company Legal Name field should be displayed
And Company Legal Name field should be enabled
When Admin enters Company Legal Name as "<CompanyName>"
Then Company Legal Name should be equal to "<CompanyName>"

Then Domain Subdomain field should be displayed
And Domain Subdomain field should be enabled
When Admin enters Domain Subdomain as "<Domain>"
Then Domain Subdomain should be equal to "<Domain>"

Then Country dropdown should be displayed
And Country dropdown should be enabled
When Admin selects Country as "<Country>"
Then Selected Country should be equal to "<Country>"

Then Tenant Code field should be displayed
And Tenant Code field should be enabled
When Admin enters Tenant Code as "<TenantCode>"
Then Tenant Code should be equal to "<TenantCode>"

Then Industry dropdown should be displayed
And Industry dropdown should be enabled
When Admin selects Industry as "<Industry>"
Then Selected Industry should be equal to "<Industry>"

Then Next Step button should be displayed
And Next Step button should be enabled
When Admin clicks Next Step button
Then Contact step should be displayed

Examples:
| PopupTitle   | CompanyHeading        	  | CompanyName           | Domain             | Country       | TenantCode | Industry              |
|Add New Tenant| 1. Company Information   | Volvo Private limited | Accounts & Finance | United States | TEST12345  | Technology & Software |


Scenario Outline: Verify Add New Tenant end-to-end functionality

    Then Contact & Regional Settings heading should be "<ContactHeading>

    Then Official Company Email field should be displayed
    And Official Company Email field should be enabled
    And Official Company Email field placeholder should be "<EmailPlaceholder>"
    When Admin enters Official Company Email as "<CompanyEmail>"
    Then Official Company Email should be equal to "<CompanyEmail>"

    Then Currency dropdown should be displayed
    And Currency dropdown should be enabled
    And Currency dropdown should contain available options
    When Admin selects Currency as "<Currency>"
    Then Selected Currency should be equal to "<Currency>"

    Then Company Phone field should be displayed
    And Company Phone field should be enabled
    And Company Phone field placeholder should be "<PhonePlaceholder>"
    When Admin enters Company Phone as "<CompanyPhone>"
    Then Company Phone should be equal to "<CompanyPhone>"

    Then Timezone dropdown should be displayed
    And Timezone dropdown should be enabled
    And Timezone dropdown should contain available options
    When Admin selects Timezone as "<Timezone>"
    Then Selected Timezone should be equal to "<Timezone>"

    Then Next Step button should be displayed
    And Next Step button should be enabled
    When Admin clicks Next Step button
    Then Initial Tenant Administrator Setup heading should be "<AdminSetupHeading>"


    Then Initial Password field should be displayed
    And Initial Password field should be enabled
    And Initial Password field should mask entered characters
    When Admin enters Initial Password as "<InitialPassword>"
    Then Initial Password field should accept the entered password

    Then Next Step button should be displayed
    And Next Step button should be enabled
    When Admin clicks Next Step button
    Then Multi-Tenant Database Strategy & Subscription heading should be "<DatabaseHeading>"

    Then Shared Database Standard card should be displayed
    And Shared Database Standard card should be enabled

    Then Separate Dedicated Database card should be displayed
    And Separate Dedicated Database card should be enabled

    When Admin selects Database Strategy as "<DatabaseStrategy>"
    Then Selected Database Strategy should be equal to "<DatabaseStrategy>"

    Then Plan dropdown should be displayed
    And Plan dropdown should be enabled
    And Plan dropdown should contain available options
    When Admin selects Plan as "<Plan>"
    Then Selected Plan should be equal to "<Plan>"

    Then Billing Cycle dropdown should be displayed
    And Billing Cycle dropdown should be enabled
    And Billing Cycle dropdown should contain available options
    When Admin selects Billing Cycle as "<BillingCycle>"
    Then Selected Billing Cycle should be equal to "<BillingCycle>"

    Then Employee Licenses field should be displayed
    And Employee Licenses field should be enabled
    When Admin enters Employee Licenses as "<EmployeeLicenses>"
    Then Employee Licenses should be equal to "<EmployeeLicenses>"

    Then Next Step button should be displayed
    And Next Step button should be enabled
    When Admin clicks Next Step button
    Then Module & Feature Permissions heading should be "<ModuleHeading>"

    Then all configured module cards should be displayed
    And all module cards should be enabled

    When Admin selects the following modules "<SelectedModules>"
    Then the selected modules should be "<SelectedModules>"

    And the remaining module cards should be unselected

    Then Provision Tenant button should be displayed
    And Provision Tenant button should be enabled

    When Admin clicks Provision Tenant button
    Then Tenant provisioning result should be displayed as "<ExpectedResult>"




