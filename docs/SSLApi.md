# SSLApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**sslLookup**](SSLApi.md#sslLookup) | **GET** /v1.0/ssl/live | SSL Certificate Lookup |


<a id="sslLookup"></a>
# **sslLookup**
> SslResponse sslLookup(domainName, chain, sslRaw, format)

SSL Certificate Lookup

Real-time SSL cert with optional chain.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = SSLApi()
val domainName : kotlin.String = domainName_example // kotlin.String | 
val chain : kotlin.Boolean = true // kotlin.Boolean | 
val sslRaw : kotlin.Boolean = true // kotlin.Boolean | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : SslResponse = apiInstance.sslLookup(domainName, chain, sslRaw, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SSLApi#sslLookup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SSLApi#sslLookup")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**|  | |
| **chain** | **kotlin.Boolean**|  | [optional] [default to false] |
| **sslRaw** | **kotlin.Boolean**|  | [optional] [default to false] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**SslResponse**](SslResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

