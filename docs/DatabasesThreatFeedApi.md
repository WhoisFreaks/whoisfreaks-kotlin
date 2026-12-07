# DatabasesThreatFeedApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**downloadThreatFeedMalware**](DatabasesThreatFeedApi.md#downloadThreatFeedMalware) | **GET** /v3.4/download/threat-feed/malware | Download the daily malware threat feed (CSV) |
| [**downloadThreatFeedMalwareSample**](DatabasesThreatFeedApi.md#downloadThreatFeedMalwareSample) | **GET** /v3.4/download/threat-feed/malware/sample | Download a sample of the malware threat feed (CSV) |
| [**downloadThreatFeedPhishing**](DatabasesThreatFeedApi.md#downloadThreatFeedPhishing) | **GET** /v3.4/download/threat-feed/phishing | Download the daily phishing threat feed (CSV) |
| [**downloadThreatFeedPhishingSample**](DatabasesThreatFeedApi.md#downloadThreatFeedPhishingSample) | **GET** /v3.4/download/threat-feed/phishing/sample | Download a sample of the phishing threat feed (CSV) |
| [**downloadThreatFeedSpam**](DatabasesThreatFeedApi.md#downloadThreatFeedSpam) | **GET** /v3.4/download/threat-feed/spam | Download the daily spam threat feed (CSV) |
| [**downloadThreatFeedSpamSample**](DatabasesThreatFeedApi.md#downloadThreatFeedSpamSample) | **GET** /v3.4/download/threat-feed/spam/sample | Download a sample of the spam threat feed (CSV) |


<a id="downloadThreatFeedMalware"></a>
# **downloadThreatFeedMalware**
> java.io.File downloadThreatFeedMalware(date)

Download the daily malware threat feed (CSV)

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesThreatFeedApi()
val date : kotlin.String = 2026-10-01 // kotlin.String | Feed date (yyyy-MM-dd); omit for the full dump of the feed
try {
    val result : java.io.File = apiInstance.downloadThreatFeedMalware(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesThreatFeedApi#downloadThreatFeedMalware")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesThreatFeedApi#downloadThreatFeedMalware")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **date** | **kotlin.String**| Feed date (yyyy-MM-dd); omit for the full dump of the feed | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="downloadThreatFeedMalwareSample"></a>
# **downloadThreatFeedMalwareSample**
> java.io.File downloadThreatFeedMalwareSample()

Download a sample of the malware threat feed (CSV)

Downloads a fixed sample of the malware threat feed. No API key and no date are needed.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesThreatFeedApi()
try {
    val result : java.io.File = apiInstance.downloadThreatFeedMalwareSample()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesThreatFeedApi#downloadThreatFeedMalwareSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesThreatFeedApi#downloadThreatFeedMalwareSample")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**java.io.File**](java.io.File.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="downloadThreatFeedPhishing"></a>
# **downloadThreatFeedPhishing**
> java.io.File downloadThreatFeedPhishing(date)

Download the daily phishing threat feed (CSV)

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesThreatFeedApi()
val date : kotlin.String = 2026-10-01 // kotlin.String | Feed date (yyyy-MM-dd); omit for the full dump of the feed
try {
    val result : java.io.File = apiInstance.downloadThreatFeedPhishing(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesThreatFeedApi#downloadThreatFeedPhishing")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesThreatFeedApi#downloadThreatFeedPhishing")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **date** | **kotlin.String**| Feed date (yyyy-MM-dd); omit for the full dump of the feed | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="downloadThreatFeedPhishingSample"></a>
# **downloadThreatFeedPhishingSample**
> java.io.File downloadThreatFeedPhishingSample()

Download a sample of the phishing threat feed (CSV)

Downloads a fixed sample of the phishing threat feed. No API key and no date are needed.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesThreatFeedApi()
try {
    val result : java.io.File = apiInstance.downloadThreatFeedPhishingSample()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesThreatFeedApi#downloadThreatFeedPhishingSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesThreatFeedApi#downloadThreatFeedPhishingSample")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**java.io.File**](java.io.File.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="downloadThreatFeedSpam"></a>
# **downloadThreatFeedSpam**
> java.io.File downloadThreatFeedSpam(date)

Download the daily spam threat feed (CSV)

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesThreatFeedApi()
val date : kotlin.String = 2026-10-01 // kotlin.String | Feed date (yyyy-MM-dd); omit for the full dump of the feed
try {
    val result : java.io.File = apiInstance.downloadThreatFeedSpam(date)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesThreatFeedApi#downloadThreatFeedSpam")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesThreatFeedApi#downloadThreatFeedSpam")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **date** | **kotlin.String**| Feed date (yyyy-MM-dd); omit for the full dump of the feed | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

<a id="downloadThreatFeedSpamSample"></a>
# **downloadThreatFeedSpamSample**
> java.io.File downloadThreatFeedSpamSample()

Download a sample of the spam threat feed (CSV)

Downloads a fixed sample of the spam threat feed. No API key and no date are needed.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesThreatFeedApi()
try {
    val result : java.io.File = apiInstance.downloadThreatFeedSpamSample()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesThreatFeedApi#downloadThreatFeedSpamSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesThreatFeedApi#downloadThreatFeedSpamSample")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**java.io.File**](java.io.File.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, application/json

