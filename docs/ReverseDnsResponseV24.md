
# ReverseDnsResponseV24

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **totalRecords** | **kotlin.Int** | Matching records. When totalRecordsCapped is true this is the cap, not the real total. |  [optional] |
| **totalRecordsCapped** | **kotlin.Boolean** | True when counting stopped at the 10,000 cap, so the real total is higher. Present from v2.3 onwards. |  [optional] |
| **totalPages** | **kotlin.Int** |  |  [optional] |
| **currentPage** | **kotlin.Int** |  |  [optional] |
| **reverseDnsRecords** | [**kotlin.collections.List&lt;DnsEntryV24&gt;**](DnsEntryV24.md) |  |  [optional] |



