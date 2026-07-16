# DatabasesIPWHOISApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dbIpWhois**](DatabasesIPWHOISApi.md#dbIpWhois) | **GET** /v3.3/download/snapshot/ip/whois | IP WHOIS Snapshot |
| [**dbIpWhoisStatus**](DatabasesIPWHOISApi.md#dbIpWhoisStatus) | **GET** /v3.3/status/snapshot/ip/whois | IP WHOIS Snapshot Status |


<a id="dbIpWhois"></a>
# **dbIpWhois**
> java.io.File dbIpWhois(date)

IP WHOIS Snapshot

IP WHOIS Snapshot. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesIPWHOISApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | 
try {
    val result : java.io.File = apiInstance.dbIpWhois(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesIPWHOISApi#dbIpWhois")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesIPWHOISApi#dbIpWhois")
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

<a id="dbIpWhoisStatus"></a>
# **dbIpWhoisStatus**
> SnapshotStatus dbIpWhoisStatus()

IP WHOIS Snapshot Status

IP WHOIS Snapshot Status. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesIPWHOISApi()
try {
    val result : SnapshotStatus = apiInstance.dbIpWhoisStatus()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesIPWHOISApi#dbIpWhoisStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesIPWHOISApi#dbIpWhoisStatus")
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

