# DatabasesIPGeolocationApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dbIpCity**](DatabasesIPGeolocationApi.md#dbIpCity) | **GET** /v3.3/download/snapshot/ip/city | IP to City Snapshot |
| [**dbIpCityStatus**](DatabasesIPGeolocationApi.md#dbIpCityStatus) | **GET** /v3.3/status/snapshot/ip/city | IP to City Snapshot Status |
| [**dbIpCountry**](DatabasesIPGeolocationApi.md#dbIpCountry) | **GET** /v3.3/download/snapshot/ip/country | IP to Country Snapshot |
| [**dbIpCountryStatus**](DatabasesIPGeolocationApi.md#dbIpCountryStatus) | **GET** /v3.3/status/snapshot/ip/country | IP to Country Snapshot Status |


<a id="dbIpCity"></a>
# **dbIpCity**
> java.io.File dbIpCity(date)

IP to City Snapshot

IP to City Snapshot. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesIPGeolocationApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | 
try {
    val result : java.io.File = apiInstance.dbIpCity(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesIPGeolocationApi#dbIpCity")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesIPGeolocationApi#dbIpCity")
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

<a id="dbIpCityStatus"></a>
# **dbIpCityStatus**
> SnapshotStatus dbIpCityStatus()

IP to City Snapshot Status

IP to City Snapshot Status. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesIPGeolocationApi()
try {
    val result : SnapshotStatus = apiInstance.dbIpCityStatus()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesIPGeolocationApi#dbIpCityStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesIPGeolocationApi#dbIpCityStatus")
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

<a id="dbIpCountry"></a>
# **dbIpCountry**
> java.io.File dbIpCountry(date)

IP to Country Snapshot

IP to Country Snapshot. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesIPGeolocationApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | 
try {
    val result : java.io.File = apiInstance.dbIpCountry(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesIPGeolocationApi#dbIpCountry")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesIPGeolocationApi#dbIpCountry")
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

<a id="dbIpCountryStatus"></a>
# **dbIpCountryStatus**
> SnapshotStatus dbIpCountryStatus()

IP to Country Snapshot Status

IP to Country Snapshot Status. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesIPGeolocationApi()
try {
    val result : SnapshotStatus = apiInstance.dbIpCountryStatus()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesIPGeolocationApi#dbIpCountryStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesIPGeolocationApi#dbIpCountryStatus")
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

