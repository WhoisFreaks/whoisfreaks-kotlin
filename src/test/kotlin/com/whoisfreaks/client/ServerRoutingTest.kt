package com.whoisfreaks.client

import com.whoisfreaks.client.apis.AccountApi
import com.whoisfreaks.client.apis.DatabasesWHOISApi
import com.whoisfreaks.client.apis.WHOISApi
import com.whoisfreaks.client.infrastructure.ApiClient
import io.kotlintest.shouldBe
import io.kotlintest.specs.StringSpec
import okhttp3.HttpUrl
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

/**
 * Guards the operation-level server routing added by generator/templates/kotlin
 * (WhoisFreaks overlay, not generated). Every call is answered by an interceptor,
 * so the test needs no network.
 */
class ServerRoutingTest : StringSpec() {
    private val seen = mutableListOf<HttpUrl>()

    private val client = OkHttpClient.Builder()
        .addInterceptor(Interceptor { chain ->
            seen += chain.request().url
            Response.Builder()
                .request(chain.request())
                .protocol(Protocol.HTTP_1_1)
                .code(404)
                .message("Not Found")
                .body("{}".toResponseBody("application/json".toMediaType()))
                .build()
        })
        .build()

    private fun urlOf(call: () -> Unit): HttpUrl {
        seen.clear()
        call()
        return seen.single()
    }

    init {
        ApiClient.apiKey["apiKey"] = "test-key"

        "live lookups go to the default API host with the apiKey" {
            val url = urlOf { WHOISApi(client = client).whoisLiveWithHttpInfo("example.com", null) }
            url.host shouldBe "api.whoisfreaks.com"
            url.queryParameter("apiKey") shouldBe "test-key"
        }

        "database downloads go to their spec server with the apiKey" {
            val url = urlOf { DatabasesWHOISApi(client = client).dbWhoisDailyWithHttpInfo(null) }
            url.host shouldBe "files.whoisfreaks.com"
            url.queryParameter("apiKey") shouldBe "test-key"
        }

        "public operations go to their spec server without the apiKey" {
            val url = urlOf { AccountApi(client = client).databaseFileStatusWithHttpInfo() }
            url.host shouldBe "files.whoisfreaks.com"
            url.queryParameter("apiKey") shouldBe null
        }

        "a caller-supplied basePath wins for every operation" {
            val base = "http://127.0.0.1:8089"
            val live = urlOf { WHOISApi(base, client).whoisLiveWithHttpInfo("example.com", null) }
            val db = urlOf { DatabasesWHOISApi(base, client).dbWhoisDailyWithHttpInfo(null) }
            val status = urlOf { AccountApi(base, client).databaseFileStatusWithHttpInfo() }
            listOf(live, db, status).map { "${it.host}:${it.port}" } shouldBe List(3) { "127.0.0.1:8089" }
        }
    }
}
