
# ContactDetailsResponse

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **domainName** | **kotlin.String** | The hostname that was looked up, lowercased, with a leading www. removed and an internationalized name in its xn-- form. |  [optional] |
| **page** | **kotlin.Int** | The page returned, starting at 1. |  [optional] |
| **totalPages** | **kotlin.Int** | Number of pages for the contacts you asked for (all types, or only the type you passed), at up to 100 contacts per page. |  [optional] |
| **totalEmails** | **kotlin.Int** | Number of emails the site has. Left out when type is phone or fax. |  [optional] |
| **totalPhones** | **kotlin.Int** | Number of phone numbers the site has. Left out when type is email or fax. |  [optional] |
| **totalFaxes** | **kotlin.Int** | Number of fax numbers the site has. Left out when type is email or phone. |  [optional] |
| **contacts** | [**kotlin.collections.List&lt;ContactDetail&gt;**](ContactDetail.md) | The site&#39;s contacts on this page. Without type, all three types are mixed in a fixed order, so paging never repeats or skips a contact. With type, they are ranked best first. |  [optional] |



