# DatabasesDNSApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dbDnsDaily**](DatabasesDNSApi.md#dbDnsDaily) | **GET** /v3.2/download/dbupdate/daily/dns | DNS Database Daily |
| [**dbDnsMonthly**](DatabasesDNSApi.md#dbDnsMonthly) | **GET** /v3.2/download/dbupdate/monthly/dns | DNS Database Monthly |
| [**dbDnsWeekly**](DatabasesDNSApi.md#dbDnsWeekly) | **GET** /v3.2/download/dbupdate/weekly/dns | DNS Database Weekly |


<a id="dbDnsDaily"></a>
# **dbDnsDaily**
> java.io.File dbDnsDaily(date)

DNS Database Daily

DNS Database Daily. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesDNSApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbDnsDaily(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesDNSApi#dbDnsDaily")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesDNSApi#dbDnsDaily")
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

<a id="dbDnsMonthly"></a>
# **dbDnsMonthly**
> java.io.File dbDnsMonthly(date)

DNS Database Monthly

DNS Database Monthly. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesDNSApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbDnsMonthly(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesDNSApi#dbDnsMonthly")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesDNSApi#dbDnsMonthly")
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

<a id="dbDnsWeekly"></a>
# **dbDnsWeekly**
> java.io.File dbDnsWeekly(date)

DNS Database Weekly

DNS Database Weekly. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesDNSApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbDnsWeekly(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesDNSApi#dbDnsWeekly")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesDNSApi#dbDnsWeekly")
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

