# SSLApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**sslLookup**](SSLApi.md#sslLookup) | **GET** /v1.0/ssl/live | SSL Certificate Lookup |
| [**sslLookupV2**](SSLApi.md#sslLookupV2) | **GET** /v2.0/ssl/live | SSL certificate lookup (v2.0) |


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
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | 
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

<a id="sslLookupV2"></a>
# **sslLookupV2**
> SslResponseV2 sslLookupV2(domainName, chain, sslRaw, format)

SSL certificate lookup (v2.0)

Real-time SSL certificates for a domain, fetched both with SNI and without SNI from the domain&#39;s IP address. 1 credit per certificate returned, or 0.5 per certificate with chain&#x3D;true.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = SSLApi()
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | Domain to fetch the certificates for
val chain : kotlin.Boolean = true // kotlin.Boolean | Set true to include the full certificate chain, up to the root.
val sslRaw : kotlin.Boolean = true // kotlin.Boolean | Set true to include the raw PEM text of the certificates.
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : SslResponseV2 = apiInstance.sslLookupV2(domainName, chain, sslRaw, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SSLApi#sslLookupV2")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SSLApi#sslLookupV2")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**| Domain to fetch the certificates for | |
| **chain** | **kotlin.Boolean**| Set true to include the full certificate chain, up to the root. | [optional] [default to false] |
| **sslRaw** | **kotlin.Boolean**| Set true to include the raw PEM text of the certificates. | [optional] [default to false] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**SslResponseV2**](SslResponseV2.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

