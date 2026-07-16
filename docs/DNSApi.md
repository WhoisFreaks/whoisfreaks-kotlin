# DNSApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dnsBulk**](DNSApi.md#dnsBulk) | **POST** /v2.0/dns/bulk/live | Bulk DNS Lookup |
| [**dnsHistorical**](DNSApi.md#dnsHistorical) | **GET** /v2.0/dns/historical | Historical DNS Lookup |
| [**dnsLive**](DNSApi.md#dnsLive) | **GET** /v2.0/dns/live | Live DNS Lookup |
| [**dnsReverse**](DNSApi.md#dnsReverse) | **GET** /v2.1/dns/reverse | Reverse DNS Lookup |


<a id="dnsBulk"></a>
# **dnsBulk**
> BulkDnsResponse dnsBulk(type, dnsBulkRequest, format)

Bulk DNS Lookup

Up to 100 domains + 100 IPs in one request.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val type : kotlin.String = type_example // kotlin.String | 
val dnsBulkRequest : DnsBulkRequest =  // DnsBulkRequest | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : BulkDnsResponse = apiInstance.dnsBulk(type, dnsBulkRequest, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsBulk")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsBulk")
    e.printStackTrace()
}
```

### Parameters
| **type** | **kotlin.String**|  | [default to &quot;all&quot;] |
| **dnsBulkRequest** | [**DnsBulkRequest**](DnsBulkRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**BulkDnsResponse**](BulkDnsResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="dnsHistorical"></a>
# **dnsHistorical**
> HistoricalDnsResponse dnsHistorical(domainName, type, page, format)

Historical DNS Lookup

All historical DNS records. 2 credits per page (100 records/page).

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val domainName : kotlin.String = domainName_example // kotlin.String | 
val type : kotlin.String = type_example // kotlin.String | 
val page : kotlin.Int = 56 // kotlin.Int | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : HistoricalDnsResponse = apiInstance.dnsHistorical(domainName, type, page, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsHistorical")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsHistorical")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**|  | |
| **type** | **kotlin.String**|  | [default to &quot;all&quot;] |
| **page** | **kotlin.Int**|  | [optional] [default to 1] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**HistoricalDnsResponse**](HistoricalDnsResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="dnsLive"></a>
# **dnsLive**
> DnsResponse dnsLive(type, domainName, ipAddress, format)

Live DNS Lookup

Real-time DNS record lookup. 1 credit per query.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val type : kotlin.String = type_example // kotlin.String | all or comma-separated: A,MX,NS,TXT,SOA,SPF,AAAA,CNAME
val domainName : kotlin.String = domainName_example // kotlin.String | 
val ipAddress : kotlin.String = ipAddress_example // kotlin.String | Use for PTR lookups
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : DnsResponse = apiInstance.dnsLive(type, domainName, ipAddress, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsLive")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsLive")
    e.printStackTrace()
}
```

### Parameters
| **type** | **kotlin.String**| all or comma-separated: A,MX,NS,TXT,SOA,SPF,AAAA,CNAME | [default to &quot;all&quot;] |
| **domainName** | **kotlin.String**|  | [optional] |
| **ipAddress** | **kotlin.String**| Use for PTR lookups | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**DnsResponse**](DnsResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="dnsReverse"></a>
# **dnsReverse**
> ReverseDnsResponse dnsReverse(`value`, type, exact, page, format)

Reverse DNS Lookup

Search domains by IP or DNS value. 5 credits per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val `value` : kotlin.String = `value`_example // kotlin.String | IP, CIDR, or record value
val type : kotlin.String = type_example // kotlin.String | 
val exact : kotlin.Boolean = true // kotlin.Boolean | 
val page : kotlin.Int = 56 // kotlin.Int | 
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : ReverseDnsResponse = apiInstance.dnsReverse(`value`, type, exact, page, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsReverse")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsReverse")
    e.printStackTrace()
}
```

### Parameters
| **&#x60;value&#x60;** | **kotlin.String**| IP, CIDR, or record value | |
| **type** | **kotlin.String**|  | [enum: a, mx, cname, ns, aaaa, txt, soa] |
| **exact** | **kotlin.Boolean**|  | [optional] [default to true] |
| **page** | **kotlin.Int**|  | [optional] [default to 1] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**ReverseDnsResponse**](ReverseDnsResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

