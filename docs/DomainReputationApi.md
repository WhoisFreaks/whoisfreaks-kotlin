# DomainReputationApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**domainReputation**](DomainReputationApi.md#domainReputation) | **GET** /v1/domain/security | Domain Reputation Lookup |


<a id="domainReputation"></a>
# **domainReputation**
> DomainReputationResponse domainReputation(domainName, format)

Domain Reputation Lookup

Real-time domain threat assessment. Returns risk verdict, trust score, DGA analysis, threat intelligence matches, and security signals. 1 credit.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DomainReputationApi()
val domainName : kotlin.String = amazon.com // kotlin.String | The domain name to assess
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : DomainReputationResponse = apiInstance.domainReputation(domainName, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DomainReputationApi#domainReputation")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DomainReputationApi#domainReputation")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**| The domain name to assess | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**DomainReputationResponse**](DomainReputationResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

