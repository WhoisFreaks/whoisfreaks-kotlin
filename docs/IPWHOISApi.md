# IPWHOISApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**ipWhois**](IPWHOISApi.md#ipWhois) | **GET** /v1.0/ip-whois | IP WHOIS Lookup |


<a id="ipWhois"></a>
# **ipWhois**
> IpWhoisResponse ipWhois(ip, format)

IP WHOIS Lookup

WHOIS for an IP address. 1 credit.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = IPWHOISApi()
val ip : kotlin.String = ip_example // kotlin.String | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : IpWhoisResponse = apiInstance.ipWhois(ip, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling IPWHOISApi#ipWhois")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling IPWHOISApi#ipWhois")
    e.printStackTrace()
}
```

### Parameters
| **ip** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**IpWhoisResponse**](IpWhoisResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

