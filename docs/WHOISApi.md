# WHOISApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bulkWhois**](WHOISApi.md#bulkWhois) | **POST** /v2.0/bulkwhois/live | Bulk WHOIS Lookup |
| [**whoisHistory**](WHOISApi.md#whoisHistory) | **GET** /v2.0/whois/history | Historical WHOIS records for a domain |
| [**whoisLive**](WHOISApi.md#whoisLive) | **GET** /v2.0/whois/live | Live WHOIS Lookup |
| [**whoisReverse**](WHOISApi.md#whoisReverse) | **GET** /v2.0/whois/reverse | Reverse WHOIS lookup by keyword, email, owner or company |


<a id="bulkWhois"></a>
# **bulkWhois**
> BulkWhoisResponse bulkWhois(bulkWhoisRequest, format)

Bulk WHOIS Lookup

Up to 100 domains in one request. 1 credit per successful domain.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = WHOISApi()
val bulkWhoisRequest : BulkWhoisRequest =  // BulkWhoisRequest | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : BulkWhoisResponse = apiInstance.bulkWhois(bulkWhoisRequest, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WHOISApi#bulkWhois")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WHOISApi#bulkWhois")
    e.printStackTrace()
}
```

### Parameters
| **bulkWhoisRequest** | [**BulkWhoisRequest**](BulkWhoisRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**BulkWhoisResponse**](BulkWhoisResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="whoisHistory"></a>
# **whoisHistory**
> WhoisHistoricalResponse whoisHistory(domainName, format)

Historical WHOIS records for a domain

Every WHOIS record captured for the domain since 1986, in one response (no pagination). Cost 2 credits.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = WHOISApi()
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | Domain to fetch historical WHOIS records for
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : WhoisHistoricalResponse = apiInstance.whoisHistory(domainName, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WHOISApi#whoisHistory")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WHOISApi#whoisHistory")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**| Domain to fetch historical WHOIS records for | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [enum: json, xml] |

### Return type

[**WhoisHistoricalResponse**](WhoisHistoricalResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="whoisLive"></a>
# **whoisLive**
> WhoisResponse whoisLive(domainName, format)

Live WHOIS Lookup

Real-time WHOIS lookup from authoritative servers. Cost 1 credit.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = WHOISApi()
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : WhoisResponse = apiInstance.whoisLive(domainName, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WHOISApi#whoisLive")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WHOISApi#whoisLive")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**WhoisResponse**](WhoisResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="whoisReverse"></a>
# **whoisReverse**
> ReverseWhoisResponse whoisReverse(keyword, page, format, email, owner, company, mode, exact)

Reverse WHOIS lookup by keyword, email, owner or company

Find every domain whose WHOIS record carries a keyword, email, owner name or company. Pass exactly one of keyword, email, owner or company. Results are paginated 100 domains per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = WHOISApi()
val keyword : kotlin.String = whoisfreaks // kotlin.String | Domain keyword to search for. Matches every domain that contains it unless exact is true.
val page : kotlin.Int = 1 // kotlin.Int | Page number
val format : kotlin.String = format_example // kotlin.String | 
val email : kotlin.String = email_example // kotlin.String | Email address in the WHOIS record, matched exactly or as a regex.
val owner : kotlin.String = owner_example // kotlin.String | Owner (registrant) name in the WHOIS record. Matched as a phrase unless exact is true.
val company : kotlin.String = company_example // kotlin.String | Company name in the WHOIS record. Matched as a phrase unless exact is true.
val mode : kotlin.String = mode_example // kotlin.String | default returns each full WHOIS record. mini returns only num, domain_name, create_date, update_date, expiry_date and the registrant's name, email and company_name.
val exact : kotlin.Boolean = true // kotlin.Boolean | Set true to match keyword, owner or company exactly. Defaults to false.
try {
    val result : ReverseWhoisResponse = apiInstance.whoisReverse(keyword, page, format, email, owner, company, mode, exact)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WHOISApi#whoisReverse")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WHOISApi#whoisReverse")
    e.printStackTrace()
}
```

### Parameters
| **keyword** | **kotlin.String**| Domain keyword to search for. Matches every domain that contains it unless exact is true. | [optional] |
| **page** | **kotlin.Int**| Page number | [optional] |
| **format** | **kotlin.String**|  | [optional] [enum: json, xml] |
| **email** | **kotlin.String**| Email address in the WHOIS record, matched exactly or as a regex. | [optional] |
| **owner** | **kotlin.String**| Owner (registrant) name in the WHOIS record. Matched as a phrase unless exact is true. | [optional] |
| **company** | **kotlin.String**| Company name in the WHOIS record. Matched as a phrase unless exact is true. | [optional] |
| **mode** | **kotlin.String**| default returns each full WHOIS record. mini returns only num, domain_name, create_date, update_date, expiry_date and the registrant&#39;s name, email and company_name. | [optional] [default to default] [enum: default, mini] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **exact** | **kotlin.Boolean**| Set true to match keyword, owner or company exactly. Defaults to false. | [optional] [default to false] |

### Return type

[**ReverseWhoisResponse**](ReverseWhoisResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

