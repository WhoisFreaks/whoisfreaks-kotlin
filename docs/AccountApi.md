# AccountApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**accountUsage**](AccountApi.md#accountUsage) | **GET** /v1.0/whoisapi/usage | Account Usage |
| [**databaseFileStatus**](AccountApi.md#databaseFileStatus) | **GET** /v3.4/status | Database File Status (Public) |
| [**rotateApiKey**](AccountApi.md#rotateApiKey) | **GET** /v1.0/api-key/rotate | Rotate API Key |


<a id="accountUsage"></a>
# **accountUsage**
> AccountUsageResponse accountUsage()

Account Usage

Account Usage. Returns the file/snapshot described by this operation.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = AccountApi()
try {
    val result : AccountUsageResponse = apiInstance.accountUsage()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountUsage")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountUsage")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**AccountUsageResponse**](AccountUsageResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="databaseFileStatus"></a>
# **databaseFileStatus**
> DatabaseFileStatus databaseFileStatus()

Database File Status (Public)

No API key required. Returns freshness of all downloadable files.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = AccountApi()
try {
    val result : DatabaseFileStatus = apiInstance.databaseFileStatus()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#databaseFileStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#databaseFileStatus")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**DatabaseFileStatus**](DatabaseFileStatus.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="rotateApiKey"></a>
# **rotateApiKey**
> kotlin.String rotateApiKey()

Rotate API Key

Replaces your API key with a new one. The old key keeps working for 7 more days, and the key cannot be rotated again until then.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = AccountApi()
try {
    val result : kotlin.String = apiInstance.rotateApiKey()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#rotateApiKey")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#rotateApiKey")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain

