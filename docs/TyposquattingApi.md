# TyposquattingApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**subdomainTyposquatting**](TyposquattingApi.md#subdomainTyposquatting) | **GET** /v3.0/subdomains/typos | Subdomain Typosquatting Lookup |
| [**typosquatting**](TyposquattingApi.md#typosquatting) | **GET** /v3.0/domain/typos | Typosquatting Lookup |
| [**typosquattingV31**](TyposquattingApi.md#typosquattingV31) | **GET** /v3.1/domain/typos | Typosquatting Lookup with Variant Type (v3.1) |


<a id="subdomainTyposquatting"></a>
# **subdomainTyposquatting**
> TyposquatSubdomainsResponse subdomainTyposquatting(keyword, pattern, pageToken, fetchSize)

Subdomain Typosquatting Lookup

Find subdomains that carry a typo variant of a brand as one of their labels, such as login.paypa1.example.com. Phishing pages often hide the brand in the subdomain of an unrelated domain, so these hosts never show up in a domain typosquatting search. Pass either keyword or pattern, not both. 5 credits per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = TyposquattingApi()
val keyword : kotlin.String = paypal // kotlin.String | Brand or label to find typo variants for. 3 to 63 characters, letters, digits and hyphens, a single label with no dots, and it cannot start or end with a hyphen.
val pattern : kotlin.String = paypa* // kotlin.String | Wildcard search string, where '*' matches any characters and '?' matches one. At most 2 wildcards, at least 5 characters besides the wildcards, and no more than 63 characters in total.
val pageToken : kotlin.String = pageToken_example // kotlin.String | Token from nextPageToken in the previous response, needed from page 2 onward. Send it with the original keyword or pattern.
val fetchSize : kotlin.Int = 56 // kotlin.Int | Subdomains per page. 100 when the parameter is left out, and values above 10000 are capped at 10000.
try {
    val result : TyposquatSubdomainsResponse = apiInstance.subdomainTyposquatting(keyword, pattern, pageToken, fetchSize)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TyposquattingApi#subdomainTyposquatting")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TyposquattingApi#subdomainTyposquatting")
    e.printStackTrace()
}
```

### Parameters
| **keyword** | **kotlin.String**| Brand or label to find typo variants for. 3 to 63 characters, letters, digits and hyphens, a single label with no dots, and it cannot start or end with a hyphen. | [optional] |
| **pattern** | **kotlin.String**| Wildcard search string, where &#39;*&#39; matches any characters and &#39;?&#39; matches one. At most 2 wildcards, at least 5 characters besides the wildcards, and no more than 63 characters in total. | [optional] |
| **pageToken** | **kotlin.String**| Token from nextPageToken in the previous response, needed from page 2 onward. Send it with the original keyword or pattern. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fetchSize** | **kotlin.Int**| Subdomains per page. 100 when the parameter is left out, and values above 10000 are capped at 10000. | [optional] [default to 100] |

### Return type

[**TyposquatSubdomainsResponse**](TyposquatSubdomainsResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="typosquatting"></a>
# **typosquatting**
> TyposquattingResponse typosquatting(keyword, pattern, pageToken, includeCombos)

Typosquatting Lookup

Find typo variants of a brand. 5 credits per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = TyposquattingApi()
val keyword : kotlin.String = whoisfreaks // kotlin.String | 
val pattern : kotlin.String = whois* // kotlin.String | 
val pageToken : kotlin.String = pageToken_example // kotlin.String | 
val includeCombos : kotlin.Boolean = true // kotlin.Boolean | Set true to also return registered domains whose name starts with the keyword, such as googlepay.net for google. Works only with keyword and is ignored with pattern. Send it again with pageToken on every page.
try {
    val result : TyposquattingResponse = apiInstance.typosquatting(keyword, pattern, pageToken, includeCombos)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TyposquattingApi#typosquatting")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TyposquattingApi#typosquatting")
    e.printStackTrace()
}
```

### Parameters
| **keyword** | **kotlin.String**|  | [optional] |
| **pattern** | **kotlin.String**|  | [optional] |
| **pageToken** | **kotlin.String**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **includeCombos** | **kotlin.Boolean**| Set true to also return registered domains whose name starts with the keyword, such as googlepay.net for google. Works only with keyword and is ignored with pattern. Send it again with pageToken on every page. | [optional] [default to false] |

### Return type

[**TyposquattingResponse**](TyposquattingResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="typosquattingV31"></a>
# **typosquattingV31**
> TyposquattingResponseV31 typosquattingV31(keyword, pattern, pageToken, includeCombos)

Typosquatting Lookup with Variant Type (v3.1)

Find registered domains that look like a brand. Same request, results and price as v3.0; v3.1 also returns variantType for each domain, which says what kind of lookalike it is. Pass either keyword or pattern, not both. 5 credits per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = TyposquattingApi()
val keyword : kotlin.String = whoisfreaks // kotlin.String | Brand or label to find lookalike domains for. Pass either keyword or pattern, not both.
val pattern : kotlin.String = whois* // kotlin.String | Wildcard search string, where '*' matches any characters. Pass either keyword or pattern, not both.
val pageToken : kotlin.String = pageToken_example // kotlin.String | Token from nextPageToken in the previous response, needed from page 2 onward. Send it with the original keyword or pattern, and send includeCombos again if the first request used it.
val includeCombos : kotlin.Boolean = true // kotlin.Boolean | Set true to also return registered domains whose name starts with the keyword, such as googlepay.net for google. Works only with keyword and is ignored with pattern. Send it again with pageToken on every page.
try {
    val result : TyposquattingResponseV31 = apiInstance.typosquattingV31(keyword, pattern, pageToken, includeCombos)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TyposquattingApi#typosquattingV31")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TyposquattingApi#typosquattingV31")
    e.printStackTrace()
}
```

### Parameters
| **keyword** | **kotlin.String**| Brand or label to find lookalike domains for. Pass either keyword or pattern, not both. | [optional] |
| **pattern** | **kotlin.String**| Wildcard search string, where &#39;*&#39; matches any characters. Pass either keyword or pattern, not both. | [optional] |
| **pageToken** | **kotlin.String**| Token from nextPageToken in the previous response, needed from page 2 onward. Send it with the original keyword or pattern, and send includeCombos again if the first request used it. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **includeCombos** | **kotlin.Boolean**| Set true to also return registered domains whose name starts with the keyword, such as googlepay.net for google. Works only with keyword and is ignored with pattern. Send it again with pageToken on every page. | [optional] [default to false] |

### Return type

[**TyposquattingResponseV31**](TyposquattingResponseV31.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

