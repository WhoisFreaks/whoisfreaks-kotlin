
# TyposquattingDomainV31

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **domainName** | **kotlin.String** |  |  [optional] |
| **createDate** | **kotlin.String** |  |  [optional] |
| **expiryDate** | **kotlin.String** |  |  [optional] |
| **lastSeen** | **kotlin.String** |  |  [optional] |
| **isDropped** | **kotlin.Boolean** |  |  [optional] |
| **variantType** | [**inline**](#VariantType) | Kind of lookalike the domain is. typo: a misspelling. keyboard_slip: one letter swapped for the key beside it. homoglyph: looks like the brand, such as 0 for o or a Cyrillic letter in an xn-- name. added_word: the brand plus a word. other_extension: the exact name on any extension. pattern_match: only matches the wildcards of the pattern. |  [optional] |


<a id="VariantType"></a>
## Enum: variantType
| Name | Value |
| ---- | ----- |
| variantType | typo, keyboard_slip, homoglyph, added_word, other_extension, pattern_match |



