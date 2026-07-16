# DatabasesNewlyRegisteredApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dbNewlyCctld**](DatabasesNewlyRegisteredApi.md#dbNewlyCctld) | **GET** /v3.1/download/domainer/cctld | Newly Registered ccTLD (CSV) |
| [**dbNewlyCctldCleaned**](DatabasesNewlyRegisteredApi.md#dbNewlyCctldCleaned) | **GET** /v3.1/download/domainer/cctld/cleaned | Newly Registered ccTLD Cleaned WHOIS (CSV) |
| [**dbNewlyCctldJson**](DatabasesNewlyRegisteredApi.md#dbNewlyCctldJson) | **GET** /v3.1/domains/newly/cctld | Newly Registered ccTLD (JSON) |
| [**dbNewlyDns**](DatabasesNewlyRegisteredApi.md#dbNewlyDns) | **GET** /v3.1/download/domainer/newly/dns | Newly Registered With DNS |
| [**dbNewlyGtld**](DatabasesNewlyRegisteredApi.md#dbNewlyGtld) | **GET** /v3.1/download/domainer/gtld | Newly Registered gTLD (CSV) |
| [**dbNewlyGtldCleaned**](DatabasesNewlyRegisteredApi.md#dbNewlyGtldCleaned) | **GET** /v3.1/download/domainer/gtld/cleaned | Newly Registered gTLD Cleaned WHOIS (CSV) |
| [**dbNewlyGtldJson**](DatabasesNewlyRegisteredApi.md#dbNewlyGtldJson) | **GET** /v3.1/domains/newly/gtld | Newly Registered gTLD (JSON) |


<a id="dbNewlyCctld"></a>
# **dbNewlyCctld**
> java.io.File dbNewlyCctld(whois, date, tlds)

Newly Registered ccTLD (CSV)

Newly Registered ccTLD (CSV). Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesNewlyRegisteredApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | 
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
val tlds : kotlin.String = tlds_example // kotlin.String | 
try {
    val result : java.io.File = apiInstance.dbNewlyCctld(whois, date, tlds)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesNewlyRegisteredApi#dbNewlyCctld")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesNewlyRegisteredApi#dbNewlyCctld")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**|  | |
| **date** | **java.time.LocalDate**| yyyy-MM-dd; omit for latest | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tlds** | **kotlin.String**|  | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="dbNewlyCctldCleaned"></a>
# **dbNewlyCctldCleaned**
> java.io.File dbNewlyCctldCleaned(date)

Newly Registered ccTLD Cleaned WHOIS (CSV)

Newly Registered ccTLD Cleaned WHOIS (CSV). Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesNewlyRegisteredApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbNewlyCctldCleaned(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesNewlyRegisteredApi#dbNewlyCctldCleaned")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesNewlyRegisteredApi#dbNewlyCctldCleaned")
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

<a id="dbNewlyCctldJson"></a>
# **dbNewlyCctldJson**
> kotlin.collections.List&lt;kotlin.String&gt; dbNewlyCctldJson(date, tlds)

Newly Registered ccTLD (JSON)

Newly Registered ccTLD (JSON). Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesNewlyRegisteredApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
val tlds : kotlin.String = tlds_example // kotlin.String | 
try {
    val result : kotlin.collections.List<kotlin.String> = apiInstance.dbNewlyCctldJson(date, tlds)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesNewlyRegisteredApi#dbNewlyCctldJson")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesNewlyRegisteredApi#dbNewlyCctldJson")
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

<a id="dbNewlyDns"></a>
# **dbNewlyDns**
> java.io.File dbNewlyDns(date)

Newly Registered With DNS

Newly Registered With DNS. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesNewlyRegisteredApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbNewlyDns(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesNewlyRegisteredApi#dbNewlyDns")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesNewlyRegisteredApi#dbNewlyDns")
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

<a id="dbNewlyGtld"></a>
# **dbNewlyGtld**
> java.io.File dbNewlyGtld(whois, date, tlds)

Newly Registered gTLD (CSV)

Newly Registered gTLD (CSV). Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesNewlyRegisteredApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | 
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
val tlds : kotlin.String = tlds_example // kotlin.String | 
try {
    val result : java.io.File = apiInstance.dbNewlyGtld(whois, date, tlds)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesNewlyRegisteredApi#dbNewlyGtld")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesNewlyRegisteredApi#dbNewlyGtld")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**|  | |
| **date** | **java.time.LocalDate**| yyyy-MM-dd; omit for latest | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tlds** | **kotlin.String**|  | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="dbNewlyGtldCleaned"></a>
# **dbNewlyGtldCleaned**
> java.io.File dbNewlyGtldCleaned(date)

Newly Registered gTLD Cleaned WHOIS (CSV)

Newly Registered gTLD Cleaned WHOIS (CSV). Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesNewlyRegisteredApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
try {
    val result : java.io.File = apiInstance.dbNewlyGtldCleaned(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesNewlyRegisteredApi#dbNewlyGtldCleaned")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesNewlyRegisteredApi#dbNewlyGtldCleaned")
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

<a id="dbNewlyGtldJson"></a>
# **dbNewlyGtldJson**
> kotlin.collections.List&lt;kotlin.String&gt; dbNewlyGtldJson(date, tlds)

Newly Registered gTLD (JSON)

Newly Registered gTLD (JSON). Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesNewlyRegisteredApi()
val date : java.time.LocalDate = 2013-10-20 // java.time.LocalDate | yyyy-MM-dd; omit for latest
val tlds : kotlin.String = tlds_example // kotlin.String | 
try {
    val result : kotlin.collections.List<kotlin.String> = apiInstance.dbNewlyGtldJson(date, tlds)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesNewlyRegisteredApi#dbNewlyGtldJson")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesNewlyRegisteredApi#dbNewlyGtldJson")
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

