# ContactDetailsApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**contactDetails**](ContactDetailsApi.md#contactDetails) | **GET** /v1.0/contact-details | Contact Details Lookup |


<a id="contactDetails"></a>
# **contactDetails**
> ContactDetailsResponse contactDetails(domainName, type, page)

Contact Details Lookup

Returns the emails, phone numbers and fax numbers a website publishes for itself, each with the page it was found on and the dates it was first and last seen in our crawl. Phone and fax numbers are in E.164 form. Contacts that belong to someone else (other companies&#39; emails, values from long lists and directories, values shared by many websites, and people-search or public-records sites) are filtered out. Up to 100 contacts per page.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = ContactDetailsApi()
val domainName : kotlin.String = cloudflare.com // kotlin.String | The website to look up, e.g. cloudflare.com or shop.example.com. A full URL and internationalized names are accepted too. A leading www. is removed, so www.example.com and example.com return the same record; any other subdomain is looked up as its own record.
val type : kotlin.String = type_example // kotlin.String | Returns only that type (any case), best first, with only that type's total. Leave it out to get all three types in one list, with a total for each.
val page : kotlin.Int = 56 // kotlin.Int | Page number, starting at 1. Each page holds up to 100 contacts.
try {
    val result : ContactDetailsResponse = apiInstance.contactDetails(domainName, type, page)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContactDetailsApi#contactDetails")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContactDetailsApi#contactDetails")
    e.printStackTrace()
}
```

### Parameters
| **domainName** | **kotlin.String**| The website to look up, e.g. cloudflare.com or shop.example.com. A full URL and internationalized names are accepted too. A leading www. is removed, so www.example.com and example.com return the same record; any other subdomain is looked up as its own record. | |
| **type** | **kotlin.String**| Returns only that type (any case), best first, with only that type&#39;s total. Leave it out to get all three types in one list, with a total for each. | [optional] [enum: email, phone, fax] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **page** | **kotlin.Int**| Page number, starting at 1. Each page holds up to 100 contacts. | [optional] [default to 1] |

### Return type

[**ContactDetailsResponse**](ContactDetailsResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

