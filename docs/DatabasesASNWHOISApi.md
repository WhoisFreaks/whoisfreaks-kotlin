# DatabasesASNWHOISApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dbAsnWhois**](DatabasesASNWHOISApi.md#dbAsnWhois) | **GET** /v3.3/download/snapshot/asn/whois | ASN WHOIS Snapshot |
| [**dbAsnWhoisStatus**](DatabasesASNWHOISApi.md#dbAsnWhoisStatus) | **GET** /v3.3/status/snapshot/asn/whois | ASN WHOIS Snapshot Status |


<a id="dbAsnWhois"></a>
# **dbAsnWhois**
> java.io.File dbAsnWhois(date)

ASN WHOIS Snapshot

ASN WHOIS Snapshot. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesASNWHOISApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | 
try {
    val result : java.io.File = apiInstance.dbAsnWhois(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesASNWHOISApi#dbAsnWhois")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesASNWHOISApi#dbAsnWhois")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **date** | **java.time.LocalDate**|  | |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="dbAsnWhoisStatus"></a>
# **dbAsnWhoisStatus**
> SnapshotStatus dbAsnWhoisStatus()

ASN WHOIS Snapshot Status

ASN WHOIS Snapshot Status. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesASNWHOISApi()
try {
    val result : SnapshotStatus = apiInstance.dbAsnWhoisStatus()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesASNWHOISApi#dbAsnWhoisStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesASNWHOISApi#dbAsnWhoisStatus")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**SnapshotStatus**](SnapshotStatus.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

