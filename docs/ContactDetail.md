
# ContactDetail

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **type** | [**inline**](#Type) | What the value is. |  [optional] |
| **&#x60;value&#x60;** | **kotlin.String** | The email address in lowercase, or the phone or fax number in E.164 form. |  [optional] |
| **sourcePage** | [**java.net.URI**](java.net.URI.md) | A page of the site the value was found on. |  [optional] |
| **firstSeen** | [**java.time.LocalDate**](java.time.LocalDate.md) | Date of the first crawl the value was seen in. |  [optional] |
| **lastSeen** | [**java.time.LocalDate**](java.time.LocalDate.md) | Date of the latest crawl the value was seen in. An old date means the site may no longer show it. |  [optional] |


<a id="Type"></a>
## Enum: type
| Name | Value |
| ---- | ----- |
| type | email, phone, fax |



