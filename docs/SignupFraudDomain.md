
# SignupFraudDomain

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** | The email&#39;s domain. |  [optional] |
| **isTrustedProvider** | **kotlin.Boolean** | Well-established email provider. |  [optional] |
| **isKnownAbusive** | **kotlin.Boolean** | Known disposable or abusive email provider (a hard block). |  [optional] |
| **registered** | **kotlin.Boolean** | The domain is registered. |  [optional] |
| **createdDate** | [**java.time.LocalDate**](java.time.LocalDate.md) | Registration date. |  [optional] |
| **updatedDate** | [**java.time.LocalDate**](java.time.LocalDate.md) | Last update of the registration. |  [optional] |
| **expiryDate** | [**java.time.LocalDate**](java.time.LocalDate.md) | Expiry date. |  [optional] |
| **ageDays** | **kotlin.Int** | Days since registration. |  [optional] |
| **registrar** | **kotlin.String** | Registrar name. |  [optional] |
| **privacyWhois** | **kotlin.Boolean** | The registrant is hidden or redacted. |  [optional] |
| **mxRecords** | **kotlin.collections.List&lt;kotlin.String&gt;** | The domain&#39;s mail servers. |  [optional] |
| **mxProvider** | **kotlin.String** | Mail provider recognised from the MX records, such as google, microsoft, zoho, proofpoint. |  [optional] |
| **hasNullMx** | **kotlin.Boolean** | The domain publishes a null MX and accepts no email (a hard block). |  [optional] |
| **disposableMxHost** | **kotlin.String** | The mail server shared with known disposable services, when one is found. |  [optional] |
| **hasSpf** | **kotlin.Boolean** | The domain publishes an SPF record. |  [optional] |
| **hasDmarc** | **kotlin.Boolean** | The domain publishes a DMARC record. |  [optional] |
| **dmarcPolicy** | **kotlin.String** | The DMARC policy, when DMARC exists. |  [optional] |
| **isRiskyTld** | **kotlin.Boolean** | The TLD is frequently abused. |  [optional] |
| **isSpamListed** | **kotlin.Boolean** | The domain is listed in spam databases. |  [optional] |
| **reputation** | [**SignupFraudDomainReputation**](SignupFraudDomainReputation.md) |  |  [optional] |



