
# DnsRecordV24

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **type** | **kotlin.Int** | Numeric DNS record type: 1 A, 2 NS, 5 CNAME, 6 SOA, 12 PTR, 15 MX, 16 TXT, 28 AAAA, 99 SPF. |  [optional] |
| **dnsType** | **kotlin.String** | Record type name, e.g. A, MX, TXT |  [optional] |
| **name** | **kotlin.String** |  |  [optional] |
| **ttl** | **kotlin.Int** |  |  [optional] |
| **rawText** | **kotlin.String** | The record in zone-file format |  [optional] |
| **rRsetType** | **kotlin.Int** |  |  [optional] |
| **firstSeen** | **kotlin.String** | Date this record was first observed (yyyy-MM-dd). null for a few old records whose first day is not known |  [optional] |
| **lastSeen** | **kotlin.String** | Date this record was last observed (yyyy-MM-dd) |  [optional] |
| **singleName** | **kotlin.String** | Target host for NS, CNAME and PTR records |  [optional] |
| **address** | **kotlin.String** |  |  [optional] |
| **priority** | **kotlin.Int** |  |  [optional] |
| **exchange** | **kotlin.String** |  |  [optional] |
| **target** | **kotlin.String** |  |  [optional] |
| **strings** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  [optional] |
| **host** | **kotlin.String** |  |  [optional] |
| **admin** | **kotlin.String** |  |  [optional] |
| **serial** | **kotlin.Long** | SOA serial; values above 2^31 are common, so it is 64-bit |  [optional] |
| **refresh** | **kotlin.Int** |  |  [optional] |
| **retry** | **kotlin.Int** |  |  [optional] |
| **expire** | **kotlin.Int** |  |  [optional] |
| **minimum** | **kotlin.Int** |  |  [optional] |



