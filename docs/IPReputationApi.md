# IPReputationApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bulkIpReputation**](IPReputationApi.md#bulkIpReputation) | **POST** /v1.0/security | Bulk IP Reputation |
| [**ipReputation**](IPReputationApi.md#ipReputation) | **GET** /v1.0/security | IP Reputation Lookup |


<a id="bulkIpReputation"></a>
# **bulkIpReputation**
> kotlin.collections.List&lt;IpReputationResponse&gt; bulkIpReputation(bulkGeolocationRequest)

Bulk IP Reputation

Up to 100 IPs.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = IPReputationApi()
val bulkGeolocationRequest : BulkGeolocationRequest =  // BulkGeolocationRequest | 
try {
    val result : kotlin.collections.List<IpReputationResponse> = apiInstance.bulkIpReputation(bulkGeolocationRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling IPReputationApi#bulkIpReputation")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling IPReputationApi#bulkIpReputation")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **bulkGeolocationRequest** | [**BulkGeolocationRequest**](BulkGeolocationRequest.md)|  | |

### Return type

[**kotlin.collections.List&lt;IpReputationResponse&gt;**](IpReputationResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="ipReputation"></a>
# **ipReputation**
> IpReputationResponse ipReputation(ip)

IP Reputation Lookup

Threat intel for IP — VPN, proxy, Tor, bots. 1 credit.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = IPReputationApi()
val ip : kotlin.String = ip_example // kotlin.String | 
try {
    val result : IpReputationResponse = apiInstance.ipReputation(ip)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling IPReputationApi#ipReputation")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling IPReputationApi#ipReputation")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ip** | **kotlin.String**|  | |

### Return type

[**IpReputationResponse**](IpReputationResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

