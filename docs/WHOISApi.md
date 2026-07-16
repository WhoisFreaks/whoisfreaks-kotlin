# WHOISApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bulkWhois**](WHOISApi.md#bulkWhois) | **POST** /v2.0/bulkwhois/live | Bulk WHOIS Lookup |
| [**whoisHistory**](WHOISApi.md#whoisHistory) | **GET** /v2.0/whois/history | Historical WHOIS records for a domain |
| [**whoisLive**](WHOISApi.md#whoisLive) | **GET** /v2.0/whois/live | Live WHOIS Lookup |
| [**whoisReverse**](WHOISApi.md#whoisReverse) | **GET** /v2.0/whois/reverse | Reverse WHOIS lookup by keyword |


<a id="bulkWhois"></a>
# **bulkWhois**
> BulkWhoisResponse bulkWhois(bulkWhoisRequest, format)

Bulk WHOIS Lookup

Up to 100 domains in one request. 1 credit per successful domain.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = WHOISApi()
val bulkWhoisRequest : BulkWhoisRequest =  // BulkWhoisRequest | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : BulkWhoisResponse = apiInstance.bulkWhois(bulkWhoisRequest, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WHOISApi#bulkWhois")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WHOISApi#bulkWhois")
    e.printStackTrace()
}
```

### Parameters
| **bulkWhoisRequest** | [**BulkWhoisRequest**](BulkWhoisRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**BulkWhoisResponse**](BulkWhoisResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="whoisHistory"></a>
# **whoisHistory**
> WhoisHistoricalResponse whoisHistory(domainName, page, format)

Historical WHOIS records for a domain

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = WHOISApi()
val domainName : kotlin.String = domainName_example // kotlin.String | Domain to fetch historical WHOIS records for
val page : kotlin.Int = 56 // kotlin.Int | Page number
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : WhoisHistoricalResponse = apiInstance.whoisHistory(domainName, page, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WHOISApi#whoisHistory")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WHOISApi#whoisHistory")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**| Domain to fetch historical WHOIS records for | |
| **page** | **kotlin.Int**| Page number | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [enum: json, xml] |

### Return type

[**WhoisHistoricalResponse**](WhoisHistoricalResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="whoisLive"></a>
# **whoisLive**
> WhoisResponse whoisLive(domainName, format)

Live WHOIS Lookup

Real-time WHOIS lookup from authoritative servers. Cost 1 credit.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = WHOISApi()
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : WhoisResponse = apiInstance.whoisLive(domainName, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WHOISApi#whoisLive")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WHOISApi#whoisLive")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**WhoisResponse**](WhoisResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="whoisReverse"></a>
# **whoisReverse**
> ReverseWhoisResponse whoisReverse(keyword, page, format)

Reverse WHOIS lookup by keyword

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = WHOISApi()
val keyword : kotlin.String = keyword_example // kotlin.String | Keyword to search across WHOIS records
val page : kotlin.Int = 56 // kotlin.Int | Page number
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : ReverseWhoisResponse = apiInstance.whoisReverse(keyword, page, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WHOISApi#whoisReverse")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WHOISApi#whoisReverse")
    e.printStackTrace()
}
```

### Parameters
| **keyword** | **kotlin.String**| Keyword to search across WHOIS records | |
| **page** | **kotlin.Int**| Page number | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [enum: json, xml] |

### Return type

[**ReverseWhoisResponse**](ReverseWhoisResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

