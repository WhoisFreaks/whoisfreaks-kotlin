# SignupFraudDetectionApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**signupFraudCheck**](SignupFraudDetectionApi.md#signupFraudCheck) | **POST** /v1.0/signup/fraud | Signup Fraud Check |


<a id="signupFraudCheck"></a>
# **signupFraudCheck**
> SignupFraudResponse signupFraudCheck(signupFraudRequest)

Signup Fraud Check

Send the email address from your signup form, and optionally the signup IP and the country the user gave, and get back one decision (allow, review or block), a risk score from 0 to 100 and the reasons behind it. The mailbox, the email&#39;s domain (WHOIS, DNS and Domain Reputation) and the IP (IP Reputation) are checked in parallel; the answer comes within 5 seconds, or 15 seconds with deep_search. If one check is slow or fails, the API still answers 200 with a verdict from the checks that completed. Emails and IPs are not stored or logged.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = SignupFraudDetectionApi()
val signupFraudRequest : SignupFraudRequest = {"email":"john.doe+trial3@quickmail-hub.xyz","ip":"185.220.101.4","country":"DE","deep_search":false} // SignupFraudRequest | 
try {
    val result : SignupFraudResponse = apiInstance.signupFraudCheck(signupFraudRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SignupFraudDetectionApi#signupFraudCheck")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SignupFraudDetectionApi#signupFraudCheck")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **signupFraudRequest** | [**SignupFraudRequest**](SignupFraudRequest.md)|  | |

### Return type

[**SignupFraudResponse**](SignupFraudResponse.md)

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

