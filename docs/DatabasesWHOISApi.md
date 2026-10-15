# DatabasesWHOISApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dbWhoisDaily**](DatabasesWHOISApi.md#dbWhoisDaily) | **GET** /v3.3/download/dbupdate/daily/domains/whois | WHOIS Database Daily |
| [**dbWhoisMonthly**](DatabasesWHOISApi.md#dbWhoisMonthly) | **GET** /v3.3/download/dbupdate/monthly/domains/whois | WHOIS Database Monthly |
| [**dbWhoisWeekly**](DatabasesWHOISApi.md#dbWhoisWeekly) | **GET** /v3.3/download/dbupdate/weekly/domains/whois | WHOIS Database Weekly |


<a id="dbWhoisDaily"></a>
# **dbWhoisDaily**
> java.io.File dbWhoisDaily(date)

WHOIS Database Daily

WHOIS Database Daily. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesWHOISApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbWhoisDaily(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesWHOISApi#dbWhoisDaily")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesWHOISApi#dbWhoisDaily")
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

<a id="dbWhoisMonthly"></a>
# **dbWhoisMonthly**
> java.io.File dbWhoisMonthly(date)

WHOIS Database Monthly

WHOIS Database Monthly. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesWHOISApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbWhoisMonthly(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesWHOISApi#dbWhoisMonthly")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesWHOISApi#dbWhoisMonthly")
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

<a id="dbWhoisWeekly"></a>
# **dbWhoisWeekly**
> java.io.File dbWhoisWeekly(date)

WHOIS Database Weekly

WHOIS Database Weekly. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesWHOISApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbWhoisWeekly(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesWHOISApi#dbWhoisWeekly")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesWHOISApi#dbWhoisWeekly")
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

