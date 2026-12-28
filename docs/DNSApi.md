# DNSApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dnsBulk**](DNSApi.md#dnsBulk) | **POST** /v2.0/dns/bulk/live | Bulk DNS Lookup |
| [**dnsHistorical**](DNSApi.md#dnsHistorical) | **GET** /v2.0/dns/historical | Historical DNS Lookup |
| [**dnsHistoricalV22**](DNSApi.md#dnsHistoricalV22) | **GET** /v2.2/dns/historical | Historical DNS Lookup (v2.2) |
| [**dnsHistoricalV23**](DNSApi.md#dnsHistoricalV23) | **GET** /v2.3/dns/historical | Historical DNS Lookup (v2.3) |
| [**dnsHistoricalV24**](DNSApi.md#dnsHistoricalV24) | **GET** /v2.4/dns/historical | Historical DNS Lookup (v2.4) |
| [**dnsLive**](DNSApi.md#dnsLive) | **GET** /v2.0/dns/live | Live DNS Lookup |
| [**dnsReverse**](DNSApi.md#dnsReverse) | **GET** /v2.1/dns/reverse | Reverse DNS Lookup |
| [**dnsReverseV22**](DNSApi.md#dnsReverseV22) | **GET** /v2.2/dns/reverse | Reverse DNS Lookup (v2.2) |
| [**dnsReverseV23**](DNSApi.md#dnsReverseV23) | **GET** /v2.3/dns/reverse | Reverse DNS Lookup (v2.3) |
| [**dnsReverseV24**](DNSApi.md#dnsReverseV24) | **GET** /v2.4/dns/reverse | Reverse DNS Lookup (v2.4) |


<a id="dnsBulk"></a>
# **dnsBulk**
> BulkDnsResponse dnsBulk(type, dnsBulkRequest, format, cnameDepth, isAuthoritative)

Bulk DNS Lookup

Up to 100 domains + 100 IPs in one request.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val type : kotlin.String = A,MX,TXT // kotlin.String | 
val dnsBulkRequest : DnsBulkRequest =  // DnsBulkRequest | 
val format : kotlin.String = format_example // kotlin.String | 
val cnameDepth : kotlin.Int = 56 // kotlin.Int | How many CNAME links to follow before returning the records they point at, from 0 (the default) to 15. Any other value is refused with 400. Even at 0, a normal lookup also returns the addresses at the end of an alias chain. Set isAuthoritative=true to leave them out. Note the spelling: the single lookup endpoint names this cnameDepth.
val isAuthoritative : kotlin.Boolean = true // kotlin.Boolean | Set true to read the records from each zone's own nameservers instead of a recursive resolver, so every TTL is the zone's full value rather than what is left of a cached copy. A name that is an alias into another zone then returns its CNAME and no address; pass cname_depth to follow it. Answers read this way are not added to the DNS history database.
try {
    val result : BulkDnsResponse = apiInstance.dnsBulk(type, dnsBulkRequest, format, cnameDepth, isAuthoritative)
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
| **type** | **kotlin.String**|  | |
| **dnsBulkRequest** | [**DnsBulkRequest**](DnsBulkRequest.md)|  | |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |
| **cnameDepth** | **kotlin.Int**| How many CNAME links to follow before returning the records they point at, from 0 (the default) to 15. Any other value is refused with 400. Even at 0, a normal lookup also returns the addresses at the end of an alias chain. Set isAuthoritative&#x3D;true to leave them out. Note the spelling: the single lookup endpoint names this cnameDepth. | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isAuthoritative** | **kotlin.Boolean**| Set true to read the records from each zone&#39;s own nameservers instead of a recursive resolver, so every TTL is the zone&#39;s full value rather than what is left of a cached copy. A name that is an alias into another zone then returns its CNAME and no address; pass cname_depth to follow it. Answers read this way are not added to the DNS history database. | [optional] [default to false] |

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
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | 
val type : kotlin.String = A,MX,TXT // kotlin.String | 
val page : kotlin.Int = 1 // kotlin.Int | 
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
| **type** | **kotlin.String**|  | |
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

<a id="dnsHistoricalV22"></a>
# **dnsHistoricalV22**
> HistoricalDnsResponseV22 dnsHistoricalV22(domainName, type, page, sort, sortBy, format)

Historical DNS Lookup (v2.2)

Same records as /v2.0/dns/historical, with two differences. Each entry reports firstSeen and lastSeen instead of queryTime, and the results can be sorted. 2 credits per page (100 records/page).

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | Domain to look up.
val type : kotlin.String = A,MX,TXT // kotlin.String | all, or a comma separated list of A, AAAA, NS, MX, CNAME, TXT, SPF and SOA. A request without it is refused with 400.
val page : kotlin.Int = 1 // kotlin.Int | Page of results to return. Defaults to 1.
val sort : kotlin.String = sort_example // kotlin.String | Sort direction. Omit to leave the results unsorted.
val sortBy : kotlin.String = sortBy_example // kotlin.String | Field to sort on. Only applies when sort is given.
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : HistoricalDnsResponseV22 = apiInstance.dnsHistoricalV22(domainName, type, page, sort, sortBy, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsHistoricalV22")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsHistoricalV22")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**| Domain to look up. | |
| **type** | **kotlin.String**| all, or a comma separated list of A, AAAA, NS, MX, CNAME, TXT, SPF and SOA. A request without it is refused with 400. | |
| **page** | **kotlin.Int**| Page of results to return. Defaults to 1. | [optional] [default to 1] |
| **sort** | **kotlin.String**| Sort direction. Omit to leave the results unsorted. | [optional] [enum: asc, desc] |
| **sortBy** | **kotlin.String**| Field to sort on. Only applies when sort is given. | [optional] [default to lastSeen] [enum: firstSeen, lastSeen] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**HistoricalDnsResponseV22**](HistoricalDnsResponseV22.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="dnsHistoricalV23"></a>
# **dnsHistoricalV23**
> HistoricalDnsResponseV22 dnsHistoricalV23(domainName, type, page, sort, sortBy, format)

Historical DNS Lookup (v2.3)

Same response as /v2.2/dns/historical. The difference is in error handling. Up to v2.2 a query that failed or ran past the server time limit still returned HTTP 200 with totalRecords 0, which was indistinguishable from a domain with no history. From v2.3 that case returns HTTP 408 instead. 2 credits per page (100 records/page).

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | Domain to look up.
val type : kotlin.String = A,MX,TXT // kotlin.String | all, or a comma separated list of A, AAAA, NS, MX, CNAME, TXT, SPF and SOA. A request without it is refused with 400.
val page : kotlin.Int = 1 // kotlin.Int | Page of results to return. Defaults to 1.
val sort : kotlin.String = sort_example // kotlin.String | Sort direction. Omit to leave the results unsorted.
val sortBy : kotlin.String = sortBy_example // kotlin.String | Field to sort on. Only applies when sort is given.
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : HistoricalDnsResponseV22 = apiInstance.dnsHistoricalV23(domainName, type, page, sort, sortBy, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsHistoricalV23")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsHistoricalV23")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**| Domain to look up. | |
| **type** | **kotlin.String**| all, or a comma separated list of A, AAAA, NS, MX, CNAME, TXT, SPF and SOA. A request without it is refused with 400. | |
| **page** | **kotlin.Int**| Page of results to return. Defaults to 1. | [optional] [default to 1] |
| **sort** | **kotlin.String**| Sort direction. Omit to leave the results unsorted. | [optional] [enum: asc, desc] |
| **sortBy** | **kotlin.String**| Field to sort on. Only applies when sort is given. | [optional] [default to lastSeen] [enum: firstSeen, lastSeen] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**HistoricalDnsResponseV22**](HistoricalDnsResponseV22.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="dnsHistoricalV24"></a>
# **dnsHistoricalV24**
> HistoricalDnsResponseV24 dnsHistoricalV24(domainName, type, page, sort, sortBy, format)

Historical DNS Lookup (v2.4)

Every record carries its own firstSeen and lastSeen. An entry still groups the records last seen on the same day, and its firstSeen is the earliest one among them. Up to v2.3 only the entry had dates, so records that shared a last seen day also shared one firstSeen. A name without history and a page after the last one both return HTTP 404. 2 credits per page (100 records/page).

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | Domain to look up.
val type : kotlin.String = A,MX,TXT // kotlin.String | all, or a comma separated list of A, AAAA, NS, MX, CNAME, TXT, SPF and SOA. A request without it is refused with 400.
val page : kotlin.Int = 1 // kotlin.Int | Page of results to return. Defaults to 1.
val sort : kotlin.String = sort_example // kotlin.String | Sort direction. Omit to leave the results unsorted.
val sortBy : kotlin.String = sortBy_example // kotlin.String | Field to sort on. Only applies when sort is given.
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : HistoricalDnsResponseV24 = apiInstance.dnsHistoricalV24(domainName, type, page, sort, sortBy, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsHistoricalV24")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsHistoricalV24")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**| Domain to look up. | |
| **type** | **kotlin.String**| all, or a comma separated list of A, AAAA, NS, MX, CNAME, TXT, SPF and SOA. A request without it is refused with 400. | |
| **page** | **kotlin.Int**| Page of results to return. Defaults to 1. | [optional] [default to 1] |
| **sort** | **kotlin.String**| Sort direction. Omit to leave the results unsorted. | [optional] [enum: asc, desc] |
| **sortBy** | **kotlin.String**| Field to sort on. Only applies when sort is given. | [optional] [default to lastSeen] [enum: firstSeen, lastSeen] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**HistoricalDnsResponseV24**](HistoricalDnsResponseV24.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="dnsLive"></a>
# **dnsLive**
> DnsResponse dnsLive(type, domainName, ipAddress, format, cnameDepth, relativeRecords, isAuthoritative)

Live DNS Lookup

Real-time DNS record lookup. 1 credit per query.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val type : kotlin.String = A,MX,TXT // kotlin.String | all, or a comma separated list of A, AAAA, NS, MX, CNAME, TXT, SPF and SOA. A request without it is refused with 400.
val domainName : kotlin.String = whoisfreaks.com // kotlin.String | 
val ipAddress : kotlin.String = 8.8.8.8 // kotlin.String | Use for PTR lookups
val format : kotlin.String = format_example // kotlin.String | 
val cnameDepth : kotlin.Int = 1 // kotlin.Int | How many CNAME links to follow before returning the records they point at, from 0 (the default) to 15. Any other value is refused with 400. Even at 0, a normal lookup also returns the addresses at the end of an alias chain. Set relativeRecords=false or isAuthoritative=true to leave them out.
val relativeRecords : kotlin.Boolean = true // kotlin.Boolean | Keeps the records picked up for other names along the way, such as a CNAME target's own records. Set false to return only the records whose name is the queried domain itself. PTR records are kept either way.
val isAuthoritative : kotlin.Boolean = true // kotlin.Boolean | Set true to read the records from the zone's own nameservers instead of a recursive resolver, so every TTL is the zone's full value rather than what is left of a cached copy. A name that is an alias into another zone then returns its CNAME and no address, because that is all the zone holds: pass cnameDepth to follow it. Answers read this way are not added to the DNS history database.
try {
    val result : DnsResponse = apiInstance.dnsLive(type, domainName, ipAddress, format, cnameDepth, relativeRecords, isAuthoritative)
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
| **type** | **kotlin.String**| all, or a comma separated list of A, AAAA, NS, MX, CNAME, TXT, SPF and SOA. A request without it is refused with 400. | |
| **domainName** | **kotlin.String**|  | [optional] |
| **ipAddress** | **kotlin.String**| Use for PTR lookups | [optional] |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |
| **cnameDepth** | **kotlin.Int**| How many CNAME links to follow before returning the records they point at, from 0 (the default) to 15. Any other value is refused with 400. Even at 0, a normal lookup also returns the addresses at the end of an alias chain. Set relativeRecords&#x3D;false or isAuthoritative&#x3D;true to leave them out. | [optional] [default to 0] |
| **relativeRecords** | **kotlin.Boolean**| Keeps the records picked up for other names along the way, such as a CNAME target&#39;s own records. Set false to return only the records whose name is the queried domain itself. PTR records are kept either way. | [optional] [default to true] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isAuthoritative** | **kotlin.Boolean**| Set true to read the records from the zone&#39;s own nameservers instead of a recursive resolver, so every TTL is the zone&#39;s full value rather than what is left of a cached copy. A name that is an alias into another zone then returns its CNAME and no address, because that is all the zone holds: pass cnameDepth to follow it. Answers read this way are not added to the DNS history database. | [optional] [default to false] |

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
> ReverseDnsResponse dnsReverse(`value`, type, exact, page, format, sort)

Reverse DNS Lookup

Search domains by IP or DNS value. 5 credits per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val `value` : kotlin.String = 8.8.8.8 // kotlin.String | What to search for; what fits depends on type. For a and aaaa, an IP address or a CIDR range, from /16 to /32 for IPv4 and from /64 to /128 for IPv6. For ns, mx and cname, a host name. For txt and spf, the text of the record. For soa, the contact mailbox (the admin field) written as a host name, such as hostmaster.example.com, not the name server.
val type : kotlin.String = type_example // kotlin.String | 
val exact : kotlin.Boolean = true // kotlin.Boolean | Set true to match value exactly. Defaults to false, where value is treated as a pattern and '*' matches any characters. Ignored for A and AAAA records, which always match the IP.
val page : kotlin.Int = 1 // kotlin.Int | 
val format : kotlin.String = format_example // kotlin.String | 
val sort : kotlin.String = sort_example // kotlin.String | Sort direction. Omit to leave the results unsorted.
try {
    val result : ReverseDnsResponse = apiInstance.dnsReverse(`value`, type, exact, page, format, sort)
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
| **&#x60;value&#x60;** | **kotlin.String**| What to search for; what fits depends on type. For a and aaaa, an IP address or a CIDR range, from /16 to /32 for IPv4 and from /64 to /128 for IPv6. For ns, mx and cname, a host name. For txt and spf, the text of the record. For soa, the contact mailbox (the admin field) written as a host name, such as hostmaster.example.com, not the name server. | |
| **type** | **kotlin.String**|  | [enum: a, mx, cname, ns, aaaa, txt, soa, spf] |
| **exact** | **kotlin.Boolean**| Set true to match value exactly. Defaults to false, where value is treated as a pattern and &#39;*&#39; matches any characters. Ignored for A and AAAA records, which always match the IP. | [optional] [default to false] |
| **page** | **kotlin.Int**|  | [optional] [default to 1] |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sort** | **kotlin.String**| Sort direction. Omit to leave the results unsorted. | [optional] [enum: asc, desc] |

### Return type

[**ReverseDnsResponse**](ReverseDnsResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="dnsReverseV22"></a>
# **dnsReverseV22**
> ReverseDnsResponseV22 dnsReverseV22(`value`, type, exact, page, sort, sortBy, format)

Reverse DNS Lookup (v2.2)

Same search as /v2.1/dns/reverse. Each entry reports firstSeen and lastSeen instead of queryTime, and the results can be sorted. 5 credits per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val `value` : kotlin.String = 8.8.8.8 // kotlin.String | What to search for; what fits depends on type. For a and aaaa, an IP address or a CIDR range, from /16 to /32 for IPv4 and from /64 to /128 for IPv6. For ns, mx and cname, a host name. For txt and spf, the text of the record. For soa, the contact mailbox (the admin field) written as a host name, such as hostmaster.example.com, not the name server.
val type : kotlin.String = type_example // kotlin.String | DNS record type to search by.
val exact : kotlin.Boolean = true // kotlin.Boolean | Set true to match value exactly. Defaults to false, where value is treated as a pattern and '*' matches any characters. Ignored for A and AAAA records, which always match the IP.
val page : kotlin.Int = 1 // kotlin.Int | Page of results to return. Defaults to 1.
val sort : kotlin.String = sort_example // kotlin.String | Sort direction. Omit to leave the results unsorted.
val sortBy : kotlin.String = sortBy_example // kotlin.String | Field to sort on. Only applies when sort is given.
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : ReverseDnsResponseV22 = apiInstance.dnsReverseV22(`value`, type, exact, page, sort, sortBy, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsReverseV22")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsReverseV22")
    e.printStackTrace()
}
```

### Parameters
| **&#x60;value&#x60;** | **kotlin.String**| What to search for; what fits depends on type. For a and aaaa, an IP address or a CIDR range, from /16 to /32 for IPv4 and from /64 to /128 for IPv6. For ns, mx and cname, a host name. For txt and spf, the text of the record. For soa, the contact mailbox (the admin field) written as a host name, such as hostmaster.example.com, not the name server. | |
| **type** | **kotlin.String**| DNS record type to search by. | [enum: a, mx, cname, ns, aaaa, txt, soa, spf] |
| **exact** | **kotlin.Boolean**| Set true to match value exactly. Defaults to false, where value is treated as a pattern and &#39;*&#39; matches any characters. Ignored for A and AAAA records, which always match the IP. | [optional] [default to false] |
| **page** | **kotlin.Int**| Page of results to return. Defaults to 1. | [optional] [default to 1] |
| **sort** | **kotlin.String**| Sort direction. Omit to leave the results unsorted. | [optional] [enum: asc, desc] |
| **sortBy** | **kotlin.String**| Field to sort on. Only applies when sort is given. | [optional] [default to lastSeen] [enum: firstSeen, lastSeen] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**ReverseDnsResponseV22**](ReverseDnsResponseV22.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="dnsReverseV23"></a>
# **dnsReverseV23**
> ReverseDnsResponseV23 dnsReverseV23(`value`, type, exact, page, sort, sortBy, format)

Reverse DNS Lookup (v2.3)

Same search as /v2.2/dns/reverse, with a bounded total. Counting every match of a broad search can take minutes, so from v2.3 the count stops at 10,000 and totalRecordsCapped reports whether it did. When totalRecordsCapped is true the real total is higher than totalRecords and totalPages is capped with it. Earlier versions still return the exact total. A query that runs past the server time limit returns HTTP 408. 5 credits per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val `value` : kotlin.String = 8.8.8.8 // kotlin.String | What to search for; what fits depends on type. For a and aaaa, an IP address or a CIDR range, from /16 to /32 for IPv4 and from /64 to /128 for IPv6. For ns, mx and cname, a host name. For txt and spf, the text of the record. For soa, the contact mailbox (the admin field) written as a host name, such as hostmaster.example.com, not the name server.
val type : kotlin.String = type_example // kotlin.String | DNS record type to search by.
val exact : kotlin.Boolean = true // kotlin.Boolean | Set true to match value exactly. Defaults to false, where value is treated as a pattern and '*' matches any characters. Ignored for A and AAAA records, which always match the IP.
val page : kotlin.Int = 1 // kotlin.Int | Page of results to return. Defaults to 1.
val sort : kotlin.String = sort_example // kotlin.String | Sort direction. Omit to leave the results unsorted.
val sortBy : kotlin.String = sortBy_example // kotlin.String | Field to sort on. Only applies when sort is given.
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : ReverseDnsResponseV23 = apiInstance.dnsReverseV23(`value`, type, exact, page, sort, sortBy, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsReverseV23")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsReverseV23")
    e.printStackTrace()
}
```

### Parameters
| **&#x60;value&#x60;** | **kotlin.String**| What to search for; what fits depends on type. For a and aaaa, an IP address or a CIDR range, from /16 to /32 for IPv4 and from /64 to /128 for IPv6. For ns, mx and cname, a host name. For txt and spf, the text of the record. For soa, the contact mailbox (the admin field) written as a host name, such as hostmaster.example.com, not the name server. | |
| **type** | **kotlin.String**| DNS record type to search by. | [enum: a, mx, cname, ns, aaaa, txt, soa, spf] |
| **exact** | **kotlin.Boolean**| Set true to match value exactly. Defaults to false, where value is treated as a pattern and &#39;*&#39; matches any characters. Ignored for A and AAAA records, which always match the IP. | [optional] [default to false] |
| **page** | **kotlin.Int**| Page of results to return. Defaults to 1. | [optional] [default to 1] |
| **sort** | **kotlin.String**| Sort direction. Omit to leave the results unsorted. | [optional] [enum: asc, desc] |
| **sortBy** | **kotlin.String**| Field to sort on. Only applies when sort is given. | [optional] [default to lastSeen] [enum: firstSeen, lastSeen] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**ReverseDnsResponseV23**](ReverseDnsResponseV23.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="dnsReverseV24"></a>
# **dnsReverseV24**
> ReverseDnsResponseV24 dnsReverseV24(`value`, type, exact, page, sort, sortBy, format)

Reverse DNS Lookup (v2.4)

Same search as /v2.3/dns/reverse. Every record carries its own firstSeen and lastSeen, and the dates of an entry span all of its records. The total still stops at 10,000 and totalRecordsCapped reports whether it did. A search without matches and a page after the last one both return HTTP 404. 5 credits per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DNSApi()
val `value` : kotlin.String = 8.8.8.8 // kotlin.String | What to search for; what fits depends on type. For a and aaaa, an IP address or a CIDR range, from /16 to /32 for IPv4 and from /64 to /128 for IPv6. For ns, mx and cname, a host name. For txt and spf, the text of the record. For soa, the contact mailbox (the admin field) written as a host name, such as hostmaster.example.com, not the name server.
val type : kotlin.String = type_example // kotlin.String | DNS record type to search by.
val exact : kotlin.Boolean = true // kotlin.Boolean | Set true to match value exactly. Defaults to false, where value is treated as a pattern and '*' matches any characters. Ignored for A and AAAA records, which always match the IP.
val page : kotlin.Int = 1 // kotlin.Int | Page of results to return. Defaults to 1.
val sort : kotlin.String = sort_example // kotlin.String | Sort direction. Omit to leave the results unsorted.
val sortBy : kotlin.String = sortBy_example // kotlin.String | Field to sort on. Only applies when sort is given.
val format : kotlin.String = format_example // kotlin.String | 
try {
    val result : ReverseDnsResponseV24 = apiInstance.dnsReverseV24(`value`, type, exact, page, sort, sortBy, format)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DNSApi#dnsReverseV24")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DNSApi#dnsReverseV24")
    e.printStackTrace()
}
```

### Parameters
| **&#x60;value&#x60;** | **kotlin.String**| What to search for; what fits depends on type. For a and aaaa, an IP address or a CIDR range, from /16 to /32 for IPv4 and from /64 to /128 for IPv6. For ns, mx and cname, a host name. For txt and spf, the text of the record. For soa, the contact mailbox (the admin field) written as a host name, such as hostmaster.example.com, not the name server. | |
| **type** | **kotlin.String**| DNS record type to search by. | [enum: a, mx, cname, ns, aaaa, txt, soa, spf] |
| **exact** | **kotlin.Boolean**| Set true to match value exactly. Defaults to false, where value is treated as a pattern and &#39;*&#39; matches any characters. Ignored for A and AAAA records, which always match the IP. | [optional] [default to false] |
| **page** | **kotlin.Int**| Page of results to return. Defaults to 1. | [optional] [default to 1] |
| **sort** | **kotlin.String**| Sort direction. Omit to leave the results unsorted. | [optional] [enum: asc, desc] |
| **sortBy** | **kotlin.String**| Field to sort on. Only applies when sort is given. | [optional] [default to lastSeen] [enum: firstSeen, lastSeen] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | **kotlin.String**|  | [optional] [default to json] [enum: json, xml] |

### Return type

[**ReverseDnsResponseV24**](ReverseDnsResponseV24.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

