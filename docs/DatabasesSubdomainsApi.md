# DatabasesSubdomainsApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dbSubdomainsDaily**](DatabasesSubdomainsApi.md#dbSubdomainsDaily) | **GET** /v3.2/download/dbupdate/daily/subdomains | Subdomains Daily |
| [**dbSubdomainsMonthly**](DatabasesSubdomainsApi.md#dbSubdomainsMonthly) | **GET** /v3.2/download/dbupdate/monthly/subdomains | Subdomains Monthly |
| [**dbSubdomainsWeekly**](DatabasesSubdomainsApi.md#dbSubdomainsWeekly) | **GET** /v3.2/download/dbupdate/weekly/subdomains | Subdomains Weekly |


<a id="dbSubdomainsDaily"></a>
# **dbSubdomainsDaily**
> java.io.File dbSubdomainsDaily(date)

Subdomains Daily

Subdomains Daily. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesSubdomainsApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbSubdomainsDaily(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesSubdomainsApi#dbSubdomainsDaily")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesSubdomainsApi#dbSubdomainsDaily")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **date** | **java.time.LocalDate**| yyyy-MM-dd; omit for latest | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="dbSubdomainsMonthly"></a>
# **dbSubdomainsMonthly**
> java.io.File dbSubdomainsMonthly(date)

Subdomains Monthly

Subdomains Monthly. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesSubdomainsApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbSubdomainsMonthly(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesSubdomainsApi#dbSubdomainsMonthly")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesSubdomainsApi#dbSubdomainsMonthly")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **date** | **java.time.LocalDate**| yyyy-MM-dd; omit for latest | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="dbSubdomainsWeekly"></a>
# **dbSubdomainsWeekly**
> java.io.File dbSubdomainsWeekly(date)

Subdomains Weekly

Subdomains Weekly. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesSubdomainsApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbSubdomainsWeekly(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesSubdomainsApi#dbSubdomainsWeekly")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesSubdomainsApi#dbSubdomainsWeekly")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **date** | **java.time.LocalDate**| yyyy-MM-dd; omit for latest | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

