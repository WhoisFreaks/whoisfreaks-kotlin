
# SignupFraudDomainReputation

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **verdict** | **kotlin.String** | Domain Reputation verdict. |  [optional] |
| **severity** | **kotlin.String** | Severity of the main threat. |  [optional] |
| **confidence** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | Confidence of the verdict, 0 to 1. |  [optional] |
| **trustScore** | **kotlin.Int** | 0 to 100; higher is more trustworthy. |  [optional] |
| **trustBand** | **kotlin.String** | Band of trust_score. |  [optional] |
| **isDga** | **kotlin.Boolean** | The name looks algorithmically generated. |  [optional] |
| **dgaScore** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | 0 to 1 DGA likelihood. |  [optional] |
| **threatTypes** | **kotlin.collections.List&lt;kotlin.String&gt;** | Threat categories matched, such as phishing or spam. |  [optional] |
| **pivotMatches** | [**kotlin.collections.List&lt;SignupFraudDomainReputationPivotMatchesInner&gt;**](SignupFraudDomainReputationPivotMatchesInner.md) | Infrastructure shared with known malicious domains. |  [optional] |
| **recommendedAction** | **kotlin.String** | Domain Reputation&#39;s own recommendation. |  [optional] |
| **deliverabilityScore** | **kotlin.Int** | Email setup score, 0 to 100. |  [optional] |
| **deliverabilityGrade** | **kotlin.String** | Grade of deliverability_score. |  [optional] |
| **dkimFound** | **kotlin.Boolean** | A DKIM selector was found. |  [optional] |
| **whyFlagged** | **kotlin.collections.List&lt;kotlin.String&gt;** | Human-readable reasons from Domain Reputation. |  [optional] |



