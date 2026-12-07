
# ReverseWhoisV3Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **status** | **kotlin.Boolean** |  |  [optional] |
| **totalRecords** | **kotlin.Long** | Approximate number of distinct matching domains |  [optional] |
| **currentPage** | **kotlin.Long** |  |  [optional] |
| **totalPages** | **kotlin.Long** |  |  [optional] |
| **hasNextPage** | **kotlin.Boolean** | True when nextPageToken is set. The page after the last full page can come back empty. |  [optional] |
| **nextPageToken** | **kotlin.String** | Pass as pageToken to get the next page |  [optional] |
| **&#x60;data&#x60;** | [**kotlin.collections.List&lt;WhoisRecordV3&gt;**](WhoisRecordV3.md) |  |  [optional] |



