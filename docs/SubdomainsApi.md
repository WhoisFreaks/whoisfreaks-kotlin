# SubdomainsApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**subdomains**](SubdomainsApi.md#subdomains) | **GET** /v1.0/subdomains | Subdomains Lookup |


<a id="subdomains"></a>
# **subdomains**
> SubdomainsResponse subdomains(domain, after, before, status, page, format)

Subdomains Lookup

All subdomains including nested. 2 credits per query.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = SubdomainsApi()
val domain : kotlin.String = whoisfreaks.com // kotlin.String | 
val after : java.time.LocalDate = 2026-01-01 // java.time.LocalDate | 
val before : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | 
val status : kotlin.String = status_example // kotlin.String | 
val page : kotlin.Int = 1 // kotlin.Int | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : SubdomainsResponse = apiInstance.subdomains(domain, after, before, status, page, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SubdomainsApi#subdomains")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SubdomainsApi#subdomains")
    e.printStackTrace()
}
```

### Parameters
| **domain** | **kotlin.String**|  | |
| **after** | **java.time.LocalDate**|  | [optional] |
| **before** | **java.time.LocalDate**|  | [optional] |
| **status** | **kotlin.String**|  | [optional] [enum: active, inactive] |
| **page** | **kotlin.Int**|  | [optional] [default to 1] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**SubdomainsResponse**](SubdomainsResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

