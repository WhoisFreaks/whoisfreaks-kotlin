# IPReputationApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bulkIpReputation**](IPReputationApi.md#bulkIpReputation) | **POST** /v1.0/security | Bulk IP Reputation |
| [**bulkIpReputationV2**](IPReputationApi.md#bulkIpReputationV2) | **POST** /v2.0/security | Bulk IP Reputation (v2.0) |
| [**ipReputation**](IPReputationApi.md#ipReputation) | **GET** /v1.0/security | IP Reputation Lookup |
| [**ipReputationV2**](IPReputationApi.md#ipReputationV2) | **GET** /v2.0/security | IP Reputation Lookup (v2.0) |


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

<a id="bulkIpReputationV2"></a>
# **bulkIpReputationV2**
> kotlin.collections.List&lt;IpReputationResponse&gt; bulkIpReputationV2(bulkIpReputationV2Request)

Bulk IP Reputation (v2.0)

Up to 100 IPs, returning the same entry as GET /v2.0/security for each one. An invalid IP returns an error object for that entry only; the rest are still returned. 1 credit per IP.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = IPReputationApi()
val bulkIpReputationV2Request : BulkIpReputationV2Request = {"ips":["1.1.1.1","2.2.2.2","8.8.8.8"]} // BulkIpReputationV2Request | 
try {
    val result : kotlin.collections.List<IpReputationResponse> = apiInstance.bulkIpReputationV2(bulkIpReputationV2Request)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling IPReputationApi#bulkIpReputationV2")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling IPReputationApi#bulkIpReputationV2")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **bulkIpReputationV2Request** | [**BulkIpReputationV2Request**](BulkIpReputationV2Request.md)|  | |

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

Threat intel for IP: VPN, proxy, Tor, bots. 1 credit.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = IPReputationApi()
val ip : kotlin.String = 8.8.8.8 // kotlin.String | 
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

<a id="ipReputationV2"></a>
# **ipReputationV2**
> IpReputationResponse ipReputationV2(ip)

IP Reputation Lookup (v2.0)

Same lookup as /v1.0/security on a restructured response. The ASN block moves to the top level as asn, network gains the announced route prefix with the anycast and CDN flags, and the security block uses the newer field names with the added VPN, relay, residential proxy, bot and corporate gateway signals. Note that asn_name, allocation_status, num_of_ipv4_routes, num_of_ipv6_routes and network.company are only in v1.0. 1 credit.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = IPReputationApi()
val ip : kotlin.String = 8.8.8.8 // kotlin.String | IP address to look up.
try {
    val result : IpReputationResponse = apiInstance.ipReputationV2(ip)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling IPReputationApi#ipReputationV2")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling IPReputationApi#ipReputationV2")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ip** | **kotlin.String**| IP address to look up. | |

### Return type

[**IpReputationResponse**](IpReputationResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

