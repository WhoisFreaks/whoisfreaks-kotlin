# DatabasesExpiringDroppedApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dbDropped**](DatabasesExpiringDroppedApi.md#dbDropped) | **GET** /v3.1/download/domainer/dropped | Dropped Domains |
| [**dbDroppedBacklinks**](DatabasesExpiringDroppedApi.md#dbDroppedBacklinks) | **GET** /v3.3/download/domainer/dropped/backlinks | Dropped With Backlinks |
| [**dbDroppedJson**](DatabasesExpiringDroppedApi.md#dbDroppedJson) | **GET** /v3.1/domains/dropped | Dropped Domains (JSON) |
| [**dbExpired**](DatabasesExpiringDroppedApi.md#dbExpired) | **GET** /v3.1/download/domainer/expired | Expiring Domains |
| [**dbExpiredCleaned**](DatabasesExpiringDroppedApi.md#dbExpiredCleaned) | **GET** /v3.1/download/domainer/expired/cleaned | Expiring Cleaned WHOIS |


<a id="dbDropped"></a>
# **dbDropped**
> java.io.File dbDropped(whois, date)

Dropped Domains

Dropped Domains. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesExpiringDroppedApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | 
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbDropped(whois, date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesExpiringDroppedApi#dbDropped")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesExpiringDroppedApi#dbDropped")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**|  | |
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

<a id="dbDroppedBacklinks"></a>
# **dbDroppedBacklinks**
> java.io.File dbDroppedBacklinks(whois, date)

Dropped With Backlinks

Dropped With Backlinks. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesExpiringDroppedApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | 
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbDroppedBacklinks(whois, date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesExpiringDroppedApi#dbDroppedBacklinks")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesExpiringDroppedApi#dbDroppedBacklinks")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**|  | [optional] |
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

<a id="dbDroppedJson"></a>
# **dbDroppedJson**
> kotlin.collections.List&lt;kotlin.String&gt; dbDroppedJson(date, tlds)

Dropped Domains (JSON)

Dropped Domains (JSON). Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesExpiringDroppedApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
val tlds : kotlin.String = tlds_example // kotlin.String | 
try {
    val result : kotlin.collections.List<kotlin.String> = apiInstance.dbDroppedJson(date, tlds)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesExpiringDroppedApi#dbDroppedJson")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesExpiringDroppedApi#dbDroppedJson")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd; omit for latest | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tlds** | **kotlin.String**|  | [optional] |

### Return type

**kotlin.collections.List&lt;kotlin.String&gt;**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="dbExpired"></a>
# **dbExpired**
> java.io.File dbExpired(whois, date)

Expiring Domains

Expiring Domains. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesExpiringDroppedApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | 
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbExpired(whois, date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesExpiringDroppedApi#dbExpired")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesExpiringDroppedApi#dbExpired")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**|  | |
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

<a id="dbExpiredCleaned"></a>
# **dbExpiredCleaned**
> java.io.File dbExpiredCleaned(date)

Expiring Cleaned WHOIS

Expiring Cleaned WHOIS. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesExpiringDroppedApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbExpiredCleaned(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesExpiringDroppedApi#dbExpiredCleaned")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesExpiringDroppedApi#dbExpiredCleaned")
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

