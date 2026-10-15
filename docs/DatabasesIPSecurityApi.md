# DatabasesIPSecurityApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dbIpSecurity**](DatabasesIPSecurityApi.md#dbIpSecurity) | **GET** /v3.3/download/snapshot/ip/security | IP Security Snapshot |
| [**dbIpSecurityStatus**](DatabasesIPSecurityApi.md#dbIpSecurityStatus) | **GET** /v3.3/status/snapshot/ip/security | IP Security Snapshot Status |


<a id="dbIpSecurity"></a>
# **dbIpSecurity**
> java.io.File dbIpSecurity(date)

IP Security Snapshot

IP Security Snapshot. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesIPSecurityApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | 
try {
    val result : java.io.File = apiInstance.dbIpSecurity(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesIPSecurityApi#dbIpSecurity")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesIPSecurityApi#dbIpSecurity")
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

<a id="dbIpSecurityStatus"></a>
# **dbIpSecurityStatus**
> SnapshotStatus dbIpSecurityStatus()

IP Security Snapshot Status

IP Security Snapshot Status. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesIPSecurityApi()
try {
    val result : SnapshotStatus = apiInstance.dbIpSecurityStatus()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesIPSecurityApi#dbIpSecurityStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesIPSecurityApi#dbIpSecurityStatus")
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

