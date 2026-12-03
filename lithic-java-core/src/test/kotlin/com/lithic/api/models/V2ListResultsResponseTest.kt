// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.lithic.api.core.JsonValue
import com.lithic.api.core.jsonMapper
import com.lithic.api.errors.LithicInvalidDataException
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class V2ListResultsResponseTest {

    @Test
    fun ofAuthorizationResult() {
        val authorizationResult =
            V2ListResultsResponse.AuthorizationResult.builder()
                .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction(
                    V2ListResultsResponse.AuthorizationResult.Action.DeclineActionAuthorization
                        .builder()
                        .code(
                            V2ListResultsResponse.AuthorizationResult.Action
                                .DeclineActionAuthorization
                                .DetailedResult
                                .APPROVED
                        )
                        .type(
                            V2ListResultsResponse.AuthorizationResult.Action
                                .DeclineActionAuthorization
                                .Type
                                .DECLINE
                        )
                        .explanation("explanation")
                        .build()
                )
                .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .eventStream(V2ListResultsResponse.AuthorizationResult.EventStream.AUTHORIZATION)
                .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .mode(V2ListResultsResponse.AuthorizationResult.AuthRuleState.ACTIVE)
                .ruleVersion(0L)
                .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val v2ListResultsResponse = V2ListResultsResponse.ofAuthorizationResult(authorizationResult)

        assertThat(v2ListResultsResponse.authorizationResult()).contains(authorizationResult)
        assertThat(v2ListResultsResponse.asaFallbackAuthorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.authentication3dsResult()).isEmpty
        assertThat(v2ListResultsResponse.tokenizationResult()).isEmpty
        assertThat(v2ListResultsResponse.achResult()).isEmpty
        assertThat(v2ListResultsResponse.cardTransactionUpdateResult()).isEmpty
        assertThat(v2ListResultsResponse.achPaymentUpdateResult()).isEmpty
    }

    @Test
    fun ofAuthorizationResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val v2ListResultsResponse =
            V2ListResultsResponse.ofAuthorizationResult(
                V2ListResultsResponse.AuthorizationResult.builder()
                    .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction(
                        V2ListResultsResponse.AuthorizationResult.Action.DeclineActionAuthorization
                            .builder()
                            .code(
                                V2ListResultsResponse.AuthorizationResult.Action
                                    .DeclineActionAuthorization
                                    .DetailedResult
                                    .APPROVED
                            )
                            .type(
                                V2ListResultsResponse.AuthorizationResult.Action
                                    .DeclineActionAuthorization
                                    .Type
                                    .DECLINE
                            )
                            .explanation("explanation")
                            .build()
                    )
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .eventStream(
                        V2ListResultsResponse.AuthorizationResult.EventStream.AUTHORIZATION
                    )
                    .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .mode(V2ListResultsResponse.AuthorizationResult.AuthRuleState.ACTIVE)
                    .ruleVersion(0L)
                    .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val roundtrippedV2ListResultsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(v2ListResultsResponse),
                jacksonTypeRef<V2ListResultsResponse>(),
            )

        assertThat(roundtrippedV2ListResultsResponse).isEqualTo(v2ListResultsResponse)
    }

    @Test
    fun ofAsaFallbackAuthorizationResult() {
        val asaFallbackAuthorizationResult =
            V2ListResultsResponse.AsaFallbackAuthorizationResult.builder()
                .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction(
                    V2ListResultsResponse.AsaFallbackAuthorizationResult.Action
                        .DeclineActionAuthorization
                        .builder()
                        .code(
                            V2ListResultsResponse.AsaFallbackAuthorizationResult.Action
                                .DeclineActionAuthorization
                                .DetailedResult
                                .APPROVED
                        )
                        .type(
                            V2ListResultsResponse.AsaFallbackAuthorizationResult.Action
                                .DeclineActionAuthorization
                                .Type
                                .DECLINE
                        )
                        .build()
                )
                .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .eventStream(
                    V2ListResultsResponse.AsaFallbackAuthorizationResult.EventStream
                        .ASA_FALLBACK_AUTHORIZATION
                )
                .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .mode(V2ListResultsResponse.AsaFallbackAuthorizationResult.AuthRuleState.ACTIVE)
                .ruleVersion(0L)
                .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val v2ListResultsResponse =
            V2ListResultsResponse.ofAsaFallbackAuthorizationResult(asaFallbackAuthorizationResult)

        assertThat(v2ListResultsResponse.authorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.asaFallbackAuthorizationResult())
            .contains(asaFallbackAuthorizationResult)
        assertThat(v2ListResultsResponse.authentication3dsResult()).isEmpty
        assertThat(v2ListResultsResponse.tokenizationResult()).isEmpty
        assertThat(v2ListResultsResponse.achResult()).isEmpty
        assertThat(v2ListResultsResponse.cardTransactionUpdateResult()).isEmpty
        assertThat(v2ListResultsResponse.achPaymentUpdateResult()).isEmpty
    }

    @Test
    fun ofAsaFallbackAuthorizationResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val v2ListResultsResponse =
            V2ListResultsResponse.ofAsaFallbackAuthorizationResult(
                V2ListResultsResponse.AsaFallbackAuthorizationResult.builder()
                    .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction(
                        V2ListResultsResponse.AsaFallbackAuthorizationResult.Action
                            .DeclineActionAuthorization
                            .builder()
                            .code(
                                V2ListResultsResponse.AsaFallbackAuthorizationResult.Action
                                    .DeclineActionAuthorization
                                    .DetailedResult
                                    .APPROVED
                            )
                            .type(
                                V2ListResultsResponse.AsaFallbackAuthorizationResult.Action
                                    .DeclineActionAuthorization
                                    .Type
                                    .DECLINE
                            )
                            .build()
                    )
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .eventStream(
                        V2ListResultsResponse.AsaFallbackAuthorizationResult.EventStream
                            .ASA_FALLBACK_AUTHORIZATION
                    )
                    .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .mode(V2ListResultsResponse.AsaFallbackAuthorizationResult.AuthRuleState.ACTIVE)
                    .ruleVersion(0L)
                    .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val roundtrippedV2ListResultsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(v2ListResultsResponse),
                jacksonTypeRef<V2ListResultsResponse>(),
            )

        assertThat(roundtrippedV2ListResultsResponse).isEqualTo(v2ListResultsResponse)
    }

    @Test
    fun ofAuthentication3dsResult() {
        val authentication3dsResult =
            V2ListResultsResponse.Authentication3dsResult.builder()
                .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction(
                    V2ListResultsResponse.Authentication3dsResult.Action.builder()
                        .type(
                            V2ListResultsResponse.Authentication3dsResult.Action
                                .Authentication3dsAction
                                .DECLINE
                        )
                        .explanation("explanation")
                        .build()
                )
                .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .eventStream(
                    V2ListResultsResponse.Authentication3dsResult.EventStream
                        .THREE_DS_AUTHENTICATION
                )
                .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .mode(V2ListResultsResponse.Authentication3dsResult.AuthRuleState.ACTIVE)
                .ruleVersion(0L)
                .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val v2ListResultsResponse =
            V2ListResultsResponse.ofAuthentication3dsResult(authentication3dsResult)

        assertThat(v2ListResultsResponse.authorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.asaFallbackAuthorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.authentication3dsResult())
            .contains(authentication3dsResult)
        assertThat(v2ListResultsResponse.tokenizationResult()).isEmpty
        assertThat(v2ListResultsResponse.achResult()).isEmpty
        assertThat(v2ListResultsResponse.cardTransactionUpdateResult()).isEmpty
        assertThat(v2ListResultsResponse.achPaymentUpdateResult()).isEmpty
    }

    @Test
    fun ofAuthentication3dsResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val v2ListResultsResponse =
            V2ListResultsResponse.ofAuthentication3dsResult(
                V2ListResultsResponse.Authentication3dsResult.builder()
                    .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction(
                        V2ListResultsResponse.Authentication3dsResult.Action.builder()
                            .type(
                                V2ListResultsResponse.Authentication3dsResult.Action
                                    .Authentication3dsAction
                                    .DECLINE
                            )
                            .explanation("explanation")
                            .build()
                    )
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .eventStream(
                        V2ListResultsResponse.Authentication3dsResult.EventStream
                            .THREE_DS_AUTHENTICATION
                    )
                    .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .mode(V2ListResultsResponse.Authentication3dsResult.AuthRuleState.ACTIVE)
                    .ruleVersion(0L)
                    .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val roundtrippedV2ListResultsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(v2ListResultsResponse),
                jacksonTypeRef<V2ListResultsResponse>(),
            )

        assertThat(roundtrippedV2ListResultsResponse).isEqualTo(v2ListResultsResponse)
    }

    @Test
    fun ofTokenizationResult() {
        val tokenizationResult =
            V2ListResultsResponse.TokenizationResult.builder()
                .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction(
                    V2ListResultsResponse.TokenizationResult.Action.DeclineActionTokenization
                        .builder()
                        .type(
                            V2ListResultsResponse.TokenizationResult.Action
                                .DeclineActionTokenization
                                .Type
                                .DECLINE
                        )
                        .explanation("explanation")
                        .reason(
                            V2ListResultsResponse.TokenizationResult.Action
                                .DeclineActionTokenization
                                .Reason
                                .ACCOUNT_SCORE_1
                        )
                        .build()
                )
                .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .eventStream(V2ListResultsResponse.TokenizationResult.EventStream.TOKENIZATION)
                .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .mode(V2ListResultsResponse.TokenizationResult.AuthRuleState.ACTIVE)
                .ruleVersion(0L)
                .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val v2ListResultsResponse = V2ListResultsResponse.ofTokenizationResult(tokenizationResult)

        assertThat(v2ListResultsResponse.authorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.asaFallbackAuthorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.authentication3dsResult()).isEmpty
        assertThat(v2ListResultsResponse.tokenizationResult()).contains(tokenizationResult)
        assertThat(v2ListResultsResponse.achResult()).isEmpty
        assertThat(v2ListResultsResponse.cardTransactionUpdateResult()).isEmpty
        assertThat(v2ListResultsResponse.achPaymentUpdateResult()).isEmpty
    }

    @Test
    fun ofTokenizationResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val v2ListResultsResponse =
            V2ListResultsResponse.ofTokenizationResult(
                V2ListResultsResponse.TokenizationResult.builder()
                    .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction(
                        V2ListResultsResponse.TokenizationResult.Action.DeclineActionTokenization
                            .builder()
                            .type(
                                V2ListResultsResponse.TokenizationResult.Action
                                    .DeclineActionTokenization
                                    .Type
                                    .DECLINE
                            )
                            .explanation("explanation")
                            .reason(
                                V2ListResultsResponse.TokenizationResult.Action
                                    .DeclineActionTokenization
                                    .Reason
                                    .ACCOUNT_SCORE_1
                            )
                            .build()
                    )
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .eventStream(V2ListResultsResponse.TokenizationResult.EventStream.TOKENIZATION)
                    .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .mode(V2ListResultsResponse.TokenizationResult.AuthRuleState.ACTIVE)
                    .ruleVersion(0L)
                    .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val roundtrippedV2ListResultsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(v2ListResultsResponse),
                jacksonTypeRef<V2ListResultsResponse>(),
            )

        assertThat(roundtrippedV2ListResultsResponse).isEqualTo(v2ListResultsResponse)
    }

    @Test
    fun ofAchResult() {
        val achResult =
            V2ListResultsResponse.AchResult.builder()
                .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction(
                    V2ListResultsResponse.AchResult.Action.ApproveActionAch.builder()
                        .type(V2ListResultsResponse.AchResult.Action.ApproveActionAch.Type.APPROVE)
                        .explanation("explanation")
                        .build()
                )
                .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .eventStream(V2ListResultsResponse.AchResult.EventStream.ACH_CREDIT_RECEIPT)
                .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .mode(V2ListResultsResponse.AchResult.AuthRuleState.ACTIVE)
                .ruleVersion(0L)
                .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val v2ListResultsResponse = V2ListResultsResponse.ofAchResult(achResult)

        assertThat(v2ListResultsResponse.authorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.asaFallbackAuthorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.authentication3dsResult()).isEmpty
        assertThat(v2ListResultsResponse.tokenizationResult()).isEmpty
        assertThat(v2ListResultsResponse.achResult()).contains(achResult)
        assertThat(v2ListResultsResponse.cardTransactionUpdateResult()).isEmpty
        assertThat(v2ListResultsResponse.achPaymentUpdateResult()).isEmpty
    }

    @Test
    fun ofAchResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val v2ListResultsResponse =
            V2ListResultsResponse.ofAchResult(
                V2ListResultsResponse.AchResult.builder()
                    .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction(
                        V2ListResultsResponse.AchResult.Action.ApproveActionAch.builder()
                            .type(
                                V2ListResultsResponse.AchResult.Action.ApproveActionAch.Type.APPROVE
                            )
                            .explanation("explanation")
                            .build()
                    )
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .eventStream(V2ListResultsResponse.AchResult.EventStream.ACH_CREDIT_RECEIPT)
                    .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .mode(V2ListResultsResponse.AchResult.AuthRuleState.ACTIVE)
                    .ruleVersion(0L)
                    .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val roundtrippedV2ListResultsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(v2ListResultsResponse),
                jacksonTypeRef<V2ListResultsResponse>(),
            )

        assertThat(roundtrippedV2ListResultsResponse).isEqualTo(v2ListResultsResponse)
    }

    @Test
    fun ofCardTransactionUpdateResult() {
        val cardTransactionUpdateResult =
            V2ListResultsResponse.CardTransactionUpdateResult.builder()
                .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction(
                    V2ListResultsResponse.CardTransactionUpdateResult.Action.TagAction.builder()
                        .key("key")
                        .type(
                            V2ListResultsResponse.CardTransactionUpdateResult.Action.TagAction.Type
                                .TAG
                        )
                        .value("value")
                        .explanation("explanation")
                        .build()
                )
                .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .eventStream(
                    V2ListResultsResponse.CardTransactionUpdateResult.EventStream
                        .CARD_TRANSACTION_UPDATE
                )
                .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .mode(V2ListResultsResponse.CardTransactionUpdateResult.AuthRuleState.ACTIVE)
                .ruleVersion(0L)
                .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val v2ListResultsResponse =
            V2ListResultsResponse.ofCardTransactionUpdateResult(cardTransactionUpdateResult)

        assertThat(v2ListResultsResponse.authorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.asaFallbackAuthorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.authentication3dsResult()).isEmpty
        assertThat(v2ListResultsResponse.tokenizationResult()).isEmpty
        assertThat(v2ListResultsResponse.achResult()).isEmpty
        assertThat(v2ListResultsResponse.cardTransactionUpdateResult())
            .contains(cardTransactionUpdateResult)
        assertThat(v2ListResultsResponse.achPaymentUpdateResult()).isEmpty
    }

    @Test
    fun ofCardTransactionUpdateResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val v2ListResultsResponse =
            V2ListResultsResponse.ofCardTransactionUpdateResult(
                V2ListResultsResponse.CardTransactionUpdateResult.builder()
                    .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction(
                        V2ListResultsResponse.CardTransactionUpdateResult.Action.TagAction.builder()
                            .key("key")
                            .type(
                                V2ListResultsResponse.CardTransactionUpdateResult.Action.TagAction
                                    .Type
                                    .TAG
                            )
                            .value("value")
                            .explanation("explanation")
                            .build()
                    )
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .eventStream(
                        V2ListResultsResponse.CardTransactionUpdateResult.EventStream
                            .CARD_TRANSACTION_UPDATE
                    )
                    .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .mode(V2ListResultsResponse.CardTransactionUpdateResult.AuthRuleState.ACTIVE)
                    .ruleVersion(0L)
                    .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val roundtrippedV2ListResultsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(v2ListResultsResponse),
                jacksonTypeRef<V2ListResultsResponse>(),
            )

        assertThat(roundtrippedV2ListResultsResponse).isEqualTo(v2ListResultsResponse)
    }

    @Test
    fun ofAchPaymentUpdateResult() {
        val achPaymentUpdateResult =
            V2ListResultsResponse.AchPaymentUpdateResult.builder()
                .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction(
                    V2ListResultsResponse.AchPaymentUpdateResult.Action.TagAction.builder()
                        .key("key")
                        .type(
                            V2ListResultsResponse.AchPaymentUpdateResult.Action.TagAction.Type.TAG
                        )
                        .value("value")
                        .explanation("explanation")
                        .build()
                )
                .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .eventStream(
                    V2ListResultsResponse.AchPaymentUpdateResult.EventStream.ACH_PAYMENT_UPDATE
                )
                .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .mode(V2ListResultsResponse.AchPaymentUpdateResult.AuthRuleState.ACTIVE)
                .ruleVersion(0L)
                .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val v2ListResultsResponse =
            V2ListResultsResponse.ofAchPaymentUpdateResult(achPaymentUpdateResult)

        assertThat(v2ListResultsResponse.authorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.asaFallbackAuthorizationResult()).isEmpty
        assertThat(v2ListResultsResponse.authentication3dsResult()).isEmpty
        assertThat(v2ListResultsResponse.tokenizationResult()).isEmpty
        assertThat(v2ListResultsResponse.achResult()).isEmpty
        assertThat(v2ListResultsResponse.cardTransactionUpdateResult()).isEmpty
        assertThat(v2ListResultsResponse.achPaymentUpdateResult()).contains(achPaymentUpdateResult)
    }

    @Test
    fun ofAchPaymentUpdateResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val v2ListResultsResponse =
            V2ListResultsResponse.ofAchPaymentUpdateResult(
                V2ListResultsResponse.AchPaymentUpdateResult.builder()
                    .token("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction(
                        V2ListResultsResponse.AchPaymentUpdateResult.Action.TagAction.builder()
                            .key("key")
                            .type(
                                V2ListResultsResponse.AchPaymentUpdateResult.Action.TagAction.Type
                                    .TAG
                            )
                            .value("value")
                            .explanation("explanation")
                            .build()
                    )
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .eventStream(
                        V2ListResultsResponse.AchPaymentUpdateResult.EventStream.ACH_PAYMENT_UPDATE
                    )
                    .eventToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .mode(V2ListResultsResponse.AchPaymentUpdateResult.AuthRuleState.ACTIVE)
                    .ruleVersion(0L)
                    .transactionToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val roundtrippedV2ListResultsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(v2ListResultsResponse),
                jacksonTypeRef<V2ListResultsResponse>(),
            )

        assertThat(roundtrippedV2ListResultsResponse).isEqualTo(v2ListResultsResponse)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val v2ListResultsResponse =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<V2ListResultsResponse>())

        val e = assertThrows<LithicInvalidDataException> { v2ListResultsResponse.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
