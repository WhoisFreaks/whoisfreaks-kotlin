# GeolocationApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bulkGeolocation**](GeolocationApi.md#bulkGeolocation) | **POST** /v1.0/geolocation | Bulk IP Geolocation |
| [**geolocation**](GeolocationApi.md#geolocation) | **GET** /v1.0/geolocation | IP Geolocation Lookup |


<a id="bulkGeolocation"></a>
# **bulkGeolocation**
> kotlin.collections.List&lt;GeolocationResponse&gt; bulkGeolocation(bulkGeolocationRequest)

Bulk IP Geolocation

Up to 100 IPs.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = GeolocationApi()
val bulkGeolocationRequest : BulkGeolocationRequest =  // BulkGeolocationRequest | 
try {
    val result : kotlin.collections.List<GeolocationResponse> = apiInstance.bulkGeolocation(bulkGeolocationRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling GeolocationApi#bulkGeolocation")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling GeolocationApi#bulkGeolocation")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **bulkGeolocationRequest** | [**BulkGeolocationRequest**](BulkGeolocationRequest.md)|  | |

### Return type

[**kotlin.collections.List&lt;GeolocationResponse&gt;**](GeolocationResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="geolocation"></a>
# **geolocation**
> GeolocationResponse geolocation(ip)

IP Geolocation Lookup

Get location, ASN, currency for an IP. 1 credit.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = GeolocationApi()
val ip : kotlin.String = ip_example // kotlin.String | 
try {
    val result : GeolocationResponse = apiInstance.geolocation(ip)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling GeolocationApi#geolocation")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling GeolocationApi#geolocation")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ip** | **kotlin.String**|  | |

### Return type

[**GeolocationResponse**](GeolocationResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

