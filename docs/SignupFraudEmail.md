
# SignupFraudEmail

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **address** | **kotlin.String** | The address as sent. |  [optional] |
| **normalized** | **kotlin.String** | The address with +tags removed (and dots removed for Gmail). |  [optional] |
| **isFreeProvider** | **kotlin.Boolean** | The domain is a free mail provider such as Gmail or Outlook. |  [optional] |
| **isDisposable** | **kotlin.Boolean** | The domain is a disposable or temporary email service. |  [optional] |
| **isRole** | **kotlin.Boolean** | Role or shared address (admin@, info@, support@...). |  [optional] |
| **isSubaddressed** | **kotlin.Boolean** | The address uses a +tag. |  [optional] |
| **isRelay** | **kotlin.Boolean** | Privacy relay or alias, such as Apple Hide My Email. |  [optional] |
| **usernameRandomScore** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | 0 to 1, how machine-generated the username looks. Higher is more random. |  [optional] |
| **didYouMean** | **kotlin.String** | The likely intended address when the domain looks like a typo of a popular mail domain. Present only then. |  [optional] |
| **deliverability** | [**inline**](#Deliverability) | Result of the mailbox check. Present only when the mailbox was checked. |  [optional] |
| **isCatchAll** | **kotlin.Boolean** | The domain accepts mail for any address. Mailbox check only. |  [optional] |
| **isMailboxFull** | **kotlin.Boolean** | The mailbox is full, often a sign it is abandoned. Mailbox check only. |  [optional] |


<a id="Deliverability"></a>
## Enum: deliverability
| Name | Value |
| ---- | ----- |
| deliverability | valid, accept_all, invalid, risky, unknown, app_server_blocked |



