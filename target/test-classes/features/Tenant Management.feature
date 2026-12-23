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