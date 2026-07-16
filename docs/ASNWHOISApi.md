# ASNWHOISApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**asnWhois**](ASNWHOISApi.md#asnWhois) | **GET** /v2.0/asn-whois | ASN WHOIS Lookup |


<a id="asnWhois"></a>
# **asnWhois**
> AsnWhoisResponse asnWhois(asn, format)

ASN WHOIS Lookup

WHOIS for an ASN. 1 credit.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = ASNWHOISApi()
val asn : kotlin.String = as15169 // kotlin.String | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : AsnWhoisResponse = apiInstance.asnWhois(asn, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ASNWHOISApi#asnWhois")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ASNWHOISApi#asnWhois")
    e.printStackTrace()
}
```

### Parameters
| **asn** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**AsnWhoisResponse**](AsnWhoisResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

