# TyposquattingApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**typosquatting**](TyposquattingApi.md#typosquatting) | **GET** /v3.0/domain/typos | Typosquatting Lookup |


<a id="typosquatting"></a>
# **typosquatting**
> TyposquattingResponse typosquatting(keyword, pattern, pageToken)

Typosquatting Lookup

Find typo variants of a brand. 5 credits per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = TyposquattingApi()
val keyword : kotlin.String = keyword_example // kotlin.String | 
val pattern : kotlin.String = pattern_example // kotlin.String | 
val pageToken : kotlin.String = pageToken_example // kotlin.String | 
try {
    val result : TyposquattingResponse = apiInstance.typosquatting(keyword, pattern, pageToken)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TyposquattingApi#typosquatting")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TyposquattingApi#typosquatting")
    e.printStackTrace()
}
```

### Parameters
| **keyword** | **kotlin.String**|  | [optional] |
| **pattern** | **kotlin.String**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pageToken** | **kotlin.String**|  | [optional] |

### Return type

[**TyposquattingResponse**](TyposquattingResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

