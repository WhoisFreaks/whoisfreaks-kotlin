
# SslResponseV2

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **domainName** | **kotlin.String** |  |  [optional] |
| **queryTime** | **kotlin.String** | yyyy-MM-dd HH:mm:ss |  [optional] |
| **ipAddress** | **kotlin.String** | IP address the non-SNI certificates were fetched from |  [optional] |
| **sniSslCertificates** | [**kotlin.collections.List&lt;SslCertificate&gt;**](SslCertificate.md) |  |  [optional] |
| **nonSniSslCertificates** | [**kotlin.collections.List&lt;SslCertificate&gt;**](SslCertificate.md) |  |  [optional] |
| **sniSslRaw** | **kotlin.String** | Raw PEM of the SNI certificates, with sslRaw&#x3D;true |  [optional] |
| **nonSniSslRaw** | **kotlin.String** | Raw PEM of the non-SNI certificates, with sslRaw&#x3D;true |  [optional] |



