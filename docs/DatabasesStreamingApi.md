# DatabasesStreamingApi

All URIs are relative to *https://api.whoisfreaks.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**streamDomainerCctld**](DatabasesStreamingApi.md#streamDomainerCctld) | **GET** /v3.3/stream/domainer/cctld | Stream newly registered ccTLD domains (CSV) |
| [**streamDomainerCctldCleaned**](DatabasesStreamingApi.md#streamDomainerCctldCleaned) | **GET** /v3.3/stream/domainer/cctld/cleaned | Stream cleaned newly registered ccTLD domains (CSV) |
| [**streamDomainerCctldCleanedEmail**](DatabasesStreamingApi.md#streamDomainerCctldCleanedEmail) | **GET** /v3.3/stream/domainer/cctld/cleaned/email | Stream cleaned newly registered ccTLD domains with an email (CSV) |
| [**streamDomainerCctldCleanedPhone**](DatabasesStreamingApi.md#streamDomainerCctldCleanedPhone) | **GET** /v3.3/stream/domainer/cctld/cleaned/phone | Stream cleaned newly registered ccTLD domains with a phone (CSV) |
| [**streamDomainerCctldCleanedSample**](DatabasesStreamingApi.md#streamDomainerCctldCleanedSample) | **GET** /v3.3/stream/domainer/sample/cctld/cleaned | Stream a sample of cleaned newly registered ccTLD domains (CSV) |
| [**streamDomainerCctldSample**](DatabasesStreamingApi.md#streamDomainerCctldSample) | **GET** /v3.3/stream/domainer/sample/cctld | Stream a sample of newly registered ccTLD domains (CSV) |
| [**streamDomainerDropped**](DatabasesStreamingApi.md#streamDomainerDropped) | **GET** /v3.3/stream/domainer/dropped | Stream dropped domains (CSV) |
| [**streamDomainerDroppedBacklinks**](DatabasesStreamingApi.md#streamDomainerDroppedBacklinks) | **GET** /v3.3/stream/domainer/dropped/backlinks | Stream dropped domains with backlinks (CSV) |
| [**streamDomainerDroppedBacklinksSample**](DatabasesStreamingApi.md#streamDomainerDroppedBacklinksSample) | **GET** /v3.3/stream/domainer/sample/dropped/backlinks | Stream a sample of dropped domains with backlinks (CSV) |
| [**streamDomainerDroppedSample**](DatabasesStreamingApi.md#streamDomainerDroppedSample) | **GET** /v3.3/stream/domainer/sample/dropped | Stream a sample of dropped domains (CSV) |
| [**streamDomainerExpired**](DatabasesStreamingApi.md#streamDomainerExpired) | **GET** /v3.3/stream/domainer/expired | Stream expiring domains (CSV) |
| [**streamDomainerExpiredCleaned**](DatabasesStreamingApi.md#streamDomainerExpiredCleaned) | **GET** /v3.3/stream/domainer/expired/cleaned | Stream cleaned expiring domains (CSV) |
| [**streamDomainerExpiredCleanedEmail**](DatabasesStreamingApi.md#streamDomainerExpiredCleanedEmail) | **GET** /v3.3/stream/domainer/expired/cleaned/email | Stream cleaned expiring domains with an email (CSV) |
| [**streamDomainerExpiredCleanedPhone**](DatabasesStreamingApi.md#streamDomainerExpiredCleanedPhone) | **GET** /v3.3/stream/domainer/expired/cleaned/phone | Stream cleaned expiring domains with a phone (CSV) |
| [**streamDomainerExpiredCleanedSample**](DatabasesStreamingApi.md#streamDomainerExpiredCleanedSample) | **GET** /v3.3/stream/domainer/sample/expired/cleaned | Stream a sample of cleaned expiring domains (CSV) |
| [**streamDomainerExpiredSample**](DatabasesStreamingApi.md#streamDomainerExpiredSample) | **GET** /v3.3/stream/domainer/sample/expired | Stream a sample of expiring domains (CSV) |
| [**streamDomainerGtld**](DatabasesStreamingApi.md#streamDomainerGtld) | **GET** /v3.3/stream/domainer/gtld | Stream newly registered gTLD domains (CSV) |
| [**streamDomainerGtldCleaned**](DatabasesStreamingApi.md#streamDomainerGtldCleaned) | **GET** /v3.3/stream/domainer/gtld/cleaned | Stream cleaned newly registered gTLD domains (CSV) |
| [**streamDomainerGtldCleanedEmail**](DatabasesStreamingApi.md#streamDomainerGtldCleanedEmail) | **GET** /v3.3/stream/domainer/gtld/cleaned/email | Stream cleaned newly registered gTLD domains with an email (CSV) |
| [**streamDomainerGtldCleanedPhone**](DatabasesStreamingApi.md#streamDomainerGtldCleanedPhone) | **GET** /v3.3/stream/domainer/gtld/cleaned/phone | Stream cleaned newly registered gTLD domains with a phone (CSV) |
| [**streamDomainerGtldCleanedSample**](DatabasesStreamingApi.md#streamDomainerGtldCleanedSample) | **GET** /v3.3/stream/domainer/sample/gtld/cleaned | Stream a sample of cleaned newly registered gTLD domains (CSV) |
| [**streamDomainerGtldSample**](DatabasesStreamingApi.md#streamDomainerGtldSample) | **GET** /v3.3/stream/domainer/sample/gtld | Stream a sample of newly registered gTLD domains (CSV) |
| [**streamThreatFeedMalware**](DatabasesStreamingApi.md#streamThreatFeedMalware) | **GET** /v3.4/stream/threat-feed/malware | Stream the daily malware threat feed (CSV) |
| [**streamThreatFeedMalwareSample**](DatabasesStreamingApi.md#streamThreatFeedMalwareSample) | **GET** /v3.4/stream/threat-feed/malware/sample | Stream a sample of the malware threat feed (CSV) |
| [**streamThreatFeedPhishing**](DatabasesStreamingApi.md#streamThreatFeedPhishing) | **GET** /v3.4/stream/threat-feed/phishing | Stream the daily phishing threat feed (CSV) |
| [**streamThreatFeedPhishingSample**](DatabasesStreamingApi.md#streamThreatFeedPhishingSample) | **GET** /v3.4/stream/threat-feed/phishing/sample | Stream a sample of the phishing threat feed (CSV) |
| [**streamThreatFeedSpam**](DatabasesStreamingApi.md#streamThreatFeedSpam) | **GET** /v3.4/stream/threat-feed/spam | Stream the daily spam threat feed (CSV) |
| [**streamThreatFeedSpamSample**](DatabasesStreamingApi.md#streamThreatFeedSpamSample) | **GET** /v3.4/stream/threat-feed/spam/sample | Stream a sample of the spam threat feed (CSV) |


<a id="streamDomainerCctld"></a>
# **streamDomainerCctld**
> kotlin.String streamDomainerCctld(date, whois, offset, limit)

Stream newly registered ccTLD domains (CSV)

Streams the daily file of newly registered ccTLD domains for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerCctld(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerCctld")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerCctld")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerCctldCleaned"></a>
# **streamDomainerCctldCleaned**
> kotlin.String streamDomainerCctldCleaned(date, whois, offset, limit)

Stream cleaned newly registered ccTLD domains (CSV)

Streams the daily file of cleaned newly registered ccTLD domains for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerCctldCleaned(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerCctldCleaned")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerCctldCleaned")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerCctldCleanedEmail"></a>
# **streamDomainerCctldCleanedEmail**
> kotlin.String streamDomainerCctldCleanedEmail(date, whois, offset, limit)

Stream cleaned newly registered ccTLD domains with an email (CSV)

Streams the daily file of cleaned newly registered ccTLD domains with an email for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerCctldCleanedEmail(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerCctldCleanedEmail")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerCctldCleanedEmail")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerCctldCleanedPhone"></a>
# **streamDomainerCctldCleanedPhone**
> kotlin.String streamDomainerCctldCleanedPhone(date, whois, offset, limit)

Stream cleaned newly registered ccTLD domains with a phone (CSV)

Streams the daily file of cleaned newly registered ccTLD domains with a phone for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerCctldCleanedPhone(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerCctldCleanedPhone")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerCctldCleanedPhone")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerCctldCleanedSample"></a>
# **streamDomainerCctldCleanedSample**
> kotlin.String streamDomainerCctldCleanedSample(whois, offset, limit)

Stream a sample of cleaned newly registered ccTLD domains (CSV)

Streams a fixed sample of cleaned newly registered ccTLD domains. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerCctldCleanedSample(whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerCctldCleanedSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerCctldCleanedSample")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerCctldSample"></a>
# **streamDomainerCctldSample**
> kotlin.String streamDomainerCctldSample(whois, offset, limit)

Stream a sample of newly registered ccTLD domains (CSV)

Streams a fixed sample of newly registered ccTLD domains. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerCctldSample(whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerCctldSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerCctldSample")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerDropped"></a>
# **streamDomainerDropped**
> kotlin.String streamDomainerDropped(date, whois, offset, limit)

Stream dropped domains (CSV)

Streams the daily file of dropped domains for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerDropped(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerDropped")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerDropped")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerDroppedBacklinks"></a>
# **streamDomainerDroppedBacklinks**
> kotlin.String streamDomainerDroppedBacklinks(date, whois, offset, limit)

Stream dropped domains with backlinks (CSV)

Streams the daily file of dropped domains with backlinks for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerDroppedBacklinks(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerDroppedBacklinks")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerDroppedBacklinks")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerDroppedBacklinksSample"></a>
# **streamDomainerDroppedBacklinksSample**
> kotlin.String streamDomainerDroppedBacklinksSample(whois, offset, limit)

Stream a sample of dropped domains with backlinks (CSV)

Streams a fixed sample of dropped domains with backlinks. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerDroppedBacklinksSample(whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerDroppedBacklinksSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerDroppedBacklinksSample")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerDroppedSample"></a>
# **streamDomainerDroppedSample**
> kotlin.String streamDomainerDroppedSample(whois, offset, limit)

Stream a sample of dropped domains (CSV)

Streams a fixed sample of dropped domains. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerDroppedSample(whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerDroppedSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerDroppedSample")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerExpired"></a>
# **streamDomainerExpired**
> kotlin.String streamDomainerExpired(date, whois, offset, limit)

Stream expiring domains (CSV)

Streams the daily file of expiring domains for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerExpired(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerExpired")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerExpired")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerExpiredCleaned"></a>
# **streamDomainerExpiredCleaned**
> kotlin.String streamDomainerExpiredCleaned(date, whois, offset, limit)

Stream cleaned expiring domains (CSV)

Streams the daily file of cleaned expiring domains for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerExpiredCleaned(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerExpiredCleaned")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerExpiredCleaned")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerExpiredCleanedEmail"></a>
# **streamDomainerExpiredCleanedEmail**
> kotlin.String streamDomainerExpiredCleanedEmail(date, whois, offset, limit)

Stream cleaned expiring domains with an email (CSV)

Streams the daily file of cleaned expiring domains with an email for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerExpiredCleanedEmail(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerExpiredCleanedEmail")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerExpiredCleanedEmail")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerExpiredCleanedPhone"></a>
# **streamDomainerExpiredCleanedPhone**
> kotlin.String streamDomainerExpiredCleanedPhone(date, whois, offset, limit)

Stream cleaned expiring domains with a phone (CSV)

Streams the daily file of cleaned expiring domains with a phone for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerExpiredCleanedPhone(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerExpiredCleanedPhone")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerExpiredCleanedPhone")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerExpiredCleanedSample"></a>
# **streamDomainerExpiredCleanedSample**
> kotlin.String streamDomainerExpiredCleanedSample(whois, offset, limit)

Stream a sample of cleaned expiring domains (CSV)

Streams a fixed sample of cleaned expiring domains. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerExpiredCleanedSample(whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerExpiredCleanedSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerExpiredCleanedSample")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerExpiredSample"></a>
# **streamDomainerExpiredSample**
> kotlin.String streamDomainerExpiredSample(whois, offset, limit)

Stream a sample of expiring domains (CSV)

Streams a fixed sample of expiring domains. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerExpiredSample(whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerExpiredSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerExpiredSample")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerGtld"></a>
# **streamDomainerGtld**
> kotlin.String streamDomainerGtld(date, whois, offset, limit)

Stream newly registered gTLD domains (CSV)

Streams the daily file of newly registered gTLD domains for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerGtld(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerGtld")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerGtld")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerGtldCleaned"></a>
# **streamDomainerGtldCleaned**
> kotlin.String streamDomainerGtldCleaned(date, whois, offset, limit)

Stream cleaned newly registered gTLD domains (CSV)

Streams the daily file of cleaned newly registered gTLD domains for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerGtldCleaned(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerGtldCleaned")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerGtldCleaned")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerGtldCleanedEmail"></a>
# **streamDomainerGtldCleanedEmail**
> kotlin.String streamDomainerGtldCleanedEmail(date, whois, offset, limit)

Stream cleaned newly registered gTLD domains with an email (CSV)

Streams the daily file of cleaned newly registered gTLD domains with an email for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerGtldCleanedEmail(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerGtldCleanedEmail")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerGtldCleanedEmail")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerGtldCleanedPhone"></a>
# **streamDomainerGtldCleanedPhone**
> kotlin.String streamDomainerGtldCleanedPhone(date, whois, offset, limit)

Stream cleaned newly registered gTLD domains with a phone (CSV)

Streams the daily file of cleaned newly registered gTLD domains with a phone for a given date. Pass whois&#x3D;true for the full WHOIS record with a CSV header, or whois&#x3D;false for domain names only. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerGtldCleanedPhone(date, whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerGtldCleanedPhone")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerGtldCleanedPhone")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerGtldCleanedSample"></a>
# **streamDomainerGtldCleanedSample**
> kotlin.String streamDomainerGtldCleanedSample(whois, offset, limit)

Stream a sample of cleaned newly registered gTLD domains (CSV)

Streams a fixed sample of cleaned newly registered gTLD domains. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerGtldCleanedSample(whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerGtldCleanedSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerGtldCleanedSample")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamDomainerGtldSample"></a>
# **streamDomainerGtldSample**
> kotlin.String streamDomainerGtldSample(whois, offset, limit)

Stream a sample of newly registered gTLD domains (CSV)

Streams a fixed sample of newly registered gTLD domains. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val whois : kotlin.Boolean = true // kotlin.Boolean | true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamDomainerGtldSample(whois, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamDomainerGtldSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamDomainerGtldSample")
    e.printStackTrace()
}
```

### Parameters
| **whois** | **kotlin.Boolean**| true streams the full WHOIS record per domain with a CSV header row; false streams only the domain names, one per line and with no header. The cleaned file types exist only in the WHOIS form, so pass true for those. | [optional] [default to false] |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamThreatFeedMalware"></a>
# **streamThreatFeedMalware**
> kotlin.String streamThreatFeedMalware(date, offset, limit)

Stream the daily malware threat feed (CSV)

Streams the daily malware threat feed for a given date. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamThreatFeedMalware(date, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamThreatFeedMalware")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamThreatFeedMalware")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamThreatFeedMalwareSample"></a>
# **streamThreatFeedMalwareSample**
> kotlin.String streamThreatFeedMalwareSample(offset, limit)

Stream a sample of the malware threat feed (CSV)

Streams a fixed sample of the malware threat feed. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamThreatFeedMalwareSample(offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamThreatFeedMalwareSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamThreatFeedMalwareSample")
    e.printStackTrace()
}
```

### Parameters
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamThreatFeedPhishing"></a>
# **streamThreatFeedPhishing**
> kotlin.String streamThreatFeedPhishing(date, offset, limit)

Stream the daily phishing threat feed (CSV)

Streams the daily phishing threat feed for a given date. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamThreatFeedPhishing(date, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamThreatFeedPhishing")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamThreatFeedPhishing")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamThreatFeedPhishingSample"></a>
# **streamThreatFeedPhishingSample**
> kotlin.String streamThreatFeedPhishingSample(offset, limit)

Stream a sample of the phishing threat feed (CSV)

Streams a fixed sample of the phishing threat feed. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamThreatFeedPhishingSample(offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamThreatFeedPhishingSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamThreatFeedPhishingSample")
    e.printStackTrace()
}
```

### Parameters
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamThreatFeedSpam"></a>
# **streamThreatFeedSpam**
> kotlin.String streamThreatFeedSpam(date, offset, limit)

Stream the daily spam threat feed (CSV)

Streams the daily spam threat feed for a given date. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val date : java.time.LocalDate = 2026-10-01 // java.time.LocalDate | yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints.
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamThreatFeedSpam(date, offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamThreatFeedSpam")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamThreatFeedSpam")
    e.printStackTrace()
}
```

### Parameters
| **date** | **java.time.LocalDate**| yyyy-MM-dd. Streaming always requires a date, unlike the download endpoints. | |
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization


Configure ApiKeyAuth:
    ApiClient.apiKey["apiKey"] = ""
    ApiClient.apiKeyPrefix["apiKey"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

<a id="streamThreatFeedSpamSample"></a>
# **streamThreatFeedSpamSample**
> kotlin.String streamThreatFeedSpamSample(offset, limit)

Stream a sample of the spam threat feed (CSV)

Streams a fixed sample of the spam threat feed. No API key and no date are needed, so it is the quickest way to check the schema. Rows are streamed as plain uncompressed CSV text, so a parser can start on the first row while the rest is still arriving. Use offset and limit to walk the file in pages.

### Example
```kotlin
// Import classes:
//import com.whoisfreaks.client.infrastructure.*
//import com.whoisfreaks.client.models.*

val apiInstance = DatabasesStreamingApi()
val offset : kotlin.Long = 0 // kotlin.Long | Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one.
val limit : kotlin.Long = 100 // kotlin.Long | Maximum data rows to return. Omit for the whole file. limit=0 returns the header row on its own.
try {
    val result : kotlin.String = apiInstance.streamThreatFeedSpamSample(offset, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DatabasesStreamingApi#streamThreatFeedSpamSample")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DatabasesStreamingApi#streamThreatFeedSpamSample")
    e.printStackTrace()
}
```

### Parameters
| **offset** | **kotlin.Long**| Data rows to skip from the start of the file. The header row is never counted. Rows are skipped by reading forward, so a large offset costs more than a small one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Long**| Maximum data rows to return. Omit for the whole file. limit&#x3D;0 returns the header row on its own. | [optional] |

### Return type

**kotlin.String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json

