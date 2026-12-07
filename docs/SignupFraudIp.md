
# SignupFraudIp

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **address** | **kotlin.String** | The IP as sent. |  [optional] |
| **isPublic** | **kotlin.Boolean** | false for private or reserved IPs; then no IP lookup is made and private_ip is added. |  [optional] |
| **countryCode** | **kotlin.String** | ISO 3166-1 alpha-2 country of the IP. |  [optional] |
| **countryName** | **kotlin.String** | Country name. |  [optional] |
| **asn** | **kotlin.String** | Autonomous system number. |  [optional] |
| **asOrganization** | **kotlin.String** | Organization that owns the AS. |  [optional] |
| **asType** | **kotlin.String** | Type of network, as reported by the IP Reputation API. |  [optional] |
| **threatScore** | **kotlin.Int** | 0 to 100; 50 or more adds elevated_threat_ip, 75 or more high_threat_ip. |  [optional] |
| **isVpn** | **kotlin.Boolean** | VPN service. |  [optional] |
| **isProxy** | **kotlin.Boolean** | Proxy. |  [optional] |
| **isResidentialProxy** | **kotlin.Boolean** | Residential proxy network. |  [optional] |
| **isTor** | **kotlin.Boolean** | Tor exit node. |  [optional] |
| **isRelay** | **kotlin.Boolean** | Privacy relay egress, such as iCloud Private Relay. |  [optional] |
| **isAnonymous** | **kotlin.Boolean** | Any anonymizer (VPN, proxy, Tor or relay). |  [optional] |
| **isKnownAttacker** | **kotlin.Boolean** | Known source of attacks. |  [optional] |
| **isBot** | **kotlin.Boolean** | Bot activity seen from this IP. |  [optional] |
| **isKnownGoodBot** | **kotlin.Boolean** | A known good bot, such as a search engine crawler. |  [optional] |
| **isSpam** | **kotlin.Boolean** | Associated with spam. |  [optional] |
| **isCloudProvider** | **kotlin.Boolean** | Cloud or hosting provider. |  [optional] |
| **cloudProvider** | **kotlin.String** | Name of the cloud provider, when known. |  [optional] |
| **isCorporateGateway** | **kotlin.Boolean** | Corporate secure web gateway (Zscaler, Netskope...); lowers the score. |  [optional] |



