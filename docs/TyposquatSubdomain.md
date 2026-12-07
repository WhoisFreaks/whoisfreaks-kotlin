
# TyposquatSubdomain

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **subdomain** | **kotlin.String** | The matching hostname. |  [optional] |
| **domain** | **kotlin.String** | The registrable domain the subdomain belongs to. |  [optional] |
| **status** | [**inline**](#Status) | Whether the subdomain is still resolving. |  [optional] |
| **firstSeen** | **kotlin.String** | Date the subdomain was first seen, in YYYY-MM-DD format. |  [optional] |
| **lastSeen** | **kotlin.String** | Date the subdomain was last seen, in YYYY-MM-DD format. |  [optional] |
| **inactiveFrom** | **kotlin.String** | Date the subdomain stopped resolving, absent while it is active. |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | active, inactive |



