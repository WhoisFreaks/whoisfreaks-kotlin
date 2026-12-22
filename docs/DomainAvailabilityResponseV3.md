
# DomainAvailabilityResponseV3

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **domain** | **kotlin.String** |  |  [optional] |
| **availability** | **kotlin.String** | AVAILABLE, UNAVAILABLE or UNKNOWN (the lookup failed) |  [optional] |
| **lifecycleStage** | **kotlin.String** | UNAVAILABLE domains only: registered, expired, redemption, pending_delete or restricted. See DomainAvailabilityItemV3. |  [optional] |
| **expiryDate** | **kotlin.String** | UNAVAILABLE domains only. The expiry date from the live WHOIS record. |  [optional] |
| **domainStatus** | **kotlin.collections.List&lt;kotlin.String&gt;** | UNAVAILABLE domains only. The record&#39;s status codes, in lower case. |  [optional] |
| **message** | **kotlin.String** | Restricted when the registry&#39;s WHOIS reports the name as reserved or blocked. |  [optional] |
| **domainAvailableResponse** | [**kotlin.collections.List&lt;DomainAvailabilityItemV3&gt;**](DomainAvailabilityItemV3.md) | Returned instead of domain and availability when sug&#x3D;true. |  [optional] |



