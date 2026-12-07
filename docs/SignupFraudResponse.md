
# SignupFraudResponse

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **requestId** | **kotlin.String** | ID of this check. Quote it when you contact support about a result. |  [optional] |
| **verdict** | [**inline**](#Verdict) | The decision for this signup. allow: let it through. review: add a step (email verification, CAPTCHA, phone check, or hold free credits). block: refuse it, or create the account without trial credits. |  [optional] |
| **riskScore** | **kotlin.Int** | Sum of the weights of the reasons that fired, capped to 0 to 100. Hard-block reasons set it to 100. |  [optional] |
| **riskLevel** | [**inline**](#RiskLevel) | low (0 to 39), medium (40 to 69) or high (70 to 100). |  [optional] |
| **reasons** | [**kotlin.collections.List&lt;SignupFraudReason&gt;**](SignupFraudReason.md) | Every signal that fired, hard blocks first, then by weight. Empty when nothing fired. |  [optional] |
| **email** | [**SignupFraudEmail**](SignupFraudEmail.md) |  |  [optional] |
| **domain** | [**SignupFraudDomain**](SignupFraudDomain.md) |  |  [optional] |
| **ip** | [**SignupFraudIp**](SignupFraudIp.md) |  |  [optional] |


<a id="Verdict"></a>
## Enum: verdict
| Name | Value |
| ---- | ----- |
| verdict | allow, review, block |


<a id="RiskLevel"></a>
## Enum: risk_level
| Name | Value |
| ---- | ----- |
| riskLevel | low, medium, high |



