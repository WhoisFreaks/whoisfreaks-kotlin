# DomainAvailabilityApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bulkDomainAvailabilityV2**](DomainAvailabilityApi.md#bulkDomainAvailabilityV2) | **POST** /v2.0/domain/availability | Bulk Domain Availability Check |
| [**bulkDomainAvailabilityV3**](DomainAvailabilityApi.md#bulkDomainAvailabilityV3) | **POST** /v3.0/domain/availability | Bulk Domain Availability Check with Lifecycle Stage (v3.0) |
| [**domainAvailabilityV2**](DomainAvailabilityApi.md#domainAvailabilityV2) | **GET** /v2.0/domain/availability | Domain Availability Check with Suggestions |
| [**domainAvailabilityV3**](DomainAvailabilityApi.md#domainAvailabilityV3) | **GET** /v3.0/domain/availability | Domain Availability Check with Lifecycle Stage (v3.0) |


<a id="bulkDomainAvailabilityV2"></a>
# **bulkDomainAvailabilityV2**
> BulkDomainAvailabilityResponse bulkDomainAvailabilityV2(bulkDomainAvailabilityRequest, domain, format)

Bulk Domain Availability Check

Two bulk modes. Mode 1: POST domainNames array. Mode 2: POST tld array plus domain query param. Max 100 domains per request. 1 credit per domain checked.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DomainAvailabilityApi()
val bulkDomainAvailabilityRequest : BulkDomainAvailabilityRequest =  // BulkDomainAvailabilityRequest | 
val domain : kotlin.String = google.com // kotlin.String | Required for TLD-mode bulk check (base domain).
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : BulkDomainAvailabilityResponse = apiInstance.bulkDomainAvailabilityV2(bulkDomainAvailabilityRequest, domain, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DomainAvailabilityApi#bulkDomainAvailabilityV2")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DomainAvailabilityApi#bulkDomainAvailabilityV2")
    e.printStackTrace()
}
```

### Parameters
| **bulkDomainAvailabilityRequest** | [**BulkDomainAvailabilityRequest**](BulkDomainAvailabilityRequest.md)|  | |
| **domain** | **kotlin.String**| Required for TLD-mode bulk check (base domain). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**BulkDomainAvailabilityResponse**](BulkDomainAvailabilityResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="bulkDomainAvailabilityV3"></a>
# **bulkDomainAvailabilityV3**
> BulkDomainAvailabilityResponseV3 bulkDomainAvailabilityV3(bulkDomainAvailabilityRequest, domain, format)

Bulk Domain Availability Check with Lifecycle Stage (v3.0)

Two bulk modes. Mode 1: POST domainNames array. Mode 2: POST tld array plus domain query param. Max 100 domains per request. Same request as v2.0; each UNAVAILABLE domain also returns lifecycle_stage, expiry_date and domain_status. 1 credit per domain checked.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DomainAvailabilityApi()
val bulkDomainAvailabilityRequest : BulkDomainAvailabilityRequest =  // BulkDomainAvailabilityRequest | 
val domain : kotlin.String = whoisfreaks.com // kotlin.String | Required for TLD-mode bulk check (base domain).
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : BulkDomainAvailabilityResponseV3 = apiInstance.bulkDomainAvailabilityV3(bulkDomainAvailabilityRequest, domain, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DomainAvailabilityApi#bulkDomainAvailabilityV3")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DomainAvailabilityApi#bulkDomainAvailabilityV3")
    e.printStackTrace()
}
```

### Parameters
| **bulkDomainAvailabilityRequest** | [**BulkDomainAvailabilityRequest**](BulkDomainAvailabilityRequest.md)|  | |
| **domain** | **kotlin.String**| Required for TLD-mode bulk check (base domain). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**BulkDomainAvailabilityResponseV3**](BulkDomainAvailabilityResponseV3.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="domainAvailabilityV2"></a>
# **domainAvailabilityV2**
> DomainAvailabilityResponse domainAvailabilityV2(domain, sug, count, format)

Domain Availability Check with Suggestions

Check availability of a single domain and optionally get suggestions across multiple TLDs. 1 credit per domain checked. sug&#x3D;false checks only the queried domain; sug&#x3D;true returns up to &#x60;count&#x60; (max 100) TLD suggestions.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DomainAvailabilityApi()
val domain : kotlin.String = google.com // kotlin.String | The domain name to check
val sug : kotlin.Boolean = true // kotlin.Boolean | Whether to return TLD suggestions alongside the queried domain.
val count : kotlin.Int = 56 // kotlin.Int | Number of TLD suggestions to return when sug=true. Maximum is 100.
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : DomainAvailabilityResponse = apiInstance.domainAvailabilityV2(domain, sug, count, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DomainAvailabilityApi#domainAvailabilityV2")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DomainAvailabilityApi#domainAvailabilityV2")
    e.printStackTrace()
}
```

### Parameters
| **domain** | **kotlin.String**| The domain name to check | |
| **sug** | **kotlin.Boolean**| Whether to return TLD suggestions alongside the queried domain. | [optional] [default to false] |
| **count** | **kotlin.Int**| Number of TLD suggestions to return when sug&#x3D;true. Maximum is 100. | [optional] [default to 5] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**DomainAvailabilityResponse**](DomainAvailabilityResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="domainAvailabilityV3"></a>
# **domainAvailabilityV3**
> DomainAvailabilityResponseV3 domainAvailabilityV3(domain, sug, count, format)

Domain Availability Check with Lifecycle Stage (v3.0)

Check availability of a single domain and optionally get suggestions across multiple TLDs. Same request as v2.0; for each UNAVAILABLE domain v3.0 also returns lifecycle_stage, expiry_date and domain_status from the live WHOIS lookup, at the same credit cost. 1 credit per domain checked. sug&#x3D;false checks only the queried domain; sug&#x3D;true returns up to &#x60;count&#x60; (max 100) TLD suggestions.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DomainAvailabilityApi()
val domain : kotlin.String = whoisfreaks.com // kotlin.String | The domain name to check
val sug : kotlin.Boolean = true // kotlin.Boolean | Whether to return TLD suggestions alongside the queried domain.
val count : kotlin.Int = 56 // kotlin.Int | Number of TLD suggestions to return when sug=true, from 5 to 100. A value below 5 is treated as 5.
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : DomainAvailabilityResponseV3 = apiInstance.domainAvailabilityV3(domain, sug, count, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DomainAvailabilityApi#domainAvailabilityV3")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DomainAvailabilityApi#domainAvailabilityV3")
    e.printStackTrace()
}
```

### Parameters
| **domain** | **kotlin.String**| The domain name to check | |
| **sug** | **kotlin.Boolean**| Whether to return TLD suggestions alongside the queried domain. | [optional] [default to false] |
| **count** | **kotlin.Int**| Number of TLD suggestions to return when sug&#x3D;true, from 5 to 100. A value below 5 is treated as 5. | [optional] [default to 5] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**DomainAvailabilityResponseV3**](DomainAvailabilityResponseV3.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

