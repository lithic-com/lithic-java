// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.lithic.api.core.BaseDeserializer
import com.lithic.api.core.BaseSerializer
import com.lithic.api.core.Enum
import com.lithic.api.core.ExcludeMissing
import com.lithic.api.core.JsonField
import com.lithic.api.core.JsonMissing
import com.lithic.api.core.JsonValue
import com.lithic.api.core.allMaxBy
import com.lithic.api.core.checkKnown
import com.lithic.api.core.checkRequired
import com.lithic.api.core.getOrThrow
import com.lithic.api.core.toImmutable
import com.lithic.api.errors.LithicInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Result of an Auth Rule evaluation */
@JsonDeserialize(using = V2ListResultsResponse.Deserializer::class)
@JsonSerialize(using = V2ListResultsResponse.Serializer::class)
class V2ListResultsResponse
private constructor(
    private val authorizationResult: AuthorizationResult? = null,
    private val asaFallbackAuthorizationResult: AsaFallbackAuthorizationResult? = null,
    private val authentication3dsResult: Authentication3dsResult? = null,
    private val tokenizationResult: TokenizationResult? = null,
    private val achResult: AchResult? = null,
    private val cardTransactionUpdateResult: CardTransactionUpdateResult? = null,
    private val achPaymentUpdateResult: AchPaymentUpdateResult? = null,
    private val _json: JsonValue? = null,
) {

    fun authorizationResult(): Optional<AuthorizationResult> =
        Optional.ofNullable(authorizationResult)

    fun asaFallbackAuthorizationResult(): Optional<AsaFallbackAuthorizationResult> =
        Optional.ofNullable(asaFallbackAuthorizationResult)

    fun authentication3dsResult(): Optional<Authentication3dsResult> =
        Optional.ofNullable(authentication3dsResult)

    fun tokenizationResult(): Optional<TokenizationResult> = Optional.ofNullable(tokenizationResult)

    fun achResult(): Optional<AchResult> = Optional.ofNullable(achResult)

    fun cardTransactionUpdateResult(): Optional<CardTransactionUpdateResult> =
        Optional.ofNullable(cardTransactionUpdateResult)

    fun achPaymentUpdateResult(): Optional<AchPaymentUpdateResult> =
        Optional.ofNullable(achPaymentUpdateResult)

    fun isAuthorizationResult(): Boolean = authorizationResult != null

    fun isAsaFallbackAuthorizationResult(): Boolean = asaFallbackAuthorizationResult != null

    fun isAuthentication3dsResult(): Boolean = authentication3dsResult != null

    fun isTokenizationResult(): Boolean = tokenizationResult != null

    fun isAchResult(): Boolean = achResult != null

    fun isCardTransactionUpdateResult(): Boolean = cardTransactionUpdateResult != null

    fun isAchPaymentUpdateResult(): Boolean = achPaymentUpdateResult != null

    fun asAuthorizationResult(): AuthorizationResult =
        authorizationResult.getOrThrow("authorizationResult")

    fun asAsaFallbackAuthorizationResult(): AsaFallbackAuthorizationResult =
        asaFallbackAuthorizationResult.getOrThrow("asaFallbackAuthorizationResult")

    fun asAuthentication3dsResult(): Authentication3dsResult =
        authentication3dsResult.getOrThrow("authentication3dsResult")

    fun asTokenizationResult(): TokenizationResult =
        tokenizationResult.getOrThrow("tokenizationResult")

    fun asAchResult(): AchResult = achResult.getOrThrow("achResult")

    fun asCardTransactionUpdateResult(): CardTransactionUpdateResult =
        cardTransactionUpdateResult.getOrThrow("cardTransactionUpdateResult")

    fun asAchPaymentUpdateResult(): AchPaymentUpdateResult =
        achPaymentUpdateResult.getOrThrow("achPaymentUpdateResult")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.lithic.api.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = v2ListResultsResponse.accept(new V2ListResultsResponse.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAuthorizationResult(AuthorizationResult authorizationResult) {
     *         return Optional.of(authorizationResult.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws LithicInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            authorizationResult != null -> visitor.visitAuthorizationResult(authorizationResult)
            asaFallbackAuthorizationResult != null ->
                visitor.visitAsaFallbackAuthorizationResult(asaFallbackAuthorizationResult)
            authentication3dsResult != null ->
                visitor.visitAuthentication3dsResult(authentication3dsResult)
            tokenizationResult != null -> visitor.visitTokenizationResult(tokenizationResult)
            achResult != null -> visitor.visitAchResult(achResult)
            cardTransactionUpdateResult != null ->
                visitor.visitCardTransactionUpdateResult(cardTransactionUpdateResult)
            achPaymentUpdateResult != null ->
                visitor.visitAchPaymentUpdateResult(achPaymentUpdateResult)
            else -> visitor.unknown(_json)
        }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws LithicInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): V2ListResultsResponse = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitAuthorizationResult(authorizationResult: AuthorizationResult) {
                    authorizationResult.validate()
                }

                override fun visitAsaFallbackAuthorizationResult(
                    asaFallbackAuthorizationResult: AsaFallbackAuthorizationResult
                ) {
                    asaFallbackAuthorizationResult.validate()
                }

                override fun visitAuthentication3dsResult(
                    authentication3dsResult: Authentication3dsResult
                ) {
                    authentication3dsResult.validate()
                }

                override fun visitTokenizationResult(tokenizationResult: TokenizationResult) {
                    tokenizationResult.validate()
                }

                override fun visitAchResult(achResult: AchResult) {
                    achResult.validate()
                }

                override fun visitCardTransactionUpdateResult(
                    cardTransactionUpdateResult: CardTransactionUpdateResult
                ) {
                    cardTransactionUpdateResult.validate()
                }

                override fun visitAchPaymentUpdateResult(
                    achPaymentUpdateResult: AchPaymentUpdateResult
                ) {
                    achPaymentUpdateResult.validate()
                }
            }
        )
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: LithicInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        accept(
            object : Visitor<Int> {
                override fun visitAuthorizationResult(authorizationResult: AuthorizationResult) =
                    authorizationResult.validity()

                override fun visitAsaFallbackAuthorizationResult(
                    asaFallbackAuthorizationResult: AsaFallbackAuthorizationResult
                ) = asaFallbackAuthorizationResult.validity()

                override fun visitAuthentication3dsResult(
                    authentication3dsResult: Authentication3dsResult
                ) = authentication3dsResult.validity()

                override fun visitTokenizationResult(tokenizationResult: TokenizationResult) =
                    tokenizationResult.validity()

                override fun visitAchResult(achResult: AchResult) = achResult.validity()

                override fun visitCardTransactionUpdateResult(
                    cardTransactionUpdateResult: CardTransactionUpdateResult
                ) = cardTransactionUpdateResult.validity()

                override fun visitAchPaymentUpdateResult(
                    achPaymentUpdateResult: AchPaymentUpdateResult
                ) = achPaymentUpdateResult.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is V2ListResultsResponse &&
            authorizationResult == other.authorizationResult &&
            asaFallbackAuthorizationResult == other.asaFallbackAuthorizationResult &&
            authentication3dsResult == other.authentication3dsResult &&
            tokenizationResult == other.tokenizationResult &&
            achResult == other.achResult &&
            cardTransactionUpdateResult == other.cardTransactionUpdateResult &&
            achPaymentUpdateResult == other.achPaymentUpdateResult
    }

    override fun hashCode(): Int =
        Objects.hash(
            authorizationResult,
            asaFallbackAuthorizationResult,
            authentication3dsResult,
            tokenizationResult,
            achResult,
            cardTransactionUpdateResult,
            achPaymentUpdateResult,
        )

    override fun toString(): String =
        when {
            authorizationResult != null ->
                "V2ListResultsResponse{authorizationResult=$authorizationResult}"
            asaFallbackAuthorizationResult != null ->
                "V2ListResultsResponse{asaFallbackAuthorizationResult=$asaFallbackAuthorizationResult}"
            authentication3dsResult != null ->
                "V2ListResultsResponse{authentication3dsResult=$authentication3dsResult}"
            tokenizationResult != null ->
                "V2ListResultsResponse{tokenizationResult=$tokenizationResult}"
            achResult != null -> "V2ListResultsResponse{achResult=$achResult}"
            cardTransactionUpdateResult != null ->
                "V2ListResultsResponse{cardTransactionUpdateResult=$cardTransactionUpdateResult}"
            achPaymentUpdateResult != null ->
                "V2ListResultsResponse{achPaymentUpdateResult=$achPaymentUpdateResult}"
            _json != null -> "V2ListResultsResponse{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid V2ListResultsResponse")
        }

    companion object {

        @JvmStatic
        fun ofAuthorizationResult(authorizationResult: AuthorizationResult) =
            V2ListResultsResponse(authorizationResult = authorizationResult)

        @JvmStatic
        fun ofAsaFallbackAuthorizationResult(
            asaFallbackAuthorizationResult: AsaFallbackAuthorizationResult
        ) = V2ListResultsResponse(asaFallbackAuthorizationResult = asaFallbackAuthorizationResult)

        @JvmStatic
        fun ofAuthentication3dsResult(authentication3dsResult: Authentication3dsResult) =
            V2ListResultsResponse(authentication3dsResult = authentication3dsResult)

        @JvmStatic
        fun ofTokenizationResult(tokenizationResult: TokenizationResult) =
            V2ListResultsResponse(tokenizationResult = tokenizationResult)

        @JvmStatic
        fun ofAchResult(achResult: AchResult) = V2ListResultsResponse(achResult = achResult)

        @JvmStatic
        fun ofCardTransactionUpdateResult(
            cardTransactionUpdateResult: CardTransactionUpdateResult
        ) = V2ListResultsResponse(cardTransactionUpdateResult = cardTransactionUpdateResult)

        @JvmStatic
        fun ofAchPaymentUpdateResult(achPaymentUpdateResult: AchPaymentUpdateResult) =
            V2ListResultsResponse(achPaymentUpdateResult = achPaymentUpdateResult)
    }

    /**
     * An interface that defines how to map each variant of [V2ListResultsResponse] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        fun visitAuthorizationResult(authorizationResult: AuthorizationResult): T

        fun visitAsaFallbackAuthorizationResult(
            asaFallbackAuthorizationResult: AsaFallbackAuthorizationResult
        ): T

        fun visitAuthentication3dsResult(authentication3dsResult: Authentication3dsResult): T

        fun visitTokenizationResult(tokenizationResult: TokenizationResult): T

        fun visitAchResult(achResult: AchResult): T

        fun visitCardTransactionUpdateResult(
            cardTransactionUpdateResult: CardTransactionUpdateResult
        ): T

        fun visitAchPaymentUpdateResult(achPaymentUpdateResult: AchPaymentUpdateResult): T

        /**
         * Maps an unknown variant of [V2ListResultsResponse] to a value of type [T].
         *
         * An instance of [V2ListResultsResponse] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws LithicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw LithicInvalidDataException("Unknown V2ListResultsResponse: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<V2ListResultsResponse>(V2ListResultsResponse::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): V2ListResultsResponse {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<AuthorizationResult>())?.let {
                            V2ListResultsResponse(authorizationResult = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<AsaFallbackAuthorizationResult>())
                            ?.let {
                                V2ListResultsResponse(
                                    asaFallbackAuthorizationResult = it,
                                    _json = json,
                                )
                            },
                        tryDeserialize(node, jacksonTypeRef<Authentication3dsResult>())?.let {
                            V2ListResultsResponse(authentication3dsResult = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<TokenizationResult>())?.let {
                            V2ListResultsResponse(tokenizationResult = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<AchResult>())?.let {
                            V2ListResultsResponse(achResult = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<CardTransactionUpdateResult>())?.let {
                            V2ListResultsResponse(cardTransactionUpdateResult = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<AchPaymentUpdateResult>())?.let {
                            V2ListResultsResponse(achPaymentUpdateResult = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> V2ListResultsResponse(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer :
        BaseSerializer<V2ListResultsResponse>(V2ListResultsResponse::class) {

        override fun serialize(
            value: V2ListResultsResponse,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.authorizationResult != null ->
                    generator.writeObject(value.authorizationResult)
                value.asaFallbackAuthorizationResult != null ->
                    generator.writeObject(value.asaFallbackAuthorizationResult)
                value.authentication3dsResult != null ->
                    generator.writeObject(value.authentication3dsResult)
                value.tokenizationResult != null -> generator.writeObject(value.tokenizationResult)
                value.achResult != null -> generator.writeObject(value.achResult)
                value.cardTransactionUpdateResult != null ->
                    generator.writeObject(value.cardTransactionUpdateResult)
                value.achPaymentUpdateResult != null ->
                    generator.writeObject(value.achPaymentUpdateResult)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid V2ListResultsResponse")
            }
        }
    }

    class AuthorizationResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val actions: JsonField<List<Action>>,
        private val authRuleToken: JsonField<String>,
        private val evaluationTime: JsonField<OffsetDateTime>,
        private val eventStream: JsonField<EventStream>,
        private val eventToken: JsonField<String>,
        private val mode: JsonField<AuthRuleState>,
        private val ruleVersion: JsonField<Long>,
        private val transactionToken: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
            @JsonProperty("actions")
            @ExcludeMissing
            actions: JsonField<List<Action>> = JsonMissing.of(),
            @JsonProperty("auth_rule_token")
            @ExcludeMissing
            authRuleToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("evaluation_time")
            @ExcludeMissing
            evaluationTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("event_stream")
            @ExcludeMissing
            eventStream: JsonField<EventStream> = JsonMissing.of(),
            @JsonProperty("event_token")
            @ExcludeMissing
            eventToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<AuthRuleState> = JsonMissing.of(),
            @JsonProperty("rule_version")
            @ExcludeMissing
            ruleVersion: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("transaction_token")
            @ExcludeMissing
            transactionToken: JsonField<String> = JsonMissing.of(),
        ) : this(
            token,
            actions,
            authRuleToken,
            evaluationTime,
            eventStream,
            eventToken,
            mode,
            ruleVersion,
            transactionToken,
            mutableMapOf(),
        )

        /**
         * Globally unique identifier for the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * Actions returned by the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun actions(): List<Action> = actions.getRequired("actions")

        /**
         * The Auth Rule token
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun authRuleToken(): String = authRuleToken.getRequired("auth_rule_token")

        /**
         * Timestamp of the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun evaluationTime(): OffsetDateTime = evaluationTime.getRequired("evaluation_time")

        /**
         * The event stream during which the rule was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventStream(): EventStream = eventStream.getRequired("event_stream")

        /**
         * Token of the event that triggered the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventToken(): String = eventToken.getRequired("event_token")

        /**
         * The state of the Auth Rule
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun mode(): AuthRuleState = mode.getRequired("mode")

        /**
         * Version of the rule that was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun ruleVersion(): Long = ruleVersion.getRequired("rule_version")

        /**
         * The token of the transaction that triggered the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun transactionToken(): Optional<String> = transactionToken.getOptional("transaction_token")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

        /**
         * Returns the raw JSON value of [actions].
         *
         * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("actions") @ExcludeMissing fun _actions(): JsonField<List<Action>> = actions

        /**
         * Returns the raw JSON value of [authRuleToken].
         *
         * Unlike [authRuleToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auth_rule_token")
        @ExcludeMissing
        fun _authRuleToken(): JsonField<String> = authRuleToken

        /**
         * Returns the raw JSON value of [evaluationTime].
         *
         * Unlike [evaluationTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("evaluation_time")
        @ExcludeMissing
        fun _evaluationTime(): JsonField<OffsetDateTime> = evaluationTime

        /**
         * Returns the raw JSON value of [eventStream].
         *
         * Unlike [eventStream], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_stream")
        @ExcludeMissing
        fun _eventStream(): JsonField<EventStream> = eventStream

        /**
         * Returns the raw JSON value of [eventToken].
         *
         * Unlike [eventToken], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_token")
        @ExcludeMissing
        fun _eventToken(): JsonField<String> = eventToken

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<AuthRuleState> = mode

        /**
         * Returns the raw JSON value of [ruleVersion].
         *
         * Unlike [ruleVersion], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rule_version")
        @ExcludeMissing
        fun _ruleVersion(): JsonField<Long> = ruleVersion

        /**
         * Returns the raw JSON value of [transactionToken].
         *
         * Unlike [transactionToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("transaction_token")
        @ExcludeMissing
        fun _transactionToken(): JsonField<String> = transactionToken

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [AuthorizationResult].
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AuthorizationResult]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var actions: JsonField<MutableList<Action>>? = null
            private var authRuleToken: JsonField<String>? = null
            private var evaluationTime: JsonField<OffsetDateTime>? = null
            private var eventStream: JsonField<EventStream>? = null
            private var eventToken: JsonField<String>? = null
            private var mode: JsonField<AuthRuleState>? = null
            private var ruleVersion: JsonField<Long>? = null
            private var transactionToken: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(authorizationResult: AuthorizationResult) = apply {
                token = authorizationResult.token
                actions = authorizationResult.actions.map { it.toMutableList() }
                authRuleToken = authorizationResult.authRuleToken
                evaluationTime = authorizationResult.evaluationTime
                eventStream = authorizationResult.eventStream
                eventToken = authorizationResult.eventToken
                mode = authorizationResult.mode
                ruleVersion = authorizationResult.ruleVersion
                transactionToken = authorizationResult.transactionToken
                additionalProperties = authorizationResult.additionalProperties.toMutableMap()
            }

            /** Globally unique identifier for the evaluation */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply { this.token = token }

            /** Actions returned by the rule evaluation */
            fun actions(actions: List<Action>) = actions(JsonField.of(actions))

            /**
             * Sets [Builder.actions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.actions] with a well-typed `List<Action>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun actions(actions: JsonField<List<Action>>) = apply {
                this.actions = actions.map { it.toMutableList() }
            }

            /**
             * Adds a single [Action] to [actions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAction(action: Action) = apply {
                actions =
                    (actions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("actions", it).add(action)
                    }
            }

            /**
             * Alias for calling [addAction] with
             * `Action.ofDeclineActionAuthorization(declineActionAuthorization)`.
             */
            fun addAction(declineActionAuthorization: Action.DeclineActionAuthorization) =
                addAction(Action.ofDeclineActionAuthorization(declineActionAuthorization))

            /**
             * Alias for calling [addAction] with
             * `Action.ofChallengeActionAuthorization(challengeActionAuthorization)`.
             */
            fun addAction(challengeActionAuthorization: Action.ChallengeActionAuthorization) =
                addAction(Action.ofChallengeActionAuthorization(challengeActionAuthorization))

            /** The Auth Rule token */
            fun authRuleToken(authRuleToken: String) = authRuleToken(JsonField.of(authRuleToken))

            /**
             * Sets [Builder.authRuleToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authRuleToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authRuleToken(authRuleToken: JsonField<String>) = apply {
                this.authRuleToken = authRuleToken
            }

            /** Timestamp of the rule evaluation */
            fun evaluationTime(evaluationTime: OffsetDateTime) =
                evaluationTime(JsonField.of(evaluationTime))

            /**
             * Sets [Builder.evaluationTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluationTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluationTime(evaluationTime: JsonField<OffsetDateTime>) = apply {
                this.evaluationTime = evaluationTime
            }

            /** The event stream during which the rule was evaluated */
            fun eventStream(eventStream: EventStream) = eventStream(JsonField.of(eventStream))

            /**
             * Sets [Builder.eventStream] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventStream] with a well-typed [EventStream] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventStream(eventStream: JsonField<EventStream>) = apply {
                this.eventStream = eventStream
            }

            /** Token of the event that triggered the evaluation */
            fun eventToken(eventToken: String) = eventToken(JsonField.of(eventToken))

            /**
             * Sets [Builder.eventToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventToken(eventToken: JsonField<String>) = apply { this.eventToken = eventToken }

            /** The state of the Auth Rule */
            fun mode(mode: AuthRuleState) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [AuthRuleState] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mode(mode: JsonField<AuthRuleState>) = apply { this.mode = mode }

            /** Version of the rule that was evaluated */
            fun ruleVersion(ruleVersion: Long) = ruleVersion(JsonField.of(ruleVersion))

            /**
             * Sets [Builder.ruleVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ruleVersion] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ruleVersion(ruleVersion: JsonField<Long>) = apply { this.ruleVersion = ruleVersion }

            /** The token of the transaction that triggered the rule evaluation */
            fun transactionToken(transactionToken: String?) =
                transactionToken(JsonField.ofNullable(transactionToken))

            /**
             * Alias for calling [Builder.transactionToken] with `transactionToken.orElse(null)`.
             */
            fun transactionToken(transactionToken: Optional<String>) =
                transactionToken(transactionToken.getOrNull())

            /**
             * Sets [Builder.transactionToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transactionToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transactionToken(transactionToken: JsonField<String>) = apply {
                this.transactionToken = transactionToken
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AuthorizationResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AuthorizationResult =
                AuthorizationResult(
                    checkRequired("token", token),
                    checkRequired("actions", actions).map { it.toImmutable() },
                    checkRequired("authRuleToken", authRuleToken),
                    checkRequired("evaluationTime", evaluationTime),
                    checkRequired("eventStream", eventStream),
                    checkRequired("eventToken", eventToken),
                    checkRequired("mode", mode),
                    checkRequired("ruleVersion", ruleVersion),
                    checkRequired("transactionToken", transactionToken),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LithicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AuthorizationResult = apply {
            if (validated) {
                return@apply
            }

            token()
            actions().forEach { it.validate() }
            authRuleToken()
            evaluationTime()
            eventStream().validate()
            eventToken()
            mode().validate()
            ruleVersion()
            transactionToken()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LithicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (token.asKnown().isPresent) 1 else 0) +
                (actions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (authRuleToken.asKnown().isPresent) 1 else 0) +
                (if (evaluationTime.asKnown().isPresent) 1 else 0) +
                (eventStream.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventToken.asKnown().isPresent) 1 else 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (if (ruleVersion.asKnown().isPresent) 1 else 0) +
                (if (transactionToken.asKnown().isPresent) 1 else 0)

        @JsonDeserialize(using = Action.Deserializer::class)
        @JsonSerialize(using = Action.Serializer::class)
        class Action
        private constructor(
            private val declineActionAuthorization: DeclineActionAuthorization? = null,
            private val challengeActionAuthorization: ChallengeActionAuthorization? = null,
            private val _json: JsonValue? = null,
        ) {

            fun declineActionAuthorization(): Optional<DeclineActionAuthorization> =
                Optional.ofNullable(declineActionAuthorization)

            fun challengeActionAuthorization(): Optional<ChallengeActionAuthorization> =
                Optional.ofNullable(challengeActionAuthorization)

            fun isDeclineActionAuthorization(): Boolean = declineActionAuthorization != null

            fun isChallengeActionAuthorization(): Boolean = challengeActionAuthorization != null

            fun asDeclineActionAuthorization(): DeclineActionAuthorization =
                declineActionAuthorization.getOrThrow("declineActionAuthorization")

            fun asChallengeActionAuthorization(): ChallengeActionAuthorization =
                challengeActionAuthorization.getOrThrow("challengeActionAuthorization")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.lithic.api.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = action.accept(new Action.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitDeclineActionAuthorization(DeclineActionAuthorization declineActionAuthorization) {
             *         return Optional.of(declineActionAuthorization.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LithicInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    declineActionAuthorization != null ->
                        visitor.visitDeclineActionAuthorization(declineActionAuthorization)
                    challengeActionAuthorization != null ->
                        visitor.visitChallengeActionAuthorization(challengeActionAuthorization)
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Action = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitDeclineActionAuthorization(
                            declineActionAuthorization: DeclineActionAuthorization
                        ) {
                            declineActionAuthorization.validate()
                        }

                        override fun visitChallengeActionAuthorization(
                            challengeActionAuthorization: ChallengeActionAuthorization
                        ) {
                            challengeActionAuthorization.validate()
                        }
                    }
                )
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                accept(
                    object : Visitor<Int> {
                        override fun visitDeclineActionAuthorization(
                            declineActionAuthorization: DeclineActionAuthorization
                        ) = declineActionAuthorization.validity()

                        override fun visitChallengeActionAuthorization(
                            challengeActionAuthorization: ChallengeActionAuthorization
                        ) = challengeActionAuthorization.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Action &&
                    declineActionAuthorization == other.declineActionAuthorization &&
                    challengeActionAuthorization == other.challengeActionAuthorization
            }

            override fun hashCode(): Int =
                Objects.hash(declineActionAuthorization, challengeActionAuthorization)

            override fun toString(): String =
                when {
                    declineActionAuthorization != null ->
                        "Action{declineActionAuthorization=$declineActionAuthorization}"
                    challengeActionAuthorization != null ->
                        "Action{challengeActionAuthorization=$challengeActionAuthorization}"
                    _json != null -> "Action{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Action")
                }

            companion object {

                @JvmStatic
                fun ofDeclineActionAuthorization(
                    declineActionAuthorization: DeclineActionAuthorization
                ) = Action(declineActionAuthorization = declineActionAuthorization)

                @JvmStatic
                fun ofChallengeActionAuthorization(
                    challengeActionAuthorization: ChallengeActionAuthorization
                ) = Action(challengeActionAuthorization = challengeActionAuthorization)
            }

            /**
             * An interface that defines how to map each variant of [Action] to a value of type [T].
             */
            interface Visitor<out T> {

                fun visitDeclineActionAuthorization(
                    declineActionAuthorization: DeclineActionAuthorization
                ): T

                fun visitChallengeActionAuthorization(
                    challengeActionAuthorization: ChallengeActionAuthorization
                ): T

                /**
                 * Maps an unknown variant of [Action] to a value of type [T].
                 *
                 * An instance of [Action] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * @throws LithicInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LithicInvalidDataException("Unknown Action: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Action>(Action::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Action {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<DeclineActionAuthorization>())
                                    ?.let { Action(declineActionAuthorization = it, _json = json) },
                                tryDeserialize(node, jacksonTypeRef<ChallengeActionAuthorization>())
                                    ?.let {
                                        Action(challengeActionAuthorization = it, _json = json)
                                    },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Action(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Action>(Action::class) {

                override fun serialize(
                    value: Action,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.declineActionAuthorization != null ->
                            generator.writeObject(value.declineActionAuthorization)
                        value.challengeActionAuthorization != null ->
                            generator.writeObject(value.challengeActionAuthorization)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Action")
                    }
                }
            }

            class DeclineActionAuthorization
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val code: JsonField<DetailedResult>,
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("code")
                    @ExcludeMissing
                    code: JsonField<DetailedResult> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(code, type, explanation, mutableMapOf())

                /**
                 * The detailed result code explaining the specific reason for the decline
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun code(): DetailedResult = code.getRequired("code")

                /**
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [code].
                 *
                 * Unlike [code], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<DetailedResult> = code

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [DeclineActionAuthorization].
                     *
                     * The following fields are required:
                     * ```java
                     * .code()
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [DeclineActionAuthorization]. */
                class Builder internal constructor() {

                    private var code: JsonField<DetailedResult>? = null
                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(declineActionAuthorization: DeclineActionAuthorization) =
                        apply {
                            code = declineActionAuthorization.code
                            type = declineActionAuthorization.type
                            explanation = declineActionAuthorization.explanation
                            additionalProperties =
                                declineActionAuthorization.additionalProperties.toMutableMap()
                        }

                    /** The detailed result code explaining the specific reason for the decline */
                    fun code(code: DetailedResult) = code(JsonField.of(code))

                    /**
                     * Sets [Builder.code] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.code] with a well-typed [DetailedResult]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun code(code: JsonField<DetailedResult>) = apply { this.code = code }

                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [DeclineActionAuthorization].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .code()
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): DeclineActionAuthorization =
                        DeclineActionAuthorization(
                            checkRequired("code", code),
                            checkRequired("type", type),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): DeclineActionAuthorization = apply {
                    if (validated) {
                        return@apply
                    }

                    code().validate()
                    type().validate()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (code.asKnown().getOrNull()?.validity() ?: 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                /** The detailed result code explaining the specific reason for the decline */
                class DetailedResult
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField
                        val ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED =
                            of("ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED")

                        @JvmField val ACCOUNT_DELINQUENT = of("ACCOUNT_DELINQUENT")

                        @JvmField val ACCOUNT_INACTIVE = of("ACCOUNT_INACTIVE")

                        @JvmField
                        val ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED =
                            of("ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED")

                        @JvmField
                        val ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED =
                            of("ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED")

                        @JvmField val ACCOUNT_PAUSED = of("ACCOUNT_PAUSED")

                        @JvmField val ACCOUNT_UNDER_REVIEW = of("ACCOUNT_UNDER_REVIEW")

                        @JvmField val ADDRESS_INCORRECT = of("ADDRESS_INCORRECT")

                        @JvmField val APPROVED = of("APPROVED")

                        @JvmField val AUTH_RULE_ALLOWED_COUNTRY = of("AUTH_RULE_ALLOWED_COUNTRY")

                        @JvmField val AUTH_RULE_ALLOWED_MCC = of("AUTH_RULE_ALLOWED_MCC")

                        @JvmField val AUTH_RULE_BLOCKED_COUNTRY = of("AUTH_RULE_BLOCKED_COUNTRY")

                        @JvmField val AUTH_RULE_BLOCKED_MCC = of("AUTH_RULE_BLOCKED_MCC")

                        @JvmField val AUTH_RULE = of("AUTH_RULE")

                        @JvmField val CARD_CLOSED = of("CARD_CLOSED")

                        @JvmField
                        val CARD_CRYPTOGRAM_VALIDATION_FAILURE =
                            of("CARD_CRYPTOGRAM_VALIDATION_FAILURE")

                        @JvmField val CARD_EXPIRED = of("CARD_EXPIRED")

                        @JvmField val CARD_EXPIRY_DATE_INCORRECT = of("CARD_EXPIRY_DATE_INCORRECT")

                        @JvmField val CARD_INVALID = of("CARD_INVALID")

                        @JvmField val CARD_NOT_ACTIVATED = of("CARD_NOT_ACTIVATED")

                        @JvmField val CARD_PAUSED = of("CARD_PAUSED")

                        @JvmField val CARD_PIN_INCORRECT = of("CARD_PIN_INCORRECT")

                        @JvmField val CARD_RESTRICTED = of("CARD_RESTRICTED")

                        @JvmField
                        val CARD_SECURITY_CODE_INCORRECT = of("CARD_SECURITY_CODE_INCORRECT")

                        @JvmField val CARD_SPEND_LIMIT_EXCEEDED = of("CARD_SPEND_LIMIT_EXCEEDED")

                        @JvmField val CONTACT_CARD_ISSUER = of("CONTACT_CARD_ISSUER")

                        @JvmField val CUSTOMER_ASA_TIMEOUT = of("CUSTOMER_ASA_TIMEOUT")

                        @JvmField val CUSTOM_ASA_RESULT = of("CUSTOM_ASA_RESULT")

                        @JvmField val DECLINED = of("DECLINED")

                        @JvmField val DO_NOT_HONOR = of("DO_NOT_HONOR")

                        @JvmField val DRIVER_NUMBER_INVALID = of("DRIVER_NUMBER_INVALID")

                        @JvmField val FORMAT_ERROR = of("FORMAT_ERROR")

                        @JvmField
                        val INSUFFICIENT_FUNDING_SOURCE_BALANCE =
                            of("INSUFFICIENT_FUNDING_SOURCE_BALANCE")

                        @JvmField val INSUFFICIENT_FUNDS = of("INSUFFICIENT_FUNDS")

                        @JvmField val LITHIC_SYSTEM_ERROR = of("LITHIC_SYSTEM_ERROR")

                        @JvmField val LITHIC_SYSTEM_RATE_LIMIT = of("LITHIC_SYSTEM_RATE_LIMIT")

                        @JvmField val MALFORMED_ASA_RESPONSE = of("MALFORMED_ASA_RESPONSE")

                        @JvmField val MERCHANT_INVALID = of("MERCHANT_INVALID")

                        @JvmField
                        val MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE =
                            of("MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE")

                        @JvmField val MERCHANT_NOT_PERMITTED = of("MERCHANT_NOT_PERMITTED")

                        @JvmField val OVER_REVERSAL_ATTEMPTED = of("OVER_REVERSAL_ATTEMPTED")

                        @JvmField val PIN_BLOCKED = of("PIN_BLOCKED")

                        @JvmField
                        val PROGRAM_CARD_SPEND_LIMIT_EXCEEDED =
                            of("PROGRAM_CARD_SPEND_LIMIT_EXCEEDED")

                        @JvmField val PROGRAM_SUSPENDED = of("PROGRAM_SUSPENDED")

                        @JvmField val PROGRAM_USAGE_RESTRICTION = of("PROGRAM_USAGE_RESTRICTION")

                        @JvmField val REVERSAL_UNMATCHED = of("REVERSAL_UNMATCHED")

                        @JvmField val SCA_REQUIRED = of("SCA_REQUIRED")

                        @JvmField val SECURITY_VIOLATION = of("SECURITY_VIOLATION")

                        @JvmField
                        val SINGLE_USE_CARD_REATTEMPTED = of("SINGLE_USE_CARD_REATTEMPTED")

                        @JvmField val SUSPECTED_FRAUD = of("SUSPECTED_FRAUD")

                        @JvmField val TRANSACTION_INVALID = of("TRANSACTION_INVALID")

                        @JvmField
                        val TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL =
                            of("TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL")

                        @JvmField
                        val TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER =
                            of("TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER")

                        @JvmField
                        val TRANSACTION_PREVIOUSLY_COMPLETED =
                            of("TRANSACTION_PREVIOUSLY_COMPLETED")

                        @JvmField val UNAUTHORIZED_MERCHANT = of("UNAUTHORIZED_MERCHANT")

                        @JvmField val VEHICLE_NUMBER_INVALID = of("VEHICLE_NUMBER_INVALID")

                        @JvmField val CARDHOLDER_CHALLENGED = of("CARDHOLDER_CHALLENGED")

                        @JvmField
                        val CARDHOLDER_CHALLENGE_FAILED = of("CARDHOLDER_CHALLENGE_FAILED")

                        @JvmStatic fun of(value: String) = DetailedResult(JsonField.of(value))
                    }

                    /** An enum containing [DetailedResult]'s known values. */
                    enum class Known {
                        ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_DELINQUENT,
                        ACCOUNT_INACTIVE,
                        ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_PAUSED,
                        ACCOUNT_UNDER_REVIEW,
                        ADDRESS_INCORRECT,
                        APPROVED,
                        AUTH_RULE_ALLOWED_COUNTRY,
                        AUTH_RULE_ALLOWED_MCC,
                        AUTH_RULE_BLOCKED_COUNTRY,
                        AUTH_RULE_BLOCKED_MCC,
                        AUTH_RULE,
                        CARD_CLOSED,
                        CARD_CRYPTOGRAM_VALIDATION_FAILURE,
                        CARD_EXPIRED,
                        CARD_EXPIRY_DATE_INCORRECT,
                        CARD_INVALID,
                        CARD_NOT_ACTIVATED,
                        CARD_PAUSED,
                        CARD_PIN_INCORRECT,
                        CARD_RESTRICTED,
                        CARD_SECURITY_CODE_INCORRECT,
                        CARD_SPEND_LIMIT_EXCEEDED,
                        CONTACT_CARD_ISSUER,
                        CUSTOMER_ASA_TIMEOUT,
                        CUSTOM_ASA_RESULT,
                        DECLINED,
                        DO_NOT_HONOR,
                        DRIVER_NUMBER_INVALID,
                        FORMAT_ERROR,
                        INSUFFICIENT_FUNDING_SOURCE_BALANCE,
                        INSUFFICIENT_FUNDS,
                        LITHIC_SYSTEM_ERROR,
                        LITHIC_SYSTEM_RATE_LIMIT,
                        MALFORMED_ASA_RESPONSE,
                        MERCHANT_INVALID,
                        MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE,
                        MERCHANT_NOT_PERMITTED,
                        OVER_REVERSAL_ATTEMPTED,
                        PIN_BLOCKED,
                        PROGRAM_CARD_SPEND_LIMIT_EXCEEDED,
                        PROGRAM_SUSPENDED,
                        PROGRAM_USAGE_RESTRICTION,
                        REVERSAL_UNMATCHED,
                        SCA_REQUIRED,
                        SECURITY_VIOLATION,
                        SINGLE_USE_CARD_REATTEMPTED,
                        SUSPECTED_FRAUD,
                        TRANSACTION_INVALID,
                        TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL,
                        TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER,
                        TRANSACTION_PREVIOUSLY_COMPLETED,
                        UNAUTHORIZED_MERCHANT,
                        VEHICLE_NUMBER_INVALID,
                        CARDHOLDER_CHALLENGED,
                        CARDHOLDER_CHALLENGE_FAILED,
                    }

                    /**
                     * An enum containing [DetailedResult]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [DetailedResult] can contain an unknown value in a couple of
                     * cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_DELINQUENT,
                        ACCOUNT_INACTIVE,
                        ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_PAUSED,
                        ACCOUNT_UNDER_REVIEW,
                        ADDRESS_INCORRECT,
                        APPROVED,
                        AUTH_RULE_ALLOWED_COUNTRY,
                        AUTH_RULE_ALLOWED_MCC,
                        AUTH_RULE_BLOCKED_COUNTRY,
                        AUTH_RULE_BLOCKED_MCC,
                        AUTH_RULE,
                        CARD_CLOSED,
                        CARD_CRYPTOGRAM_VALIDATION_FAILURE,
                        CARD_EXPIRED,
                        CARD_EXPIRY_DATE_INCORRECT,
                        CARD_INVALID,
                        CARD_NOT_ACTIVATED,
                        CARD_PAUSED,
                        CARD_PIN_INCORRECT,
                        CARD_RESTRICTED,
                        CARD_SECURITY_CODE_INCORRECT,
                        CARD_SPEND_LIMIT_EXCEEDED,
                        CONTACT_CARD_ISSUER,
                        CUSTOMER_ASA_TIMEOUT,
                        CUSTOM_ASA_RESULT,
                        DECLINED,
                        DO_NOT_HONOR,
                        DRIVER_NUMBER_INVALID,
                        FORMAT_ERROR,
                        INSUFFICIENT_FUNDING_SOURCE_BALANCE,
                        INSUFFICIENT_FUNDS,
                        LITHIC_SYSTEM_ERROR,
                        LITHIC_SYSTEM_RATE_LIMIT,
                        MALFORMED_ASA_RESPONSE,
                        MERCHANT_INVALID,
                        MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE,
                        MERCHANT_NOT_PERMITTED,
                        OVER_REVERSAL_ATTEMPTED,
                        PIN_BLOCKED,
                        PROGRAM_CARD_SPEND_LIMIT_EXCEEDED,
                        PROGRAM_SUSPENDED,
                        PROGRAM_USAGE_RESTRICTION,
                        REVERSAL_UNMATCHED,
                        SCA_REQUIRED,
                        SECURITY_VIOLATION,
                        SINGLE_USE_CARD_REATTEMPTED,
                        SUSPECTED_FRAUD,
                        TRANSACTION_INVALID,
                        TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL,
                        TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER,
                        TRANSACTION_PREVIOUSLY_COMPLETED,
                        UNAUTHORIZED_MERCHANT,
                        VEHICLE_NUMBER_INVALID,
                        CARDHOLDER_CHALLENGED,
                        CARDHOLDER_CHALLENGE_FAILED,
                        /**
                         * An enum member indicating that [DetailedResult] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED ->
                                Value.ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_DELINQUENT -> Value.ACCOUNT_DELINQUENT
                            ACCOUNT_INACTIVE -> Value.ACCOUNT_INACTIVE
                            ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED ->
                                Value.ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED ->
                                Value.ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_PAUSED -> Value.ACCOUNT_PAUSED
                            ACCOUNT_UNDER_REVIEW -> Value.ACCOUNT_UNDER_REVIEW
                            ADDRESS_INCORRECT -> Value.ADDRESS_INCORRECT
                            APPROVED -> Value.APPROVED
                            AUTH_RULE_ALLOWED_COUNTRY -> Value.AUTH_RULE_ALLOWED_COUNTRY
                            AUTH_RULE_ALLOWED_MCC -> Value.AUTH_RULE_ALLOWED_MCC
                            AUTH_RULE_BLOCKED_COUNTRY -> Value.AUTH_RULE_BLOCKED_COUNTRY
                            AUTH_RULE_BLOCKED_MCC -> Value.AUTH_RULE_BLOCKED_MCC
                            AUTH_RULE -> Value.AUTH_RULE
                            CARD_CLOSED -> Value.CARD_CLOSED
                            CARD_CRYPTOGRAM_VALIDATION_FAILURE ->
                                Value.CARD_CRYPTOGRAM_VALIDATION_FAILURE
                            CARD_EXPIRED -> Value.CARD_EXPIRED
                            CARD_EXPIRY_DATE_INCORRECT -> Value.CARD_EXPIRY_DATE_INCORRECT
                            CARD_INVALID -> Value.CARD_INVALID
                            CARD_NOT_ACTIVATED -> Value.CARD_NOT_ACTIVATED
                            CARD_PAUSED -> Value.CARD_PAUSED
                            CARD_PIN_INCORRECT -> Value.CARD_PIN_INCORRECT
                            CARD_RESTRICTED -> Value.CARD_RESTRICTED
                            CARD_SECURITY_CODE_INCORRECT -> Value.CARD_SECURITY_CODE_INCORRECT
                            CARD_SPEND_LIMIT_EXCEEDED -> Value.CARD_SPEND_LIMIT_EXCEEDED
                            CONTACT_CARD_ISSUER -> Value.CONTACT_CARD_ISSUER
                            CUSTOMER_ASA_TIMEOUT -> Value.CUSTOMER_ASA_TIMEOUT
                            CUSTOM_ASA_RESULT -> Value.CUSTOM_ASA_RESULT
                            DECLINED -> Value.DECLINED
                            DO_NOT_HONOR -> Value.DO_NOT_HONOR
                            DRIVER_NUMBER_INVALID -> Value.DRIVER_NUMBER_INVALID
                            FORMAT_ERROR -> Value.FORMAT_ERROR
                            INSUFFICIENT_FUNDING_SOURCE_BALANCE ->
                                Value.INSUFFICIENT_FUNDING_SOURCE_BALANCE
                            INSUFFICIENT_FUNDS -> Value.INSUFFICIENT_FUNDS
                            LITHIC_SYSTEM_ERROR -> Value.LITHIC_SYSTEM_ERROR
                            LITHIC_SYSTEM_RATE_LIMIT -> Value.LITHIC_SYSTEM_RATE_LIMIT
                            MALFORMED_ASA_RESPONSE -> Value.MALFORMED_ASA_RESPONSE
                            MERCHANT_INVALID -> Value.MERCHANT_INVALID
                            MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE ->
                                Value.MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE
                            MERCHANT_NOT_PERMITTED -> Value.MERCHANT_NOT_PERMITTED
                            OVER_REVERSAL_ATTEMPTED -> Value.OVER_REVERSAL_ATTEMPTED
                            PIN_BLOCKED -> Value.PIN_BLOCKED
                            PROGRAM_CARD_SPEND_LIMIT_EXCEEDED ->
                                Value.PROGRAM_CARD_SPEND_LIMIT_EXCEEDED
                            PROGRAM_SUSPENDED -> Value.PROGRAM_SUSPENDED
                            PROGRAM_USAGE_RESTRICTION -> Value.PROGRAM_USAGE_RESTRICTION
                            REVERSAL_UNMATCHED -> Value.REVERSAL_UNMATCHED
                            SCA_REQUIRED -> Value.SCA_REQUIRED
                            SECURITY_VIOLATION -> Value.SECURITY_VIOLATION
                            SINGLE_USE_CARD_REATTEMPTED -> Value.SINGLE_USE_CARD_REATTEMPTED
                            SUSPECTED_FRAUD -> Value.SUSPECTED_FRAUD
                            TRANSACTION_INVALID -> Value.TRANSACTION_INVALID
                            TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL ->
                                Value.TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL
                            TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER ->
                                Value.TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER
                            TRANSACTION_PREVIOUSLY_COMPLETED ->
                                Value.TRANSACTION_PREVIOUSLY_COMPLETED
                            UNAUTHORIZED_MERCHANT -> Value.UNAUTHORIZED_MERCHANT
                            VEHICLE_NUMBER_INVALID -> Value.VEHICLE_NUMBER_INVALID
                            CARDHOLDER_CHALLENGED -> Value.CARDHOLDER_CHALLENGED
                            CARDHOLDER_CHALLENGE_FAILED -> Value.CARDHOLDER_CHALLENGE_FAILED
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED ->
                                Known.ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_DELINQUENT -> Known.ACCOUNT_DELINQUENT
                            ACCOUNT_INACTIVE -> Known.ACCOUNT_INACTIVE
                            ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED ->
                                Known.ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED ->
                                Known.ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_PAUSED -> Known.ACCOUNT_PAUSED
                            ACCOUNT_UNDER_REVIEW -> Known.ACCOUNT_UNDER_REVIEW
                            ADDRESS_INCORRECT -> Known.ADDRESS_INCORRECT
                            APPROVED -> Known.APPROVED
                            AUTH_RULE_ALLOWED_COUNTRY -> Known.AUTH_RULE_ALLOWED_COUNTRY
                            AUTH_RULE_ALLOWED_MCC -> Known.AUTH_RULE_ALLOWED_MCC
                            AUTH_RULE_BLOCKED_COUNTRY -> Known.AUTH_RULE_BLOCKED_COUNTRY
                            AUTH_RULE_BLOCKED_MCC -> Known.AUTH_RULE_BLOCKED_MCC
                            AUTH_RULE -> Known.AUTH_RULE
                            CARD_CLOSED -> Known.CARD_CLOSED
                            CARD_CRYPTOGRAM_VALIDATION_FAILURE ->
                                Known.CARD_CRYPTOGRAM_VALIDATION_FAILURE
                            CARD_EXPIRED -> Known.CARD_EXPIRED
                            CARD_EXPIRY_DATE_INCORRECT -> Known.CARD_EXPIRY_DATE_INCORRECT
                            CARD_INVALID -> Known.CARD_INVALID
                            CARD_NOT_ACTIVATED -> Known.CARD_NOT_ACTIVATED
                            CARD_PAUSED -> Known.CARD_PAUSED
                            CARD_PIN_INCORRECT -> Known.CARD_PIN_INCORRECT
                            CARD_RESTRICTED -> Known.CARD_RESTRICTED
                            CARD_SECURITY_CODE_INCORRECT -> Known.CARD_SECURITY_CODE_INCORRECT
                            CARD_SPEND_LIMIT_EXCEEDED -> Known.CARD_SPEND_LIMIT_EXCEEDED
                            CONTACT_CARD_ISSUER -> Known.CONTACT_CARD_ISSUER
                            CUSTOMER_ASA_TIMEOUT -> Known.CUSTOMER_ASA_TIMEOUT
                            CUSTOM_ASA_RESULT -> Known.CUSTOM_ASA_RESULT
                            DECLINED -> Known.DECLINED
                            DO_NOT_HONOR -> Known.DO_NOT_HONOR
                            DRIVER_NUMBER_INVALID -> Known.DRIVER_NUMBER_INVALID
                            FORMAT_ERROR -> Known.FORMAT_ERROR
                            INSUFFICIENT_FUNDING_SOURCE_BALANCE ->
                                Known.INSUFFICIENT_FUNDING_SOURCE_BALANCE
                            INSUFFICIENT_FUNDS -> Known.INSUFFICIENT_FUNDS
                            LITHIC_SYSTEM_ERROR -> Known.LITHIC_SYSTEM_ERROR
                            LITHIC_SYSTEM_RATE_LIMIT -> Known.LITHIC_SYSTEM_RATE_LIMIT
                            MALFORMED_ASA_RESPONSE -> Known.MALFORMED_ASA_RESPONSE
                            MERCHANT_INVALID -> Known.MERCHANT_INVALID
                            MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE ->
                                Known.MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE
                            MERCHANT_NOT_PERMITTED -> Known.MERCHANT_NOT_PERMITTED
                            OVER_REVERSAL_ATTEMPTED -> Known.OVER_REVERSAL_ATTEMPTED
                            PIN_BLOCKED -> Known.PIN_BLOCKED
                            PROGRAM_CARD_SPEND_LIMIT_EXCEEDED ->
                                Known.PROGRAM_CARD_SPEND_LIMIT_EXCEEDED
                            PROGRAM_SUSPENDED -> Known.PROGRAM_SUSPENDED
                            PROGRAM_USAGE_RESTRICTION -> Known.PROGRAM_USAGE_RESTRICTION
                            REVERSAL_UNMATCHED -> Known.REVERSAL_UNMATCHED
                            SCA_REQUIRED -> Known.SCA_REQUIRED
                            SECURITY_VIOLATION -> Known.SECURITY_VIOLATION
                            SINGLE_USE_CARD_REATTEMPTED -> Known.SINGLE_USE_CARD_REATTEMPTED
                            SUSPECTED_FRAUD -> Known.SUSPECTED_FRAUD
                            TRANSACTION_INVALID -> Known.TRANSACTION_INVALID
                            TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL ->
                                Known.TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL
                            TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER ->
                                Known.TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER
                            TRANSACTION_PREVIOUSLY_COMPLETED ->
                                Known.TRANSACTION_PREVIOUSLY_COMPLETED
                            UNAUTHORIZED_MERCHANT -> Known.UNAUTHORIZED_MERCHANT
                            VEHICLE_NUMBER_INVALID -> Known.VEHICLE_NUMBER_INVALID
                            CARDHOLDER_CHALLENGED -> Known.CARDHOLDER_CHALLENGED
                            CARDHOLDER_CHALLENGE_FAILED -> Known.CARDHOLDER_CHALLENGE_FAILED
                            else ->
                                throw LithicInvalidDataException("Unknown DetailedResult: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): DetailedResult = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is DetailedResult && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val DECLINE = of("DECLINE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        DECLINE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        DECLINE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            DECLINE -> Value.DECLINE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            DECLINE -> Known.DECLINE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is DeclineActionAuthorization &&
                        code == other.code &&
                        type == other.type &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(code, type, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "DeclineActionAuthorization{code=$code, type=$type, explanation=$explanation, additionalProperties=$additionalProperties}"
            }

            class ChallengeActionAuthorization
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(type, explanation, mutableMapOf())

                /**
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [ChallengeActionAuthorization].
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [ChallengeActionAuthorization]. */
                class Builder internal constructor() {

                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(challengeActionAuthorization: ChallengeActionAuthorization) =
                        apply {
                            type = challengeActionAuthorization.type
                            explanation = challengeActionAuthorization.explanation
                            additionalProperties =
                                challengeActionAuthorization.additionalProperties.toMutableMap()
                        }

                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [ChallengeActionAuthorization].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): ChallengeActionAuthorization =
                        ChallengeActionAuthorization(
                            checkRequired("type", type),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): ChallengeActionAuthorization = apply {
                    if (validated) {
                        return@apply
                    }

                    type().validate()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val CHALLENGE = of("CHALLENGE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        CHALLENGE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        CHALLENGE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            CHALLENGE -> Value.CHALLENGE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            CHALLENGE -> Known.CHALLENGE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is ChallengeActionAuthorization &&
                        type == other.type &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(type, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "ChallengeActionAuthorization{type=$type, explanation=$explanation, additionalProperties=$additionalProperties}"
            }
        }

        /** The event stream during which the rule was evaluated */
        class EventStream @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val AUTHORIZATION = of("AUTHORIZATION")

                @JvmStatic fun of(value: String) = EventStream(JsonField.of(value))
            }

            /** An enum containing [EventStream]'s known values. */
            enum class Known {
                AUTHORIZATION
            }

            /**
             * An enum containing [EventStream]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [EventStream] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUTHORIZATION,
                /**
                 * An enum member indicating that [EventStream] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    AUTHORIZATION -> Value.AUTHORIZATION
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    AUTHORIZATION -> Known.AUTHORIZATION
                    else -> throw LithicInvalidDataException("Unknown EventStream: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): EventStream = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EventStream && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The state of the Auth Rule */
        class AuthRuleState @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val INACTIVE = of("INACTIVE")

                @JvmStatic fun of(value: String) = AuthRuleState(JsonField.of(value))
            }

            /** An enum containing [AuthRuleState]'s known values. */
            enum class Known {
                ACTIVE,
                INACTIVE,
            }

            /**
             * An enum containing [AuthRuleState]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AuthRuleState] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACTIVE,
                INACTIVE,
                /**
                 * An enum member indicating that [AuthRuleState] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ACTIVE -> Value.ACTIVE
                    INACTIVE -> Value.INACTIVE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ACTIVE -> Known.ACTIVE
                    INACTIVE -> Known.INACTIVE
                    else -> throw LithicInvalidDataException("Unknown AuthRuleState: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): AuthRuleState = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is AuthRuleState && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AuthorizationResult &&
                token == other.token &&
                actions == other.actions &&
                authRuleToken == other.authRuleToken &&
                evaluationTime == other.evaluationTime &&
                eventStream == other.eventStream &&
                eventToken == other.eventToken &&
                mode == other.mode &&
                ruleVersion == other.ruleVersion &&
                transactionToken == other.transactionToken &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                token,
                actions,
                authRuleToken,
                evaluationTime,
                eventStream,
                eventToken,
                mode,
                ruleVersion,
                transactionToken,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AuthorizationResult{token=$token, actions=$actions, authRuleToken=$authRuleToken, evaluationTime=$evaluationTime, eventStream=$eventStream, eventToken=$eventToken, mode=$mode, ruleVersion=$ruleVersion, transactionToken=$transactionToken, additionalProperties=$additionalProperties}"
    }

    class AsaFallbackAuthorizationResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val actions: JsonField<List<Action>>,
        private val authRuleToken: JsonField<String>,
        private val evaluationTime: JsonField<OffsetDateTime>,
        private val eventStream: JsonField<EventStream>,
        private val eventToken: JsonField<String>,
        private val mode: JsonField<AuthRuleState>,
        private val ruleVersion: JsonField<Long>,
        private val transactionToken: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
            @JsonProperty("actions")
            @ExcludeMissing
            actions: JsonField<List<Action>> = JsonMissing.of(),
            @JsonProperty("auth_rule_token")
            @ExcludeMissing
            authRuleToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("evaluation_time")
            @ExcludeMissing
            evaluationTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("event_stream")
            @ExcludeMissing
            eventStream: JsonField<EventStream> = JsonMissing.of(),
            @JsonProperty("event_token")
            @ExcludeMissing
            eventToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<AuthRuleState> = JsonMissing.of(),
            @JsonProperty("rule_version")
            @ExcludeMissing
            ruleVersion: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("transaction_token")
            @ExcludeMissing
            transactionToken: JsonField<String> = JsonMissing.of(),
        ) : this(
            token,
            actions,
            authRuleToken,
            evaluationTime,
            eventStream,
            eventToken,
            mode,
            ruleVersion,
            transactionToken,
            mutableMapOf(),
        )

        /**
         * Globally unique identifier for the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * Actions returned by the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun actions(): List<Action> = actions.getRequired("actions")

        /**
         * The Auth Rule token
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun authRuleToken(): String = authRuleToken.getRequired("auth_rule_token")

        /**
         * Timestamp of the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun evaluationTime(): OffsetDateTime = evaluationTime.getRequired("evaluation_time")

        /**
         * The event stream during which the rule was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventStream(): EventStream = eventStream.getRequired("event_stream")

        /**
         * Token of the event that triggered the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventToken(): String = eventToken.getRequired("event_token")

        /**
         * The state of the Auth Rule
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun mode(): AuthRuleState = mode.getRequired("mode")

        /**
         * Version of the rule that was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun ruleVersion(): Long = ruleVersion.getRequired("rule_version")

        /**
         * The token of the transaction that triggered the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun transactionToken(): Optional<String> = transactionToken.getOptional("transaction_token")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

        /**
         * Returns the raw JSON value of [actions].
         *
         * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("actions") @ExcludeMissing fun _actions(): JsonField<List<Action>> = actions

        /**
         * Returns the raw JSON value of [authRuleToken].
         *
         * Unlike [authRuleToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auth_rule_token")
        @ExcludeMissing
        fun _authRuleToken(): JsonField<String> = authRuleToken

        /**
         * Returns the raw JSON value of [evaluationTime].
         *
         * Unlike [evaluationTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("evaluation_time")
        @ExcludeMissing
        fun _evaluationTime(): JsonField<OffsetDateTime> = evaluationTime

        /**
         * Returns the raw JSON value of [eventStream].
         *
         * Unlike [eventStream], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_stream")
        @ExcludeMissing
        fun _eventStream(): JsonField<EventStream> = eventStream

        /**
         * Returns the raw JSON value of [eventToken].
         *
         * Unlike [eventToken], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_token")
        @ExcludeMissing
        fun _eventToken(): JsonField<String> = eventToken

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<AuthRuleState> = mode

        /**
         * Returns the raw JSON value of [ruleVersion].
         *
         * Unlike [ruleVersion], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rule_version")
        @ExcludeMissing
        fun _ruleVersion(): JsonField<Long> = ruleVersion

        /**
         * Returns the raw JSON value of [transactionToken].
         *
         * Unlike [transactionToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("transaction_token")
        @ExcludeMissing
        fun _transactionToken(): JsonField<String> = transactionToken

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of
             * [AsaFallbackAuthorizationResult].
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AsaFallbackAuthorizationResult]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var actions: JsonField<MutableList<Action>>? = null
            private var authRuleToken: JsonField<String>? = null
            private var evaluationTime: JsonField<OffsetDateTime>? = null
            private var eventStream: JsonField<EventStream>? = null
            private var eventToken: JsonField<String>? = null
            private var mode: JsonField<AuthRuleState>? = null
            private var ruleVersion: JsonField<Long>? = null
            private var transactionToken: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(asaFallbackAuthorizationResult: AsaFallbackAuthorizationResult) =
                apply {
                    token = asaFallbackAuthorizationResult.token
                    actions = asaFallbackAuthorizationResult.actions.map { it.toMutableList() }
                    authRuleToken = asaFallbackAuthorizationResult.authRuleToken
                    evaluationTime = asaFallbackAuthorizationResult.evaluationTime
                    eventStream = asaFallbackAuthorizationResult.eventStream
                    eventToken = asaFallbackAuthorizationResult.eventToken
                    mode = asaFallbackAuthorizationResult.mode
                    ruleVersion = asaFallbackAuthorizationResult.ruleVersion
                    transactionToken = asaFallbackAuthorizationResult.transactionToken
                    additionalProperties =
                        asaFallbackAuthorizationResult.additionalProperties.toMutableMap()
                }

            /** Globally unique identifier for the evaluation */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply { this.token = token }

            /** Actions returned by the rule evaluation */
            fun actions(actions: List<Action>) = actions(JsonField.of(actions))

            /**
             * Sets [Builder.actions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.actions] with a well-typed `List<Action>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun actions(actions: JsonField<List<Action>>) = apply {
                this.actions = actions.map { it.toMutableList() }
            }

            /**
             * Adds a single [Action] to [actions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAction(action: Action) = apply {
                actions =
                    (actions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("actions", it).add(action)
                    }
            }

            /**
             * Alias for calling [addAction] with
             * `Action.ofDeclineActionAuthorization(declineActionAuthorization)`.
             */
            fun addAction(declineActionAuthorization: Action.DeclineActionAuthorization) =
                addAction(Action.ofDeclineActionAuthorization(declineActionAuthorization))

            /**
             * Alias for calling [addAction] with
             * `Action.ofChallengeActionAuthorization(challengeActionAuthorization)`.
             */
            fun addAction(challengeActionAuthorization: Action.ChallengeActionAuthorization) =
                addAction(Action.ofChallengeActionAuthorization(challengeActionAuthorization))

            /**
             * Alias for calling [addAction] with
             * `Action.ofApproveActionAsaFallbackAuthorization(approveActionAsaFallbackAuthorization)`.
             */
            fun addAction(
                approveActionAsaFallbackAuthorization: Action.ApproveActionAsaFallbackAuthorization
            ) =
                addAction(
                    Action.ofApproveActionAsaFallbackAuthorization(
                        approveActionAsaFallbackAuthorization
                    )
                )

            /**
             * Alias for calling [addAction] with
             * `Action.ofPartialApproveActionAsaFallbackAuthorization(partialApproveActionAsaFallbackAuthorization)`.
             */
            fun addAction(
                partialApproveActionAsaFallbackAuthorization:
                    Action.PartialApproveActionAsaFallbackAuthorization
            ) =
                addAction(
                    Action.ofPartialApproveActionAsaFallbackAuthorization(
                        partialApproveActionAsaFallbackAuthorization
                    )
                )

            /** The Auth Rule token */
            fun authRuleToken(authRuleToken: String) = authRuleToken(JsonField.of(authRuleToken))

            /**
             * Sets [Builder.authRuleToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authRuleToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authRuleToken(authRuleToken: JsonField<String>) = apply {
                this.authRuleToken = authRuleToken
            }

            /** Timestamp of the rule evaluation */
            fun evaluationTime(evaluationTime: OffsetDateTime) =
                evaluationTime(JsonField.of(evaluationTime))

            /**
             * Sets [Builder.evaluationTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluationTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluationTime(evaluationTime: JsonField<OffsetDateTime>) = apply {
                this.evaluationTime = evaluationTime
            }

            /** The event stream during which the rule was evaluated */
            fun eventStream(eventStream: EventStream) = eventStream(JsonField.of(eventStream))

            /**
             * Sets [Builder.eventStream] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventStream] with a well-typed [EventStream] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventStream(eventStream: JsonField<EventStream>) = apply {
                this.eventStream = eventStream
            }

            /** Token of the event that triggered the evaluation */
            fun eventToken(eventToken: String) = eventToken(JsonField.of(eventToken))

            /**
             * Sets [Builder.eventToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventToken(eventToken: JsonField<String>) = apply { this.eventToken = eventToken }

            /** The state of the Auth Rule */
            fun mode(mode: AuthRuleState) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [AuthRuleState] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mode(mode: JsonField<AuthRuleState>) = apply { this.mode = mode }

            /** Version of the rule that was evaluated */
            fun ruleVersion(ruleVersion: Long) = ruleVersion(JsonField.of(ruleVersion))

            /**
             * Sets [Builder.ruleVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ruleVersion] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ruleVersion(ruleVersion: JsonField<Long>) = apply { this.ruleVersion = ruleVersion }

            /** The token of the transaction that triggered the rule evaluation */
            fun transactionToken(transactionToken: String?) =
                transactionToken(JsonField.ofNullable(transactionToken))

            /**
             * Alias for calling [Builder.transactionToken] with `transactionToken.orElse(null)`.
             */
            fun transactionToken(transactionToken: Optional<String>) =
                transactionToken(transactionToken.getOrNull())

            /**
             * Sets [Builder.transactionToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transactionToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transactionToken(transactionToken: JsonField<String>) = apply {
                this.transactionToken = transactionToken
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AsaFallbackAuthorizationResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AsaFallbackAuthorizationResult =
                AsaFallbackAuthorizationResult(
                    checkRequired("token", token),
                    checkRequired("actions", actions).map { it.toImmutable() },
                    checkRequired("authRuleToken", authRuleToken),
                    checkRequired("evaluationTime", evaluationTime),
                    checkRequired("eventStream", eventStream),
                    checkRequired("eventToken", eventToken),
                    checkRequired("mode", mode),
                    checkRequired("ruleVersion", ruleVersion),
                    checkRequired("transactionToken", transactionToken),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LithicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AsaFallbackAuthorizationResult = apply {
            if (validated) {
                return@apply
            }

            token()
            actions().forEach { it.validate() }
            authRuleToken()
            evaluationTime()
            eventStream().validate()
            eventToken()
            mode().validate()
            ruleVersion()
            transactionToken()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LithicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (token.asKnown().isPresent) 1 else 0) +
                (actions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (authRuleToken.asKnown().isPresent) 1 else 0) +
                (if (evaluationTime.asKnown().isPresent) 1 else 0) +
                (eventStream.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventToken.asKnown().isPresent) 1 else 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (if (ruleVersion.asKnown().isPresent) 1 else 0) +
                (if (transactionToken.asKnown().isPresent) 1 else 0)

        /**
         * An applicable fallback rule approves the authorization unless it declines, challenges, or
         * partially approves it, so this action does not change the outcome. It records the rule's
         * explanation in the rule results.
         */
        @JsonDeserialize(using = Action.Deserializer::class)
        @JsonSerialize(using = Action.Serializer::class)
        class Action
        private constructor(
            private val declineActionAuthorization: DeclineActionAuthorization? = null,
            private val challengeActionAuthorization: ChallengeActionAuthorization? = null,
            private val approveActionAsaFallbackAuthorization:
                ApproveActionAsaFallbackAuthorization? =
                null,
            private val partialApproveActionAsaFallbackAuthorization:
                PartialApproveActionAsaFallbackAuthorization? =
                null,
            private val _json: JsonValue? = null,
        ) {

            fun declineActionAuthorization(): Optional<DeclineActionAuthorization> =
                Optional.ofNullable(declineActionAuthorization)

            fun challengeActionAuthorization(): Optional<ChallengeActionAuthorization> =
                Optional.ofNullable(challengeActionAuthorization)

            /**
             * An applicable fallback rule approves the authorization unless it declines,
             * challenges, or partially approves it, so this action does not change the outcome. It
             * records the rule's explanation in the rule results.
             */
            fun approveActionAsaFallbackAuthorization():
                Optional<ApproveActionAsaFallbackAuthorization> =
                Optional.ofNullable(approveActionAsaFallbackAuthorization)

            fun partialApproveActionAsaFallbackAuthorization():
                Optional<PartialApproveActionAsaFallbackAuthorization> =
                Optional.ofNullable(partialApproveActionAsaFallbackAuthorization)

            fun isDeclineActionAuthorization(): Boolean = declineActionAuthorization != null

            fun isChallengeActionAuthorization(): Boolean = challengeActionAuthorization != null

            fun isApproveActionAsaFallbackAuthorization(): Boolean =
                approveActionAsaFallbackAuthorization != null

            fun isPartialApproveActionAsaFallbackAuthorization(): Boolean =
                partialApproveActionAsaFallbackAuthorization != null

            fun asDeclineActionAuthorization(): DeclineActionAuthorization =
                declineActionAuthorization.getOrThrow("declineActionAuthorization")

            fun asChallengeActionAuthorization(): ChallengeActionAuthorization =
                challengeActionAuthorization.getOrThrow("challengeActionAuthorization")

            /**
             * An applicable fallback rule approves the authorization unless it declines,
             * challenges, or partially approves it, so this action does not change the outcome. It
             * records the rule's explanation in the rule results.
             */
            fun asApproveActionAsaFallbackAuthorization(): ApproveActionAsaFallbackAuthorization =
                approveActionAsaFallbackAuthorization.getOrThrow(
                    "approveActionAsaFallbackAuthorization"
                )

            fun asPartialApproveActionAsaFallbackAuthorization():
                PartialApproveActionAsaFallbackAuthorization =
                partialApproveActionAsaFallbackAuthorization.getOrThrow(
                    "partialApproveActionAsaFallbackAuthorization"
                )

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.lithic.api.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = action.accept(new Action.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitDeclineActionAuthorization(DeclineActionAuthorization declineActionAuthorization) {
             *         return Optional.of(declineActionAuthorization.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LithicInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    declineActionAuthorization != null ->
                        visitor.visitDeclineActionAuthorization(declineActionAuthorization)
                    challengeActionAuthorization != null ->
                        visitor.visitChallengeActionAuthorization(challengeActionAuthorization)
                    approveActionAsaFallbackAuthorization != null ->
                        visitor.visitApproveActionAsaFallbackAuthorization(
                            approveActionAsaFallbackAuthorization
                        )
                    partialApproveActionAsaFallbackAuthorization != null ->
                        visitor.visitPartialApproveActionAsaFallbackAuthorization(
                            partialApproveActionAsaFallbackAuthorization
                        )
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Action = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitDeclineActionAuthorization(
                            declineActionAuthorization: DeclineActionAuthorization
                        ) {
                            declineActionAuthorization.validate()
                        }

                        override fun visitChallengeActionAuthorization(
                            challengeActionAuthorization: ChallengeActionAuthorization
                        ) {
                            challengeActionAuthorization.validate()
                        }

                        override fun visitApproveActionAsaFallbackAuthorization(
                            approveActionAsaFallbackAuthorization:
                                ApproveActionAsaFallbackAuthorization
                        ) {
                            approveActionAsaFallbackAuthorization.validate()
                        }

                        override fun visitPartialApproveActionAsaFallbackAuthorization(
                            partialApproveActionAsaFallbackAuthorization:
                                PartialApproveActionAsaFallbackAuthorization
                        ) {
                            partialApproveActionAsaFallbackAuthorization.validate()
                        }
                    }
                )
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                accept(
                    object : Visitor<Int> {
                        override fun visitDeclineActionAuthorization(
                            declineActionAuthorization: DeclineActionAuthorization
                        ) = declineActionAuthorization.validity()

                        override fun visitChallengeActionAuthorization(
                            challengeActionAuthorization: ChallengeActionAuthorization
                        ) = challengeActionAuthorization.validity()

                        override fun visitApproveActionAsaFallbackAuthorization(
                            approveActionAsaFallbackAuthorization:
                                ApproveActionAsaFallbackAuthorization
                        ) = approveActionAsaFallbackAuthorization.validity()

                        override fun visitPartialApproveActionAsaFallbackAuthorization(
                            partialApproveActionAsaFallbackAuthorization:
                                PartialApproveActionAsaFallbackAuthorization
                        ) = partialApproveActionAsaFallbackAuthorization.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Action &&
                    declineActionAuthorization == other.declineActionAuthorization &&
                    challengeActionAuthorization == other.challengeActionAuthorization &&
                    approveActionAsaFallbackAuthorization ==
                        other.approveActionAsaFallbackAuthorization &&
                    partialApproveActionAsaFallbackAuthorization ==
                        other.partialApproveActionAsaFallbackAuthorization
            }

            override fun hashCode(): Int =
                Objects.hash(
                    declineActionAuthorization,
                    challengeActionAuthorization,
                    approveActionAsaFallbackAuthorization,
                    partialApproveActionAsaFallbackAuthorization,
                )

            override fun toString(): String =
                when {
                    declineActionAuthorization != null ->
                        "Action{declineActionAuthorization=$declineActionAuthorization}"
                    challengeActionAuthorization != null ->
                        "Action{challengeActionAuthorization=$challengeActionAuthorization}"
                    approveActionAsaFallbackAuthorization != null ->
                        "Action{approveActionAsaFallbackAuthorization=$approveActionAsaFallbackAuthorization}"
                    partialApproveActionAsaFallbackAuthorization != null ->
                        "Action{partialApproveActionAsaFallbackAuthorization=$partialApproveActionAsaFallbackAuthorization}"
                    _json != null -> "Action{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Action")
                }

            companion object {

                @JvmStatic
                fun ofDeclineActionAuthorization(
                    declineActionAuthorization: DeclineActionAuthorization
                ) = Action(declineActionAuthorization = declineActionAuthorization)

                @JvmStatic
                fun ofChallengeActionAuthorization(
                    challengeActionAuthorization: ChallengeActionAuthorization
                ) = Action(challengeActionAuthorization = challengeActionAuthorization)

                /**
                 * An applicable fallback rule approves the authorization unless it declines,
                 * challenges, or partially approves it, so this action does not change the outcome.
                 * It records the rule's explanation in the rule results.
                 */
                @JvmStatic
                fun ofApproveActionAsaFallbackAuthorization(
                    approveActionAsaFallbackAuthorization: ApproveActionAsaFallbackAuthorization
                ) =
                    Action(
                        approveActionAsaFallbackAuthorization =
                            approveActionAsaFallbackAuthorization
                    )

                @JvmStatic
                fun ofPartialApproveActionAsaFallbackAuthorization(
                    partialApproveActionAsaFallbackAuthorization:
                        PartialApproveActionAsaFallbackAuthorization
                ) =
                    Action(
                        partialApproveActionAsaFallbackAuthorization =
                            partialApproveActionAsaFallbackAuthorization
                    )
            }

            /**
             * An interface that defines how to map each variant of [Action] to a value of type [T].
             */
            interface Visitor<out T> {

                fun visitDeclineActionAuthorization(
                    declineActionAuthorization: DeclineActionAuthorization
                ): T

                fun visitChallengeActionAuthorization(
                    challengeActionAuthorization: ChallengeActionAuthorization
                ): T

                /**
                 * An applicable fallback rule approves the authorization unless it declines,
                 * challenges, or partially approves it, so this action does not change the outcome.
                 * It records the rule's explanation in the rule results.
                 */
                fun visitApproveActionAsaFallbackAuthorization(
                    approveActionAsaFallbackAuthorization: ApproveActionAsaFallbackAuthorization
                ): T

                fun visitPartialApproveActionAsaFallbackAuthorization(
                    partialApproveActionAsaFallbackAuthorization:
                        PartialApproveActionAsaFallbackAuthorization
                ): T

                /**
                 * Maps an unknown variant of [Action] to a value of type [T].
                 *
                 * An instance of [Action] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * @throws LithicInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LithicInvalidDataException("Unknown Action: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Action>(Action::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Action {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<DeclineActionAuthorization>())
                                    ?.let { Action(declineActionAuthorization = it, _json = json) },
                                tryDeserialize(node, jacksonTypeRef<ChallengeActionAuthorization>())
                                    ?.let {
                                        Action(challengeActionAuthorization = it, _json = json)
                                    },
                                tryDeserialize(
                                        node,
                                        jacksonTypeRef<ApproveActionAsaFallbackAuthorization>(),
                                    )
                                    ?.let {
                                        Action(
                                            approveActionAsaFallbackAuthorization = it,
                                            _json = json,
                                        )
                                    },
                                tryDeserialize(
                                        node,
                                        jacksonTypeRef<
                                            PartialApproveActionAsaFallbackAuthorization
                                        >(),
                                    )
                                    ?.let {
                                        Action(
                                            partialApproveActionAsaFallbackAuthorization = it,
                                            _json = json,
                                        )
                                    },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Action(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Action>(Action::class) {

                override fun serialize(
                    value: Action,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.declineActionAuthorization != null ->
                            generator.writeObject(value.declineActionAuthorization)
                        value.challengeActionAuthorization != null ->
                            generator.writeObject(value.challengeActionAuthorization)
                        value.approveActionAsaFallbackAuthorization != null ->
                            generator.writeObject(value.approveActionAsaFallbackAuthorization)
                        value.partialApproveActionAsaFallbackAuthorization != null ->
                            generator.writeObject(
                                value.partialApproveActionAsaFallbackAuthorization
                            )
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Action")
                    }
                }
            }

            class DeclineActionAuthorization
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val code: JsonField<DetailedResult>,
                private val type: JsonField<Type>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("code")
                    @ExcludeMissing
                    code: JsonField<DetailedResult> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                ) : this(code, type, mutableMapOf())

                /**
                 * The detailed result code explaining the specific reason for the decline
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun code(): DetailedResult = code.getRequired("code")

                /**
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Returns the raw JSON value of [code].
                 *
                 * Unlike [code], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<DetailedResult> = code

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [DeclineActionAuthorization].
                     *
                     * The following fields are required:
                     * ```java
                     * .code()
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [DeclineActionAuthorization]. */
                class Builder internal constructor() {

                    private var code: JsonField<DetailedResult>? = null
                    private var type: JsonField<Type>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(declineActionAuthorization: DeclineActionAuthorization) =
                        apply {
                            code = declineActionAuthorization.code
                            type = declineActionAuthorization.type
                            additionalProperties =
                                declineActionAuthorization.additionalProperties.toMutableMap()
                        }

                    /** The detailed result code explaining the specific reason for the decline */
                    fun code(code: DetailedResult) = code(JsonField.of(code))

                    /**
                     * Sets [Builder.code] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.code] with a well-typed [DetailedResult]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun code(code: JsonField<DetailedResult>) = apply { this.code = code }

                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [DeclineActionAuthorization].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .code()
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): DeclineActionAuthorization =
                        DeclineActionAuthorization(
                            checkRequired("code", code),
                            checkRequired("type", type),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): DeclineActionAuthorization = apply {
                    if (validated) {
                        return@apply
                    }

                    code().validate()
                    type().validate()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (code.asKnown().getOrNull()?.validity() ?: 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0)

                /** The detailed result code explaining the specific reason for the decline */
                class DetailedResult
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField
                        val ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED =
                            of("ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED")

                        @JvmField val ACCOUNT_DELINQUENT = of("ACCOUNT_DELINQUENT")

                        @JvmField val ACCOUNT_INACTIVE = of("ACCOUNT_INACTIVE")

                        @JvmField
                        val ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED =
                            of("ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED")

                        @JvmField
                        val ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED =
                            of("ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED")

                        @JvmField val ACCOUNT_PAUSED = of("ACCOUNT_PAUSED")

                        @JvmField val ACCOUNT_UNDER_REVIEW = of("ACCOUNT_UNDER_REVIEW")

                        @JvmField val ADDRESS_INCORRECT = of("ADDRESS_INCORRECT")

                        @JvmField val APPROVED = of("APPROVED")

                        @JvmField val AUTH_RULE_ALLOWED_COUNTRY = of("AUTH_RULE_ALLOWED_COUNTRY")

                        @JvmField val AUTH_RULE_ALLOWED_MCC = of("AUTH_RULE_ALLOWED_MCC")

                        @JvmField val AUTH_RULE_BLOCKED_COUNTRY = of("AUTH_RULE_BLOCKED_COUNTRY")

                        @JvmField val AUTH_RULE_BLOCKED_MCC = of("AUTH_RULE_BLOCKED_MCC")

                        @JvmField val AUTH_RULE = of("AUTH_RULE")

                        @JvmField val CARD_CLOSED = of("CARD_CLOSED")

                        @JvmField
                        val CARD_CRYPTOGRAM_VALIDATION_FAILURE =
                            of("CARD_CRYPTOGRAM_VALIDATION_FAILURE")

                        @JvmField val CARD_EXPIRED = of("CARD_EXPIRED")

                        @JvmField val CARD_EXPIRY_DATE_INCORRECT = of("CARD_EXPIRY_DATE_INCORRECT")

                        @JvmField val CARD_INVALID = of("CARD_INVALID")

                        @JvmField val CARD_NOT_ACTIVATED = of("CARD_NOT_ACTIVATED")

                        @JvmField val CARD_PAUSED = of("CARD_PAUSED")

                        @JvmField val CARD_PIN_INCORRECT = of("CARD_PIN_INCORRECT")

                        @JvmField val CARD_RESTRICTED = of("CARD_RESTRICTED")

                        @JvmField
                        val CARD_SECURITY_CODE_INCORRECT = of("CARD_SECURITY_CODE_INCORRECT")

                        @JvmField val CARD_SPEND_LIMIT_EXCEEDED = of("CARD_SPEND_LIMIT_EXCEEDED")

                        @JvmField val CONTACT_CARD_ISSUER = of("CONTACT_CARD_ISSUER")

                        @JvmField val CUSTOMER_ASA_TIMEOUT = of("CUSTOMER_ASA_TIMEOUT")

                        @JvmField val CUSTOM_ASA_RESULT = of("CUSTOM_ASA_RESULT")

                        @JvmField val DECLINED = of("DECLINED")

                        @JvmField val DO_NOT_HONOR = of("DO_NOT_HONOR")

                        @JvmField val DRIVER_NUMBER_INVALID = of("DRIVER_NUMBER_INVALID")

                        @JvmField val FORMAT_ERROR = of("FORMAT_ERROR")

                        @JvmField
                        val INSUFFICIENT_FUNDING_SOURCE_BALANCE =
                            of("INSUFFICIENT_FUNDING_SOURCE_BALANCE")

                        @JvmField val INSUFFICIENT_FUNDS = of("INSUFFICIENT_FUNDS")

                        @JvmField val LITHIC_SYSTEM_ERROR = of("LITHIC_SYSTEM_ERROR")

                        @JvmField val LITHIC_SYSTEM_RATE_LIMIT = of("LITHIC_SYSTEM_RATE_LIMIT")

                        @JvmField val MALFORMED_ASA_RESPONSE = of("MALFORMED_ASA_RESPONSE")

                        @JvmField val MERCHANT_INVALID = of("MERCHANT_INVALID")

                        @JvmField
                        val MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE =
                            of("MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE")

                        @JvmField val MERCHANT_NOT_PERMITTED = of("MERCHANT_NOT_PERMITTED")

                        @JvmField val OVER_REVERSAL_ATTEMPTED = of("OVER_REVERSAL_ATTEMPTED")

                        @JvmField val PIN_BLOCKED = of("PIN_BLOCKED")

                        @JvmField
                        val PROGRAM_CARD_SPEND_LIMIT_EXCEEDED =
                            of("PROGRAM_CARD_SPEND_LIMIT_EXCEEDED")

                        @JvmField val PROGRAM_SUSPENDED = of("PROGRAM_SUSPENDED")

                        @JvmField val PROGRAM_USAGE_RESTRICTION = of("PROGRAM_USAGE_RESTRICTION")

                        @JvmField val REVERSAL_UNMATCHED = of("REVERSAL_UNMATCHED")

                        @JvmField val SCA_REQUIRED = of("SCA_REQUIRED")

                        @JvmField val SECURITY_VIOLATION = of("SECURITY_VIOLATION")

                        @JvmField
                        val SINGLE_USE_CARD_REATTEMPTED = of("SINGLE_USE_CARD_REATTEMPTED")

                        @JvmField val SUSPECTED_FRAUD = of("SUSPECTED_FRAUD")

                        @JvmField val TRANSACTION_INVALID = of("TRANSACTION_INVALID")

                        @JvmField
                        val TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL =
                            of("TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL")

                        @JvmField
                        val TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER =
                            of("TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER")

                        @JvmField
                        val TRANSACTION_PREVIOUSLY_COMPLETED =
                            of("TRANSACTION_PREVIOUSLY_COMPLETED")

                        @JvmField val UNAUTHORIZED_MERCHANT = of("UNAUTHORIZED_MERCHANT")

                        @JvmField val VEHICLE_NUMBER_INVALID = of("VEHICLE_NUMBER_INVALID")

                        @JvmField val CARDHOLDER_CHALLENGED = of("CARDHOLDER_CHALLENGED")

                        @JvmField
                        val CARDHOLDER_CHALLENGE_FAILED = of("CARDHOLDER_CHALLENGE_FAILED")

                        @JvmStatic fun of(value: String) = DetailedResult(JsonField.of(value))
                    }

                    /** An enum containing [DetailedResult]'s known values. */
                    enum class Known {
                        ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_DELINQUENT,
                        ACCOUNT_INACTIVE,
                        ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_PAUSED,
                        ACCOUNT_UNDER_REVIEW,
                        ADDRESS_INCORRECT,
                        APPROVED,
                        AUTH_RULE_ALLOWED_COUNTRY,
                        AUTH_RULE_ALLOWED_MCC,
                        AUTH_RULE_BLOCKED_COUNTRY,
                        AUTH_RULE_BLOCKED_MCC,
                        AUTH_RULE,
                        CARD_CLOSED,
                        CARD_CRYPTOGRAM_VALIDATION_FAILURE,
                        CARD_EXPIRED,
                        CARD_EXPIRY_DATE_INCORRECT,
                        CARD_INVALID,
                        CARD_NOT_ACTIVATED,
                        CARD_PAUSED,
                        CARD_PIN_INCORRECT,
                        CARD_RESTRICTED,
                        CARD_SECURITY_CODE_INCORRECT,
                        CARD_SPEND_LIMIT_EXCEEDED,
                        CONTACT_CARD_ISSUER,
                        CUSTOMER_ASA_TIMEOUT,
                        CUSTOM_ASA_RESULT,
                        DECLINED,
                        DO_NOT_HONOR,
                        DRIVER_NUMBER_INVALID,
                        FORMAT_ERROR,
                        INSUFFICIENT_FUNDING_SOURCE_BALANCE,
                        INSUFFICIENT_FUNDS,
                        LITHIC_SYSTEM_ERROR,
                        LITHIC_SYSTEM_RATE_LIMIT,
                        MALFORMED_ASA_RESPONSE,
                        MERCHANT_INVALID,
                        MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE,
                        MERCHANT_NOT_PERMITTED,
                        OVER_REVERSAL_ATTEMPTED,
                        PIN_BLOCKED,
                        PROGRAM_CARD_SPEND_LIMIT_EXCEEDED,
                        PROGRAM_SUSPENDED,
                        PROGRAM_USAGE_RESTRICTION,
                        REVERSAL_UNMATCHED,
                        SCA_REQUIRED,
                        SECURITY_VIOLATION,
                        SINGLE_USE_CARD_REATTEMPTED,
                        SUSPECTED_FRAUD,
                        TRANSACTION_INVALID,
                        TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL,
                        TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER,
                        TRANSACTION_PREVIOUSLY_COMPLETED,
                        UNAUTHORIZED_MERCHANT,
                        VEHICLE_NUMBER_INVALID,
                        CARDHOLDER_CHALLENGED,
                        CARDHOLDER_CHALLENGE_FAILED,
                    }

                    /**
                     * An enum containing [DetailedResult]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [DetailedResult] can contain an unknown value in a couple of
                     * cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_DELINQUENT,
                        ACCOUNT_INACTIVE,
                        ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED,
                        ACCOUNT_PAUSED,
                        ACCOUNT_UNDER_REVIEW,
                        ADDRESS_INCORRECT,
                        APPROVED,
                        AUTH_RULE_ALLOWED_COUNTRY,
                        AUTH_RULE_ALLOWED_MCC,
                        AUTH_RULE_BLOCKED_COUNTRY,
                        AUTH_RULE_BLOCKED_MCC,
                        AUTH_RULE,
                        CARD_CLOSED,
                        CARD_CRYPTOGRAM_VALIDATION_FAILURE,
                        CARD_EXPIRED,
                        CARD_EXPIRY_DATE_INCORRECT,
                        CARD_INVALID,
                        CARD_NOT_ACTIVATED,
                        CARD_PAUSED,
                        CARD_PIN_INCORRECT,
                        CARD_RESTRICTED,
                        CARD_SECURITY_CODE_INCORRECT,
                        CARD_SPEND_LIMIT_EXCEEDED,
                        CONTACT_CARD_ISSUER,
                        CUSTOMER_ASA_TIMEOUT,
                        CUSTOM_ASA_RESULT,
                        DECLINED,
                        DO_NOT_HONOR,
                        DRIVER_NUMBER_INVALID,
                        FORMAT_ERROR,
                        INSUFFICIENT_FUNDING_SOURCE_BALANCE,
                        INSUFFICIENT_FUNDS,
                        LITHIC_SYSTEM_ERROR,
                        LITHIC_SYSTEM_RATE_LIMIT,
                        MALFORMED_ASA_RESPONSE,
                        MERCHANT_INVALID,
                        MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE,
                        MERCHANT_NOT_PERMITTED,
                        OVER_REVERSAL_ATTEMPTED,
                        PIN_BLOCKED,
                        PROGRAM_CARD_SPEND_LIMIT_EXCEEDED,
                        PROGRAM_SUSPENDED,
                        PROGRAM_USAGE_RESTRICTION,
                        REVERSAL_UNMATCHED,
                        SCA_REQUIRED,
                        SECURITY_VIOLATION,
                        SINGLE_USE_CARD_REATTEMPTED,
                        SUSPECTED_FRAUD,
                        TRANSACTION_INVALID,
                        TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL,
                        TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER,
                        TRANSACTION_PREVIOUSLY_COMPLETED,
                        UNAUTHORIZED_MERCHANT,
                        VEHICLE_NUMBER_INVALID,
                        CARDHOLDER_CHALLENGED,
                        CARDHOLDER_CHALLENGE_FAILED,
                        /**
                         * An enum member indicating that [DetailedResult] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED ->
                                Value.ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_DELINQUENT -> Value.ACCOUNT_DELINQUENT
                            ACCOUNT_INACTIVE -> Value.ACCOUNT_INACTIVE
                            ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED ->
                                Value.ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED ->
                                Value.ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_PAUSED -> Value.ACCOUNT_PAUSED
                            ACCOUNT_UNDER_REVIEW -> Value.ACCOUNT_UNDER_REVIEW
                            ADDRESS_INCORRECT -> Value.ADDRESS_INCORRECT
                            APPROVED -> Value.APPROVED
                            AUTH_RULE_ALLOWED_COUNTRY -> Value.AUTH_RULE_ALLOWED_COUNTRY
                            AUTH_RULE_ALLOWED_MCC -> Value.AUTH_RULE_ALLOWED_MCC
                            AUTH_RULE_BLOCKED_COUNTRY -> Value.AUTH_RULE_BLOCKED_COUNTRY
                            AUTH_RULE_BLOCKED_MCC -> Value.AUTH_RULE_BLOCKED_MCC
                            AUTH_RULE -> Value.AUTH_RULE
                            CARD_CLOSED -> Value.CARD_CLOSED
                            CARD_CRYPTOGRAM_VALIDATION_FAILURE ->
                                Value.CARD_CRYPTOGRAM_VALIDATION_FAILURE
                            CARD_EXPIRED -> Value.CARD_EXPIRED
                            CARD_EXPIRY_DATE_INCORRECT -> Value.CARD_EXPIRY_DATE_INCORRECT
                            CARD_INVALID -> Value.CARD_INVALID
                            CARD_NOT_ACTIVATED -> Value.CARD_NOT_ACTIVATED
                            CARD_PAUSED -> Value.CARD_PAUSED
                            CARD_PIN_INCORRECT -> Value.CARD_PIN_INCORRECT
                            CARD_RESTRICTED -> Value.CARD_RESTRICTED
                            CARD_SECURITY_CODE_INCORRECT -> Value.CARD_SECURITY_CODE_INCORRECT
                            CARD_SPEND_LIMIT_EXCEEDED -> Value.CARD_SPEND_LIMIT_EXCEEDED
                            CONTACT_CARD_ISSUER -> Value.CONTACT_CARD_ISSUER
                            CUSTOMER_ASA_TIMEOUT -> Value.CUSTOMER_ASA_TIMEOUT
                            CUSTOM_ASA_RESULT -> Value.CUSTOM_ASA_RESULT
                            DECLINED -> Value.DECLINED
                            DO_NOT_HONOR -> Value.DO_NOT_HONOR
                            DRIVER_NUMBER_INVALID -> Value.DRIVER_NUMBER_INVALID
                            FORMAT_ERROR -> Value.FORMAT_ERROR
                            INSUFFICIENT_FUNDING_SOURCE_BALANCE ->
                                Value.INSUFFICIENT_FUNDING_SOURCE_BALANCE
                            INSUFFICIENT_FUNDS -> Value.INSUFFICIENT_FUNDS
                            LITHIC_SYSTEM_ERROR -> Value.LITHIC_SYSTEM_ERROR
                            LITHIC_SYSTEM_RATE_LIMIT -> Value.LITHIC_SYSTEM_RATE_LIMIT
                            MALFORMED_ASA_RESPONSE -> Value.MALFORMED_ASA_RESPONSE
                            MERCHANT_INVALID -> Value.MERCHANT_INVALID
                            MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE ->
                                Value.MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE
                            MERCHANT_NOT_PERMITTED -> Value.MERCHANT_NOT_PERMITTED
                            OVER_REVERSAL_ATTEMPTED -> Value.OVER_REVERSAL_ATTEMPTED
                            PIN_BLOCKED -> Value.PIN_BLOCKED
                            PROGRAM_CARD_SPEND_LIMIT_EXCEEDED ->
                                Value.PROGRAM_CARD_SPEND_LIMIT_EXCEEDED
                            PROGRAM_SUSPENDED -> Value.PROGRAM_SUSPENDED
                            PROGRAM_USAGE_RESTRICTION -> Value.PROGRAM_USAGE_RESTRICTION
                            REVERSAL_UNMATCHED -> Value.REVERSAL_UNMATCHED
                            SCA_REQUIRED -> Value.SCA_REQUIRED
                            SECURITY_VIOLATION -> Value.SECURITY_VIOLATION
                            SINGLE_USE_CARD_REATTEMPTED -> Value.SINGLE_USE_CARD_REATTEMPTED
                            SUSPECTED_FRAUD -> Value.SUSPECTED_FRAUD
                            TRANSACTION_INVALID -> Value.TRANSACTION_INVALID
                            TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL ->
                                Value.TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL
                            TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER ->
                                Value.TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER
                            TRANSACTION_PREVIOUSLY_COMPLETED ->
                                Value.TRANSACTION_PREVIOUSLY_COMPLETED
                            UNAUTHORIZED_MERCHANT -> Value.UNAUTHORIZED_MERCHANT
                            VEHICLE_NUMBER_INVALID -> Value.VEHICLE_NUMBER_INVALID
                            CARDHOLDER_CHALLENGED -> Value.CARDHOLDER_CHALLENGED
                            CARDHOLDER_CHALLENGE_FAILED -> Value.CARDHOLDER_CHALLENGE_FAILED
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED ->
                                Known.ACCOUNT_DAILY_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_DELINQUENT -> Known.ACCOUNT_DELINQUENT
                            ACCOUNT_INACTIVE -> Known.ACCOUNT_INACTIVE
                            ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED ->
                                Known.ACCOUNT_LIFETIME_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED ->
                                Known.ACCOUNT_MONTHLY_SPEND_LIMIT_EXCEEDED
                            ACCOUNT_PAUSED -> Known.ACCOUNT_PAUSED
                            ACCOUNT_UNDER_REVIEW -> Known.ACCOUNT_UNDER_REVIEW
                            ADDRESS_INCORRECT -> Known.ADDRESS_INCORRECT
                            APPROVED -> Known.APPROVED
                            AUTH_RULE_ALLOWED_COUNTRY -> Known.AUTH_RULE_ALLOWED_COUNTRY
                            AUTH_RULE_ALLOWED_MCC -> Known.AUTH_RULE_ALLOWED_MCC
                            AUTH_RULE_BLOCKED_COUNTRY -> Known.AUTH_RULE_BLOCKED_COUNTRY
                            AUTH_RULE_BLOCKED_MCC -> Known.AUTH_RULE_BLOCKED_MCC
                            AUTH_RULE -> Known.AUTH_RULE
                            CARD_CLOSED -> Known.CARD_CLOSED
                            CARD_CRYPTOGRAM_VALIDATION_FAILURE ->
                                Known.CARD_CRYPTOGRAM_VALIDATION_FAILURE
                            CARD_EXPIRED -> Known.CARD_EXPIRED
                            CARD_EXPIRY_DATE_INCORRECT -> Known.CARD_EXPIRY_DATE_INCORRECT
                            CARD_INVALID -> Known.CARD_INVALID
                            CARD_NOT_ACTIVATED -> Known.CARD_NOT_ACTIVATED
                            CARD_PAUSED -> Known.CARD_PAUSED
                            CARD_PIN_INCORRECT -> Known.CARD_PIN_INCORRECT
                            CARD_RESTRICTED -> Known.CARD_RESTRICTED
                            CARD_SECURITY_CODE_INCORRECT -> Known.CARD_SECURITY_CODE_INCORRECT
                            CARD_SPEND_LIMIT_EXCEEDED -> Known.CARD_SPEND_LIMIT_EXCEEDED
                            CONTACT_CARD_ISSUER -> Known.CONTACT_CARD_ISSUER
                            CUSTOMER_ASA_TIMEOUT -> Known.CUSTOMER_ASA_TIMEOUT
                            CUSTOM_ASA_RESULT -> Known.CUSTOM_ASA_RESULT
                            DECLINED -> Known.DECLINED
                            DO_NOT_HONOR -> Known.DO_NOT_HONOR
                            DRIVER_NUMBER_INVALID -> Known.DRIVER_NUMBER_INVALID
                            FORMAT_ERROR -> Known.FORMAT_ERROR
                            INSUFFICIENT_FUNDING_SOURCE_BALANCE ->
                                Known.INSUFFICIENT_FUNDING_SOURCE_BALANCE
                            INSUFFICIENT_FUNDS -> Known.INSUFFICIENT_FUNDS
                            LITHIC_SYSTEM_ERROR -> Known.LITHIC_SYSTEM_ERROR
                            LITHIC_SYSTEM_RATE_LIMIT -> Known.LITHIC_SYSTEM_RATE_LIMIT
                            MALFORMED_ASA_RESPONSE -> Known.MALFORMED_ASA_RESPONSE
                            MERCHANT_INVALID -> Known.MERCHANT_INVALID
                            MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE ->
                                Known.MERCHANT_LOCKED_CARD_ATTEMPTED_ELSEWHERE
                            MERCHANT_NOT_PERMITTED -> Known.MERCHANT_NOT_PERMITTED
                            OVER_REVERSAL_ATTEMPTED -> Known.OVER_REVERSAL_ATTEMPTED
                            PIN_BLOCKED -> Known.PIN_BLOCKED
                            PROGRAM_CARD_SPEND_LIMIT_EXCEEDED ->
                                Known.PROGRAM_CARD_SPEND_LIMIT_EXCEEDED
                            PROGRAM_SUSPENDED -> Known.PROGRAM_SUSPENDED
                            PROGRAM_USAGE_RESTRICTION -> Known.PROGRAM_USAGE_RESTRICTION
                            REVERSAL_UNMATCHED -> Known.REVERSAL_UNMATCHED
                            SCA_REQUIRED -> Known.SCA_REQUIRED
                            SECURITY_VIOLATION -> Known.SECURITY_VIOLATION
                            SINGLE_USE_CARD_REATTEMPTED -> Known.SINGLE_USE_CARD_REATTEMPTED
                            SUSPECTED_FRAUD -> Known.SUSPECTED_FRAUD
                            TRANSACTION_INVALID -> Known.TRANSACTION_INVALID
                            TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL ->
                                Known.TRANSACTION_NOT_PERMITTED_TO_ACQUIRER_OR_TERMINAL
                            TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER ->
                                Known.TRANSACTION_NOT_PERMITTED_TO_ISSUER_OR_CARDHOLDER
                            TRANSACTION_PREVIOUSLY_COMPLETED ->
                                Known.TRANSACTION_PREVIOUSLY_COMPLETED
                            UNAUTHORIZED_MERCHANT -> Known.UNAUTHORIZED_MERCHANT
                            VEHICLE_NUMBER_INVALID -> Known.VEHICLE_NUMBER_INVALID
                            CARDHOLDER_CHALLENGED -> Known.CARDHOLDER_CHALLENGED
                            CARDHOLDER_CHALLENGE_FAILED -> Known.CARDHOLDER_CHALLENGE_FAILED
                            else ->
                                throw LithicInvalidDataException("Unknown DetailedResult: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): DetailedResult = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is DetailedResult && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val DECLINE = of("DECLINE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        DECLINE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        DECLINE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            DECLINE -> Value.DECLINE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            DECLINE -> Known.DECLINE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is DeclineActionAuthorization &&
                        code == other.code &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(code, type, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "DeclineActionAuthorization{code=$code, type=$type, additionalProperties=$additionalProperties}"
            }

            class ChallengeActionAuthorization
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val type: JsonField<Type>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of()
                ) : this(type, mutableMapOf())

                /**
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [ChallengeActionAuthorization].
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [ChallengeActionAuthorization]. */
                class Builder internal constructor() {

                    private var type: JsonField<Type>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(challengeActionAuthorization: ChallengeActionAuthorization) =
                        apply {
                            type = challengeActionAuthorization.type
                            additionalProperties =
                                challengeActionAuthorization.additionalProperties.toMutableMap()
                        }

                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [ChallengeActionAuthorization].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): ChallengeActionAuthorization =
                        ChallengeActionAuthorization(
                            checkRequired("type", type),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): ChallengeActionAuthorization = apply {
                    if (validated) {
                        return@apply
                    }

                    type().validate()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0)

                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val CHALLENGE = of("CHALLENGE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        CHALLENGE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        CHALLENGE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            CHALLENGE -> Value.CHALLENGE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            CHALLENGE -> Known.CHALLENGE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is ChallengeActionAuthorization &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(type, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "ChallengeActionAuthorization{type=$type, additionalProperties=$additionalProperties}"
            }

            /**
             * An applicable fallback rule approves the authorization unless it declines,
             * challenges, or partially approves it, so this action does not change the outcome. It
             * records the rule's explanation in the rule results.
             */
            class ApproveActionAsaFallbackAuthorization
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(type, explanation, mutableMapOf())

                /**
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [ApproveActionAsaFallbackAuthorization].
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [ApproveActionAsaFallbackAuthorization]. */
                class Builder internal constructor() {

                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        approveActionAsaFallbackAuthorization: ApproveActionAsaFallbackAuthorization
                    ) = apply {
                        type = approveActionAsaFallbackAuthorization.type
                        explanation = approveActionAsaFallbackAuthorization.explanation
                        additionalProperties =
                            approveActionAsaFallbackAuthorization.additionalProperties
                                .toMutableMap()
                    }

                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [ApproveActionAsaFallbackAuthorization].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): ApproveActionAsaFallbackAuthorization =
                        ApproveActionAsaFallbackAuthorization(
                            checkRequired("type", type),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): ApproveActionAsaFallbackAuthorization = apply {
                    if (validated) {
                        return@apply
                    }

                    type().validate()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val APPROVE = of("APPROVE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        APPROVE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        APPROVE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            APPROVE -> Value.APPROVE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            APPROVE -> Known.APPROVE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is ApproveActionAsaFallbackAuthorization &&
                        type == other.type &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(type, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "ApproveActionAsaFallbackAuthorization{type=$type, explanation=$explanation, additionalProperties=$additionalProperties}"
            }

            class PartialApproveActionAsaFallbackAuthorization
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val approvedAmount: JsonField<Long>,
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("approved_amount")
                    @ExcludeMissing
                    approvedAmount: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(approvedAmount, type, explanation, mutableMapOf())

                /**
                 * The amount approved, in the smallest unit of the cardholder billing currency
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun approvedAmount(): Long = approvedAmount.getRequired("approved_amount")

                /**
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [approvedAmount].
                 *
                 * Unlike [approvedAmount], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("approved_amount")
                @ExcludeMissing
                fun _approvedAmount(): JsonField<Long> = approvedAmount

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [PartialApproveActionAsaFallbackAuthorization].
                     *
                     * The following fields are required:
                     * ```java
                     * .approvedAmount()
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [PartialApproveActionAsaFallbackAuthorization]. */
                class Builder internal constructor() {

                    private var approvedAmount: JsonField<Long>? = null
                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        partialApproveActionAsaFallbackAuthorization:
                            PartialApproveActionAsaFallbackAuthorization
                    ) = apply {
                        approvedAmount = partialApproveActionAsaFallbackAuthorization.approvedAmount
                        type = partialApproveActionAsaFallbackAuthorization.type
                        explanation = partialApproveActionAsaFallbackAuthorization.explanation
                        additionalProperties =
                            partialApproveActionAsaFallbackAuthorization.additionalProperties
                                .toMutableMap()
                    }

                    /**
                     * The amount approved, in the smallest unit of the cardholder billing currency
                     */
                    fun approvedAmount(approvedAmount: Long) =
                        approvedAmount(JsonField.of(approvedAmount))

                    /**
                     * Sets [Builder.approvedAmount] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.approvedAmount] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun approvedAmount(approvedAmount: JsonField<Long>) = apply {
                        this.approvedAmount = approvedAmount
                    }

                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of
                     * [PartialApproveActionAsaFallbackAuthorization].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .approvedAmount()
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): PartialApproveActionAsaFallbackAuthorization =
                        PartialApproveActionAsaFallbackAuthorization(
                            checkRequired("approvedAmount", approvedAmount),
                            checkRequired("type", type),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): PartialApproveActionAsaFallbackAuthorization = apply {
                    if (validated) {
                        return@apply
                    }

                    approvedAmount()
                    type().validate()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (approvedAmount.asKnown().isPresent) 1 else 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val PARTIAL_APPROVE = of("PARTIAL_APPROVE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        PARTIAL_APPROVE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        PARTIAL_APPROVE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            PARTIAL_APPROVE -> Value.PARTIAL_APPROVE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            PARTIAL_APPROVE -> Known.PARTIAL_APPROVE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is PartialApproveActionAsaFallbackAuthorization &&
                        approvedAmount == other.approvedAmount &&
                        type == other.type &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(approvedAmount, type, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "PartialApproveActionAsaFallbackAuthorization{approvedAmount=$approvedAmount, type=$type, explanation=$explanation, additionalProperties=$additionalProperties}"
            }
        }

        /** The event stream during which the rule was evaluated */
        class EventStream @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ASA_FALLBACK_AUTHORIZATION = of("ASA_FALLBACK_AUTHORIZATION")

                @JvmStatic fun of(value: String) = EventStream(JsonField.of(value))
            }

            /** An enum containing [EventStream]'s known values. */
            enum class Known {
                ASA_FALLBACK_AUTHORIZATION
            }

            /**
             * An enum containing [EventStream]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [EventStream] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ASA_FALLBACK_AUTHORIZATION,
                /**
                 * An enum member indicating that [EventStream] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ASA_FALLBACK_AUTHORIZATION -> Value.ASA_FALLBACK_AUTHORIZATION
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ASA_FALLBACK_AUTHORIZATION -> Known.ASA_FALLBACK_AUTHORIZATION
                    else -> throw LithicInvalidDataException("Unknown EventStream: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): EventStream = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EventStream && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The state of the Auth Rule */
        class AuthRuleState @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val INACTIVE = of("INACTIVE")

                @JvmStatic fun of(value: String) = AuthRuleState(JsonField.of(value))
            }

            /** An enum containing [AuthRuleState]'s known values. */
            enum class Known {
                ACTIVE,
                INACTIVE,
            }

            /**
             * An enum containing [AuthRuleState]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AuthRuleState] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACTIVE,
                INACTIVE,
                /**
                 * An enum member indicating that [AuthRuleState] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ACTIVE -> Value.ACTIVE
                    INACTIVE -> Value.INACTIVE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ACTIVE -> Known.ACTIVE
                    INACTIVE -> Known.INACTIVE
                    else -> throw LithicInvalidDataException("Unknown AuthRuleState: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): AuthRuleState = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is AuthRuleState && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AsaFallbackAuthorizationResult &&
                token == other.token &&
                actions == other.actions &&
                authRuleToken == other.authRuleToken &&
                evaluationTime == other.evaluationTime &&
                eventStream == other.eventStream &&
                eventToken == other.eventToken &&
                mode == other.mode &&
                ruleVersion == other.ruleVersion &&
                transactionToken == other.transactionToken &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                token,
                actions,
                authRuleToken,
                evaluationTime,
                eventStream,
                eventToken,
                mode,
                ruleVersion,
                transactionToken,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AsaFallbackAuthorizationResult{token=$token, actions=$actions, authRuleToken=$authRuleToken, evaluationTime=$evaluationTime, eventStream=$eventStream, eventToken=$eventToken, mode=$mode, ruleVersion=$ruleVersion, transactionToken=$transactionToken, additionalProperties=$additionalProperties}"
    }

    class Authentication3dsResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val actions: JsonField<List<Action>>,
        private val authRuleToken: JsonField<String>,
        private val evaluationTime: JsonField<OffsetDateTime>,
        private val eventStream: JsonField<EventStream>,
        private val eventToken: JsonField<String>,
        private val mode: JsonField<AuthRuleState>,
        private val ruleVersion: JsonField<Long>,
        private val transactionToken: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
            @JsonProperty("actions")
            @ExcludeMissing
            actions: JsonField<List<Action>> = JsonMissing.of(),
            @JsonProperty("auth_rule_token")
            @ExcludeMissing
            authRuleToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("evaluation_time")
            @ExcludeMissing
            evaluationTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("event_stream")
            @ExcludeMissing
            eventStream: JsonField<EventStream> = JsonMissing.of(),
            @JsonProperty("event_token")
            @ExcludeMissing
            eventToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<AuthRuleState> = JsonMissing.of(),
            @JsonProperty("rule_version")
            @ExcludeMissing
            ruleVersion: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("transaction_token")
            @ExcludeMissing
            transactionToken: JsonField<String> = JsonMissing.of(),
        ) : this(
            token,
            actions,
            authRuleToken,
            evaluationTime,
            eventStream,
            eventToken,
            mode,
            ruleVersion,
            transactionToken,
            mutableMapOf(),
        )

        /**
         * Globally unique identifier for the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * Actions returned by the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun actions(): List<Action> = actions.getRequired("actions")

        /**
         * The Auth Rule token
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun authRuleToken(): String = authRuleToken.getRequired("auth_rule_token")

        /**
         * Timestamp of the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun evaluationTime(): OffsetDateTime = evaluationTime.getRequired("evaluation_time")

        /**
         * The event stream during which the rule was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventStream(): EventStream = eventStream.getRequired("event_stream")

        /**
         * Token of the event that triggered the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventToken(): String = eventToken.getRequired("event_token")

        /**
         * The state of the Auth Rule
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun mode(): AuthRuleState = mode.getRequired("mode")

        /**
         * Version of the rule that was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun ruleVersion(): Long = ruleVersion.getRequired("rule_version")

        /**
         * The token of the transaction that triggered the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun transactionToken(): Optional<String> = transactionToken.getOptional("transaction_token")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

        /**
         * Returns the raw JSON value of [actions].
         *
         * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("actions") @ExcludeMissing fun _actions(): JsonField<List<Action>> = actions

        /**
         * Returns the raw JSON value of [authRuleToken].
         *
         * Unlike [authRuleToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auth_rule_token")
        @ExcludeMissing
        fun _authRuleToken(): JsonField<String> = authRuleToken

        /**
         * Returns the raw JSON value of [evaluationTime].
         *
         * Unlike [evaluationTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("evaluation_time")
        @ExcludeMissing
        fun _evaluationTime(): JsonField<OffsetDateTime> = evaluationTime

        /**
         * Returns the raw JSON value of [eventStream].
         *
         * Unlike [eventStream], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_stream")
        @ExcludeMissing
        fun _eventStream(): JsonField<EventStream> = eventStream

        /**
         * Returns the raw JSON value of [eventToken].
         *
         * Unlike [eventToken], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_token")
        @ExcludeMissing
        fun _eventToken(): JsonField<String> = eventToken

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<AuthRuleState> = mode

        /**
         * Returns the raw JSON value of [ruleVersion].
         *
         * Unlike [ruleVersion], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rule_version")
        @ExcludeMissing
        fun _ruleVersion(): JsonField<Long> = ruleVersion

        /**
         * Returns the raw JSON value of [transactionToken].
         *
         * Unlike [transactionToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("transaction_token")
        @ExcludeMissing
        fun _transactionToken(): JsonField<String> = transactionToken

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Authentication3dsResult].
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Authentication3dsResult]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var actions: JsonField<MutableList<Action>>? = null
            private var authRuleToken: JsonField<String>? = null
            private var evaluationTime: JsonField<OffsetDateTime>? = null
            private var eventStream: JsonField<EventStream>? = null
            private var eventToken: JsonField<String>? = null
            private var mode: JsonField<AuthRuleState>? = null
            private var ruleVersion: JsonField<Long>? = null
            private var transactionToken: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(authentication3dsResult: Authentication3dsResult) = apply {
                token = authentication3dsResult.token
                actions = authentication3dsResult.actions.map { it.toMutableList() }
                authRuleToken = authentication3dsResult.authRuleToken
                evaluationTime = authentication3dsResult.evaluationTime
                eventStream = authentication3dsResult.eventStream
                eventToken = authentication3dsResult.eventToken
                mode = authentication3dsResult.mode
                ruleVersion = authentication3dsResult.ruleVersion
                transactionToken = authentication3dsResult.transactionToken
                additionalProperties = authentication3dsResult.additionalProperties.toMutableMap()
            }

            /** Globally unique identifier for the evaluation */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply { this.token = token }

            /** Actions returned by the rule evaluation */
            fun actions(actions: List<Action>) = actions(JsonField.of(actions))

            /**
             * Sets [Builder.actions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.actions] with a well-typed `List<Action>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun actions(actions: JsonField<List<Action>>) = apply {
                this.actions = actions.map { it.toMutableList() }
            }

            /**
             * Adds a single [Action] to [actions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAction(action: Action) = apply {
                actions =
                    (actions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("actions", it).add(action)
                    }
            }

            /** The Auth Rule token */
            fun authRuleToken(authRuleToken: String) = authRuleToken(JsonField.of(authRuleToken))

            /**
             * Sets [Builder.authRuleToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authRuleToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authRuleToken(authRuleToken: JsonField<String>) = apply {
                this.authRuleToken = authRuleToken
            }

            /** Timestamp of the rule evaluation */
            fun evaluationTime(evaluationTime: OffsetDateTime) =
                evaluationTime(JsonField.of(evaluationTime))

            /**
             * Sets [Builder.evaluationTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluationTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluationTime(evaluationTime: JsonField<OffsetDateTime>) = apply {
                this.evaluationTime = evaluationTime
            }

            /** The event stream during which the rule was evaluated */
            fun eventStream(eventStream: EventStream) = eventStream(JsonField.of(eventStream))

            /**
             * Sets [Builder.eventStream] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventStream] with a well-typed [EventStream] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventStream(eventStream: JsonField<EventStream>) = apply {
                this.eventStream = eventStream
            }

            /** Token of the event that triggered the evaluation */
            fun eventToken(eventToken: String) = eventToken(JsonField.of(eventToken))

            /**
             * Sets [Builder.eventToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventToken(eventToken: JsonField<String>) = apply { this.eventToken = eventToken }

            /** The state of the Auth Rule */
            fun mode(mode: AuthRuleState) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [AuthRuleState] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mode(mode: JsonField<AuthRuleState>) = apply { this.mode = mode }

            /** Version of the rule that was evaluated */
            fun ruleVersion(ruleVersion: Long) = ruleVersion(JsonField.of(ruleVersion))

            /**
             * Sets [Builder.ruleVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ruleVersion] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ruleVersion(ruleVersion: JsonField<Long>) = apply { this.ruleVersion = ruleVersion }

            /** The token of the transaction that triggered the rule evaluation */
            fun transactionToken(transactionToken: String?) =
                transactionToken(JsonField.ofNullable(transactionToken))

            /**
             * Alias for calling [Builder.transactionToken] with `transactionToken.orElse(null)`.
             */
            fun transactionToken(transactionToken: Optional<String>) =
                transactionToken(transactionToken.getOrNull())

            /**
             * Sets [Builder.transactionToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transactionToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transactionToken(transactionToken: JsonField<String>) = apply {
                this.transactionToken = transactionToken
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Authentication3dsResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Authentication3dsResult =
                Authentication3dsResult(
                    checkRequired("token", token),
                    checkRequired("actions", actions).map { it.toImmutable() },
                    checkRequired("authRuleToken", authRuleToken),
                    checkRequired("evaluationTime", evaluationTime),
                    checkRequired("eventStream", eventStream),
                    checkRequired("eventToken", eventToken),
                    checkRequired("mode", mode),
                    checkRequired("ruleVersion", ruleVersion),
                    checkRequired("transactionToken", transactionToken),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LithicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Authentication3dsResult = apply {
            if (validated) {
                return@apply
            }

            token()
            actions().forEach { it.validate() }
            authRuleToken()
            evaluationTime()
            eventStream().validate()
            eventToken()
            mode().validate()
            ruleVersion()
            transactionToken()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LithicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (token.asKnown().isPresent) 1 else 0) +
                (actions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (authRuleToken.asKnown().isPresent) 1 else 0) +
                (if (evaluationTime.asKnown().isPresent) 1 else 0) +
                (eventStream.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventToken.asKnown().isPresent) 1 else 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (if (ruleVersion.asKnown().isPresent) 1 else 0) +
                (if (transactionToken.asKnown().isPresent) 1 else 0)

        class Action
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val type: JsonField<Authentication3dsAction>,
            private val explanation: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("type")
                @ExcludeMissing
                type: JsonField<Authentication3dsAction> = JsonMissing.of(),
                @JsonProperty("explanation")
                @ExcludeMissing
                explanation: JsonField<String> = JsonMissing.of(),
            ) : this(type, explanation, mutableMapOf())

            /**
             * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun type(): Authentication3dsAction = type.getRequired("type")

            /**
             * Optional explanation for why this action was taken
             *
             * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun explanation(): Optional<String> = explanation.getOptional("explanation")

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type")
            @ExcludeMissing
            fun _type(): JsonField<Authentication3dsAction> = type

            /**
             * Returns the raw JSON value of [explanation].
             *
             * Unlike [explanation], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("explanation")
            @ExcludeMissing
            fun _explanation(): JsonField<String> = explanation

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Action].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Action]. */
            class Builder internal constructor() {

                private var type: JsonField<Authentication3dsAction>? = null
                private var explanation: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(action: Action) = apply {
                    type = action.type
                    explanation = action.explanation
                    additionalProperties = action.additionalProperties.toMutableMap()
                }

                fun type(type: Authentication3dsAction) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed
                 * [Authentication3dsAction] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun type(type: JsonField<Authentication3dsAction>) = apply { this.type = type }

                /** Optional explanation for why this action was taken */
                fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                /**
                 * Sets [Builder.explanation] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.explanation] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun explanation(explanation: JsonField<String>) = apply {
                    this.explanation = explanation
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Action].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Action =
                    Action(
                        checkRequired("type", type),
                        explanation,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Action = apply {
                if (validated) {
                    return@apply
                }

                type().validate()
                explanation()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (type.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (explanation.asKnown().isPresent) 1 else 0)

            class Authentication3dsAction
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val DECLINE = of("DECLINE")

                    @JvmField val CHALLENGE = of("CHALLENGE")

                    @JvmStatic fun of(value: String) = Authentication3dsAction(JsonField.of(value))
                }

                /** An enum containing [Authentication3dsAction]'s known values. */
                enum class Known {
                    DECLINE,
                    CHALLENGE,
                }

                /**
                 * An enum containing [Authentication3dsAction]'s known values, as well as an
                 * [_UNKNOWN] member.
                 *
                 * An instance of [Authentication3dsAction] can contain an unknown value in a couple
                 * of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    DECLINE,
                    CHALLENGE,
                    /**
                     * An enum member indicating that [Authentication3dsAction] was instantiated
                     * with an unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        DECLINE -> Value.DECLINE
                        CHALLENGE -> Value.CHALLENGE
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws LithicInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        DECLINE -> Known.DECLINE
                        CHALLENGE -> Known.CHALLENGE
                        else ->
                            throw LithicInvalidDataException(
                                "Unknown Authentication3dsAction: $value"
                            )
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws LithicInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        LithicInvalidDataException("Value is not a String")
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Authentication3dsAction = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Authentication3dsAction && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Action &&
                    type == other.type &&
                    explanation == other.explanation &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(type, explanation, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Action{type=$type, explanation=$explanation, additionalProperties=$additionalProperties}"
        }

        /** The event stream during which the rule was evaluated */
        class EventStream @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val THREE_DS_AUTHENTICATION = of("THREE_DS_AUTHENTICATION")

                @JvmStatic fun of(value: String) = EventStream(JsonField.of(value))
            }

            /** An enum containing [EventStream]'s known values. */
            enum class Known {
                THREE_DS_AUTHENTICATION
            }

            /**
             * An enum containing [EventStream]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [EventStream] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                THREE_DS_AUTHENTICATION,
                /**
                 * An enum member indicating that [EventStream] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    THREE_DS_AUTHENTICATION -> Value.THREE_DS_AUTHENTICATION
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    THREE_DS_AUTHENTICATION -> Known.THREE_DS_AUTHENTICATION
                    else -> throw LithicInvalidDataException("Unknown EventStream: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): EventStream = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EventStream && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The state of the Auth Rule */
        class AuthRuleState @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val INACTIVE = of("INACTIVE")

                @JvmStatic fun of(value: String) = AuthRuleState(JsonField.of(value))
            }

            /** An enum containing [AuthRuleState]'s known values. */
            enum class Known {
                ACTIVE,
                INACTIVE,
            }

            /**
             * An enum containing [AuthRuleState]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AuthRuleState] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACTIVE,
                INACTIVE,
                /**
                 * An enum member indicating that [AuthRuleState] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ACTIVE -> Value.ACTIVE
                    INACTIVE -> Value.INACTIVE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ACTIVE -> Known.ACTIVE
                    INACTIVE -> Known.INACTIVE
                    else -> throw LithicInvalidDataException("Unknown AuthRuleState: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): AuthRuleState = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is AuthRuleState && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Authentication3dsResult &&
                token == other.token &&
                actions == other.actions &&
                authRuleToken == other.authRuleToken &&
                evaluationTime == other.evaluationTime &&
                eventStream == other.eventStream &&
                eventToken == other.eventToken &&
                mode == other.mode &&
                ruleVersion == other.ruleVersion &&
                transactionToken == other.transactionToken &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                token,
                actions,
                authRuleToken,
                evaluationTime,
                eventStream,
                eventToken,
                mode,
                ruleVersion,
                transactionToken,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Authentication3dsResult{token=$token, actions=$actions, authRuleToken=$authRuleToken, evaluationTime=$evaluationTime, eventStream=$eventStream, eventToken=$eventToken, mode=$mode, ruleVersion=$ruleVersion, transactionToken=$transactionToken, additionalProperties=$additionalProperties}"
    }

    class TokenizationResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val actions: JsonField<List<Action>>,
        private val authRuleToken: JsonField<String>,
        private val evaluationTime: JsonField<OffsetDateTime>,
        private val eventStream: JsonField<EventStream>,
        private val eventToken: JsonField<String>,
        private val mode: JsonField<AuthRuleState>,
        private val ruleVersion: JsonField<Long>,
        private val transactionToken: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
            @JsonProperty("actions")
            @ExcludeMissing
            actions: JsonField<List<Action>> = JsonMissing.of(),
            @JsonProperty("auth_rule_token")
            @ExcludeMissing
            authRuleToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("evaluation_time")
            @ExcludeMissing
            evaluationTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("event_stream")
            @ExcludeMissing
            eventStream: JsonField<EventStream> = JsonMissing.of(),
            @JsonProperty("event_token")
            @ExcludeMissing
            eventToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<AuthRuleState> = JsonMissing.of(),
            @JsonProperty("rule_version")
            @ExcludeMissing
            ruleVersion: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("transaction_token")
            @ExcludeMissing
            transactionToken: JsonField<String> = JsonMissing.of(),
        ) : this(
            token,
            actions,
            authRuleToken,
            evaluationTime,
            eventStream,
            eventToken,
            mode,
            ruleVersion,
            transactionToken,
            mutableMapOf(),
        )

        /**
         * Globally unique identifier for the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * Actions returned by the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun actions(): List<Action> = actions.getRequired("actions")

        /**
         * The Auth Rule token
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun authRuleToken(): String = authRuleToken.getRequired("auth_rule_token")

        /**
         * Timestamp of the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun evaluationTime(): OffsetDateTime = evaluationTime.getRequired("evaluation_time")

        /**
         * The event stream during which the rule was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventStream(): EventStream = eventStream.getRequired("event_stream")

        /**
         * Token of the event that triggered the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventToken(): String = eventToken.getRequired("event_token")

        /**
         * The state of the Auth Rule
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun mode(): AuthRuleState = mode.getRequired("mode")

        /**
         * Version of the rule that was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun ruleVersion(): Long = ruleVersion.getRequired("rule_version")

        /**
         * The token of the transaction that triggered the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun transactionToken(): Optional<String> = transactionToken.getOptional("transaction_token")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

        /**
         * Returns the raw JSON value of [actions].
         *
         * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("actions") @ExcludeMissing fun _actions(): JsonField<List<Action>> = actions

        /**
         * Returns the raw JSON value of [authRuleToken].
         *
         * Unlike [authRuleToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auth_rule_token")
        @ExcludeMissing
        fun _authRuleToken(): JsonField<String> = authRuleToken

        /**
         * Returns the raw JSON value of [evaluationTime].
         *
         * Unlike [evaluationTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("evaluation_time")
        @ExcludeMissing
        fun _evaluationTime(): JsonField<OffsetDateTime> = evaluationTime

        /**
         * Returns the raw JSON value of [eventStream].
         *
         * Unlike [eventStream], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_stream")
        @ExcludeMissing
        fun _eventStream(): JsonField<EventStream> = eventStream

        /**
         * Returns the raw JSON value of [eventToken].
         *
         * Unlike [eventToken], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_token")
        @ExcludeMissing
        fun _eventToken(): JsonField<String> = eventToken

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<AuthRuleState> = mode

        /**
         * Returns the raw JSON value of [ruleVersion].
         *
         * Unlike [ruleVersion], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rule_version")
        @ExcludeMissing
        fun _ruleVersion(): JsonField<Long> = ruleVersion

        /**
         * Returns the raw JSON value of [transactionToken].
         *
         * Unlike [transactionToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("transaction_token")
        @ExcludeMissing
        fun _transactionToken(): JsonField<String> = transactionToken

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [TokenizationResult].
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [TokenizationResult]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var actions: JsonField<MutableList<Action>>? = null
            private var authRuleToken: JsonField<String>? = null
            private var evaluationTime: JsonField<OffsetDateTime>? = null
            private var eventStream: JsonField<EventStream>? = null
            private var eventToken: JsonField<String>? = null
            private var mode: JsonField<AuthRuleState>? = null
            private var ruleVersion: JsonField<Long>? = null
            private var transactionToken: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(tokenizationResult: TokenizationResult) = apply {
                token = tokenizationResult.token
                actions = tokenizationResult.actions.map { it.toMutableList() }
                authRuleToken = tokenizationResult.authRuleToken
                evaluationTime = tokenizationResult.evaluationTime
                eventStream = tokenizationResult.eventStream
                eventToken = tokenizationResult.eventToken
                mode = tokenizationResult.mode
                ruleVersion = tokenizationResult.ruleVersion
                transactionToken = tokenizationResult.transactionToken
                additionalProperties = tokenizationResult.additionalProperties.toMutableMap()
            }

            /** Globally unique identifier for the evaluation */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply { this.token = token }

            /** Actions returned by the rule evaluation */
            fun actions(actions: List<Action>) = actions(JsonField.of(actions))

            /**
             * Sets [Builder.actions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.actions] with a well-typed `List<Action>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun actions(actions: JsonField<List<Action>>) = apply {
                this.actions = actions.map { it.toMutableList() }
            }

            /**
             * Adds a single [Action] to [actions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAction(action: Action) = apply {
                actions =
                    (actions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("actions", it).add(action)
                    }
            }

            /**
             * Alias for calling [addAction] with
             * `Action.ofDeclineActionTokenization(declineActionTokenization)`.
             */
            fun addAction(declineActionTokenization: Action.DeclineActionTokenization) =
                addAction(Action.ofDeclineActionTokenization(declineActionTokenization))

            /** Alias for calling [addAction] with `Action.ofRequireTfa(requireTfa)`. */
            fun addAction(requireTfa: Action.RequireTfaAction) =
                addAction(Action.ofRequireTfa(requireTfa))

            /** The Auth Rule token */
            fun authRuleToken(authRuleToken: String) = authRuleToken(JsonField.of(authRuleToken))

            /**
             * Sets [Builder.authRuleToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authRuleToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authRuleToken(authRuleToken: JsonField<String>) = apply {
                this.authRuleToken = authRuleToken
            }

            /** Timestamp of the rule evaluation */
            fun evaluationTime(evaluationTime: OffsetDateTime) =
                evaluationTime(JsonField.of(evaluationTime))

            /**
             * Sets [Builder.evaluationTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluationTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluationTime(evaluationTime: JsonField<OffsetDateTime>) = apply {
                this.evaluationTime = evaluationTime
            }

            /** The event stream during which the rule was evaluated */
            fun eventStream(eventStream: EventStream) = eventStream(JsonField.of(eventStream))

            /**
             * Sets [Builder.eventStream] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventStream] with a well-typed [EventStream] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventStream(eventStream: JsonField<EventStream>) = apply {
                this.eventStream = eventStream
            }

            /** Token of the event that triggered the evaluation */
            fun eventToken(eventToken: String) = eventToken(JsonField.of(eventToken))

            /**
             * Sets [Builder.eventToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventToken(eventToken: JsonField<String>) = apply { this.eventToken = eventToken }

            /** The state of the Auth Rule */
            fun mode(mode: AuthRuleState) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [AuthRuleState] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mode(mode: JsonField<AuthRuleState>) = apply { this.mode = mode }

            /** Version of the rule that was evaluated */
            fun ruleVersion(ruleVersion: Long) = ruleVersion(JsonField.of(ruleVersion))

            /**
             * Sets [Builder.ruleVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ruleVersion] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ruleVersion(ruleVersion: JsonField<Long>) = apply { this.ruleVersion = ruleVersion }

            /** The token of the transaction that triggered the rule evaluation */
            fun transactionToken(transactionToken: String?) =
                transactionToken(JsonField.ofNullable(transactionToken))

            /**
             * Alias for calling [Builder.transactionToken] with `transactionToken.orElse(null)`.
             */
            fun transactionToken(transactionToken: Optional<String>) =
                transactionToken(transactionToken.getOrNull())

            /**
             * Sets [Builder.transactionToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transactionToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transactionToken(transactionToken: JsonField<String>) = apply {
                this.transactionToken = transactionToken
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [TokenizationResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): TokenizationResult =
                TokenizationResult(
                    checkRequired("token", token),
                    checkRequired("actions", actions).map { it.toImmutable() },
                    checkRequired("authRuleToken", authRuleToken),
                    checkRequired("evaluationTime", evaluationTime),
                    checkRequired("eventStream", eventStream),
                    checkRequired("eventToken", eventToken),
                    checkRequired("mode", mode),
                    checkRequired("ruleVersion", ruleVersion),
                    checkRequired("transactionToken", transactionToken),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LithicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): TokenizationResult = apply {
            if (validated) {
                return@apply
            }

            token()
            actions().forEach { it.validate() }
            authRuleToken()
            evaluationTime()
            eventStream().validate()
            eventToken()
            mode().validate()
            ruleVersion()
            transactionToken()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LithicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (token.asKnown().isPresent) 1 else 0) +
                (actions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (authRuleToken.asKnown().isPresent) 1 else 0) +
                (if (evaluationTime.asKnown().isPresent) 1 else 0) +
                (eventStream.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventToken.asKnown().isPresent) 1 else 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (if (ruleVersion.asKnown().isPresent) 1 else 0) +
                (if (transactionToken.asKnown().isPresent) 1 else 0)

        @JsonDeserialize(using = Action.Deserializer::class)
        @JsonSerialize(using = Action.Serializer::class)
        class Action
        private constructor(
            private val declineActionTokenization: DeclineActionTokenization? = null,
            private val requireTfa: RequireTfaAction? = null,
            private val _json: JsonValue? = null,
        ) {

            fun declineActionTokenization(): Optional<DeclineActionTokenization> =
                Optional.ofNullable(declineActionTokenization)

            fun requireTfa(): Optional<RequireTfaAction> = Optional.ofNullable(requireTfa)

            fun isDeclineActionTokenization(): Boolean = declineActionTokenization != null

            fun isRequireTfa(): Boolean = requireTfa != null

            fun asDeclineActionTokenization(): DeclineActionTokenization =
                declineActionTokenization.getOrThrow("declineActionTokenization")

            fun asRequireTfa(): RequireTfaAction = requireTfa.getOrThrow("requireTfa")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.lithic.api.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = action.accept(new Action.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitDeclineActionTokenization(DeclineActionTokenization declineActionTokenization) {
             *         return Optional.of(declineActionTokenization.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LithicInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    declineActionTokenization != null ->
                        visitor.visitDeclineActionTokenization(declineActionTokenization)
                    requireTfa != null -> visitor.visitRequireTfa(requireTfa)
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Action = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitDeclineActionTokenization(
                            declineActionTokenization: DeclineActionTokenization
                        ) {
                            declineActionTokenization.validate()
                        }

                        override fun visitRequireTfa(requireTfa: RequireTfaAction) {
                            requireTfa.validate()
                        }
                    }
                )
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                accept(
                    object : Visitor<Int> {
                        override fun visitDeclineActionTokenization(
                            declineActionTokenization: DeclineActionTokenization
                        ) = declineActionTokenization.validity()

                        override fun visitRequireTfa(requireTfa: RequireTfaAction) =
                            requireTfa.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Action &&
                    declineActionTokenization == other.declineActionTokenization &&
                    requireTfa == other.requireTfa
            }

            override fun hashCode(): Int = Objects.hash(declineActionTokenization, requireTfa)

            override fun toString(): String =
                when {
                    declineActionTokenization != null ->
                        "Action{declineActionTokenization=$declineActionTokenization}"
                    requireTfa != null -> "Action{requireTfa=$requireTfa}"
                    _json != null -> "Action{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Action")
                }

            companion object {

                @JvmStatic
                fun ofDeclineActionTokenization(
                    declineActionTokenization: DeclineActionTokenization
                ) = Action(declineActionTokenization = declineActionTokenization)

                @JvmStatic
                fun ofRequireTfa(requireTfa: RequireTfaAction) = Action(requireTfa = requireTfa)
            }

            /**
             * An interface that defines how to map each variant of [Action] to a value of type [T].
             */
            interface Visitor<out T> {

                fun visitDeclineActionTokenization(
                    declineActionTokenization: DeclineActionTokenization
                ): T

                fun visitRequireTfa(requireTfa: RequireTfaAction): T

                /**
                 * Maps an unknown variant of [Action] to a value of type [T].
                 *
                 * An instance of [Action] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * @throws LithicInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LithicInvalidDataException("Unknown Action: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Action>(Action::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Action {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<DeclineActionTokenization>())
                                    ?.let { Action(declineActionTokenization = it, _json = json) },
                                tryDeserialize(node, jacksonTypeRef<RequireTfaAction>())?.let {
                                    Action(requireTfa = it, _json = json)
                                },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Action(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Action>(Action::class) {

                override fun serialize(
                    value: Action,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.declineActionTokenization != null ->
                            generator.writeObject(value.declineActionTokenization)
                        value.requireTfa != null -> generator.writeObject(value.requireTfa)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Action")
                    }
                }
            }

            class DeclineActionTokenization
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val reason: JsonField<Reason>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("reason")
                    @ExcludeMissing
                    reason: JsonField<Reason> = JsonMissing.of(),
                ) : this(type, explanation, reason, mutableMapOf())

                /**
                 * Decline the tokenization request
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Reason code for declining the tokenization request
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun reason(): Optional<Reason> = reason.getOptional("reason")

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                /**
                 * Returns the raw JSON value of [reason].
                 *
                 * Unlike [reason], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<Reason> = reason

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [DeclineActionTokenization].
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [DeclineActionTokenization]. */
                class Builder internal constructor() {

                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var reason: JsonField<Reason> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(declineActionTokenization: DeclineActionTokenization) =
                        apply {
                            type = declineActionTokenization.type
                            explanation = declineActionTokenization.explanation
                            reason = declineActionTokenization.reason
                            additionalProperties =
                                declineActionTokenization.additionalProperties.toMutableMap()
                        }

                    /** Decline the tokenization request */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    /** Reason code for declining the tokenization request */
                    fun reason(reason: Reason) = reason(JsonField.of(reason))

                    /**
                     * Sets [Builder.reason] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.reason] with a well-typed [Reason] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun reason(reason: JsonField<Reason>) = apply { this.reason = reason }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [DeclineActionTokenization].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): DeclineActionTokenization =
                        DeclineActionTokenization(
                            checkRequired("type", type),
                            explanation,
                            reason,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): DeclineActionTokenization = apply {
                    if (validated) {
                        return@apply
                    }

                    type().validate()
                    explanation()
                    reason().ifPresent { it.validate() }
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0) +
                        (reason.asKnown().getOrNull()?.validity() ?: 0)

                /** Decline the tokenization request */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val DECLINE = of("DECLINE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        DECLINE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        DECLINE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            DECLINE -> Value.DECLINE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            DECLINE -> Known.DECLINE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /** Reason code for declining the tokenization request */
                class Reason
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val ACCOUNT_SCORE_1 = of("ACCOUNT_SCORE_1")

                        @JvmField val DEVICE_SCORE_1 = of("DEVICE_SCORE_1")

                        @JvmField
                        val ALL_WALLET_DECLINE_REASONS_PRESENT =
                            of("ALL_WALLET_DECLINE_REASONS_PRESENT")

                        @JvmField
                        val WALLET_RECOMMENDED_DECISION_RED = of("WALLET_RECOMMENDED_DECISION_RED")

                        @JvmField val CVC_MISMATCH = of("CVC_MISMATCH")

                        @JvmField val CARD_EXPIRY_MONTH_MISMATCH = of("CARD_EXPIRY_MONTH_MISMATCH")

                        @JvmField val CARD_EXPIRY_YEAR_MISMATCH = of("CARD_EXPIRY_YEAR_MISMATCH")

                        @JvmField val CARD_INVALID_STATE = of("CARD_INVALID_STATE")

                        @JvmField val CUSTOMER_RED_PATH = of("CUSTOMER_RED_PATH")

                        @JvmField val INVALID_CUSTOMER_RESPONSE = of("INVALID_CUSTOMER_RESPONSE")

                        @JvmField val NETWORK_FAILURE = of("NETWORK_FAILURE")

                        @JvmField val GENERIC_DECLINE = of("GENERIC_DECLINE")

                        @JvmField val DIGITAL_CARD_ART_REQUIRED = of("DIGITAL_CARD_ART_REQUIRED")

                        @JvmStatic fun of(value: String) = Reason(JsonField.of(value))
                    }

                    /** An enum containing [Reason]'s known values. */
                    enum class Known {
                        ACCOUNT_SCORE_1,
                        DEVICE_SCORE_1,
                        ALL_WALLET_DECLINE_REASONS_PRESENT,
                        WALLET_RECOMMENDED_DECISION_RED,
                        CVC_MISMATCH,
                        CARD_EXPIRY_MONTH_MISMATCH,
                        CARD_EXPIRY_YEAR_MISMATCH,
                        CARD_INVALID_STATE,
                        CUSTOMER_RED_PATH,
                        INVALID_CUSTOMER_RESPONSE,
                        NETWORK_FAILURE,
                        GENERIC_DECLINE,
                        DIGITAL_CARD_ART_REQUIRED,
                    }

                    /**
                     * An enum containing [Reason]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Reason] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        ACCOUNT_SCORE_1,
                        DEVICE_SCORE_1,
                        ALL_WALLET_DECLINE_REASONS_PRESENT,
                        WALLET_RECOMMENDED_DECISION_RED,
                        CVC_MISMATCH,
                        CARD_EXPIRY_MONTH_MISMATCH,
                        CARD_EXPIRY_YEAR_MISMATCH,
                        CARD_INVALID_STATE,
                        CUSTOMER_RED_PATH,
                        INVALID_CUSTOMER_RESPONSE,
                        NETWORK_FAILURE,
                        GENERIC_DECLINE,
                        DIGITAL_CARD_ART_REQUIRED,
                        /**
                         * An enum member indicating that [Reason] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            ACCOUNT_SCORE_1 -> Value.ACCOUNT_SCORE_1
                            DEVICE_SCORE_1 -> Value.DEVICE_SCORE_1
                            ALL_WALLET_DECLINE_REASONS_PRESENT ->
                                Value.ALL_WALLET_DECLINE_REASONS_PRESENT
                            WALLET_RECOMMENDED_DECISION_RED -> Value.WALLET_RECOMMENDED_DECISION_RED
                            CVC_MISMATCH -> Value.CVC_MISMATCH
                            CARD_EXPIRY_MONTH_MISMATCH -> Value.CARD_EXPIRY_MONTH_MISMATCH
                            CARD_EXPIRY_YEAR_MISMATCH -> Value.CARD_EXPIRY_YEAR_MISMATCH
                            CARD_INVALID_STATE -> Value.CARD_INVALID_STATE
                            CUSTOMER_RED_PATH -> Value.CUSTOMER_RED_PATH
                            INVALID_CUSTOMER_RESPONSE -> Value.INVALID_CUSTOMER_RESPONSE
                            NETWORK_FAILURE -> Value.NETWORK_FAILURE
                            GENERIC_DECLINE -> Value.GENERIC_DECLINE
                            DIGITAL_CARD_ART_REQUIRED -> Value.DIGITAL_CARD_ART_REQUIRED
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            ACCOUNT_SCORE_1 -> Known.ACCOUNT_SCORE_1
                            DEVICE_SCORE_1 -> Known.DEVICE_SCORE_1
                            ALL_WALLET_DECLINE_REASONS_PRESENT ->
                                Known.ALL_WALLET_DECLINE_REASONS_PRESENT
                            WALLET_RECOMMENDED_DECISION_RED -> Known.WALLET_RECOMMENDED_DECISION_RED
                            CVC_MISMATCH -> Known.CVC_MISMATCH
                            CARD_EXPIRY_MONTH_MISMATCH -> Known.CARD_EXPIRY_MONTH_MISMATCH
                            CARD_EXPIRY_YEAR_MISMATCH -> Known.CARD_EXPIRY_YEAR_MISMATCH
                            CARD_INVALID_STATE -> Known.CARD_INVALID_STATE
                            CUSTOMER_RED_PATH -> Known.CUSTOMER_RED_PATH
                            INVALID_CUSTOMER_RESPONSE -> Known.INVALID_CUSTOMER_RESPONSE
                            NETWORK_FAILURE -> Known.NETWORK_FAILURE
                            GENERIC_DECLINE -> Known.GENERIC_DECLINE
                            DIGITAL_CARD_ART_REQUIRED -> Known.DIGITAL_CARD_ART_REQUIRED
                            else -> throw LithicInvalidDataException("Unknown Reason: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Reason = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Reason && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is DeclineActionTokenization &&
                        type == other.type &&
                        explanation == other.explanation &&
                        reason == other.reason &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(type, explanation, reason, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "DeclineActionTokenization{type=$type, explanation=$explanation, reason=$reason, additionalProperties=$additionalProperties}"
            }

            class RequireTfaAction
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val reason: JsonField<Reason>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("reason")
                    @ExcludeMissing
                    reason: JsonField<Reason> = JsonMissing.of(),
                ) : this(type, explanation, reason, mutableMapOf())

                /**
                 * Require two-factor authentication for the tokenization request
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Reason code for requiring two-factor authentication
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun reason(): Optional<Reason> = reason.getOptional("reason")

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                /**
                 * Returns the raw JSON value of [reason].
                 *
                 * Unlike [reason], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<Reason> = reason

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [RequireTfaAction].
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [RequireTfaAction]. */
                class Builder internal constructor() {

                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var reason: JsonField<Reason> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(requireTfaAction: RequireTfaAction) = apply {
                        type = requireTfaAction.type
                        explanation = requireTfaAction.explanation
                        reason = requireTfaAction.reason
                        additionalProperties = requireTfaAction.additionalProperties.toMutableMap()
                    }

                    /** Require two-factor authentication for the tokenization request */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    /** Reason code for requiring two-factor authentication */
                    fun reason(reason: Reason) = reason(JsonField.of(reason))

                    /**
                     * Sets [Builder.reason] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.reason] with a well-typed [Reason] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun reason(reason: JsonField<Reason>) = apply { this.reason = reason }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [RequireTfaAction].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): RequireTfaAction =
                        RequireTfaAction(
                            checkRequired("type", type),
                            explanation,
                            reason,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): RequireTfaAction = apply {
                    if (validated) {
                        return@apply
                    }

                    type().validate()
                    explanation()
                    reason().ifPresent { it.validate() }
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0) +
                        (reason.asKnown().getOrNull()?.validity() ?: 0)

                /** Require two-factor authentication for the tokenization request */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val REQUIRE_TFA = of("REQUIRE_TFA")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        REQUIRE_TFA
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        REQUIRE_TFA,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            REQUIRE_TFA -> Value.REQUIRE_TFA
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            REQUIRE_TFA -> Known.REQUIRE_TFA
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /** Reason code for requiring two-factor authentication */
                class Reason
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val WALLET_RECOMMENDED_TFA = of("WALLET_RECOMMENDED_TFA")

                        @JvmField val SUSPICIOUS_ACTIVITY = of("SUSPICIOUS_ACTIVITY")

                        @JvmField val DEVICE_RECENTLY_LOST = of("DEVICE_RECENTLY_LOST")

                        @JvmField val TOO_MANY_RECENT_ATTEMPTS = of("TOO_MANY_RECENT_ATTEMPTS")

                        @JvmField val TOO_MANY_RECENT_TOKENS = of("TOO_MANY_RECENT_TOKENS")

                        @JvmField
                        val TOO_MANY_DIFFERENT_CARDHOLDERS = of("TOO_MANY_DIFFERENT_CARDHOLDERS")

                        @JvmField val OUTSIDE_HOME_TERRITORY = of("OUTSIDE_HOME_TERRITORY")

                        @JvmField val HAS_SUSPENDED_TOKENS = of("HAS_SUSPENDED_TOKENS")

                        @JvmField val HIGH_RISK = of("HIGH_RISK")

                        @JvmField val ACCOUNT_SCORE_LOW = of("ACCOUNT_SCORE_LOW")

                        @JvmField val DEVICE_SCORE_LOW = of("DEVICE_SCORE_LOW")

                        @JvmField val CARD_STATE_TFA = of("CARD_STATE_TFA")

                        @JvmField val HARDCODED_TFA = of("HARDCODED_TFA")

                        @JvmField val CUSTOMER_RULE_TFA = of("CUSTOMER_RULE_TFA")

                        @JvmField val DEVICE_HOST_CARD_EMULATION = of("DEVICE_HOST_CARD_EMULATION")

                        @JvmStatic fun of(value: String) = Reason(JsonField.of(value))
                    }

                    /** An enum containing [Reason]'s known values. */
                    enum class Known {
                        WALLET_RECOMMENDED_TFA,
                        SUSPICIOUS_ACTIVITY,
                        DEVICE_RECENTLY_LOST,
                        TOO_MANY_RECENT_ATTEMPTS,
                        TOO_MANY_RECENT_TOKENS,
                        TOO_MANY_DIFFERENT_CARDHOLDERS,
                        OUTSIDE_HOME_TERRITORY,
                        HAS_SUSPENDED_TOKENS,
                        HIGH_RISK,
                        ACCOUNT_SCORE_LOW,
                        DEVICE_SCORE_LOW,
                        CARD_STATE_TFA,
                        HARDCODED_TFA,
                        CUSTOMER_RULE_TFA,
                        DEVICE_HOST_CARD_EMULATION,
                    }

                    /**
                     * An enum containing [Reason]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Reason] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        WALLET_RECOMMENDED_TFA,
                        SUSPICIOUS_ACTIVITY,
                        DEVICE_RECENTLY_LOST,
                        TOO_MANY_RECENT_ATTEMPTS,
                        TOO_MANY_RECENT_TOKENS,
                        TOO_MANY_DIFFERENT_CARDHOLDERS,
                        OUTSIDE_HOME_TERRITORY,
                        HAS_SUSPENDED_TOKENS,
                        HIGH_RISK,
                        ACCOUNT_SCORE_LOW,
                        DEVICE_SCORE_LOW,
                        CARD_STATE_TFA,
                        HARDCODED_TFA,
                        CUSTOMER_RULE_TFA,
                        DEVICE_HOST_CARD_EMULATION,
                        /**
                         * An enum member indicating that [Reason] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            WALLET_RECOMMENDED_TFA -> Value.WALLET_RECOMMENDED_TFA
                            SUSPICIOUS_ACTIVITY -> Value.SUSPICIOUS_ACTIVITY
                            DEVICE_RECENTLY_LOST -> Value.DEVICE_RECENTLY_LOST
                            TOO_MANY_RECENT_ATTEMPTS -> Value.TOO_MANY_RECENT_ATTEMPTS
                            TOO_MANY_RECENT_TOKENS -> Value.TOO_MANY_RECENT_TOKENS
                            TOO_MANY_DIFFERENT_CARDHOLDERS -> Value.TOO_MANY_DIFFERENT_CARDHOLDERS
                            OUTSIDE_HOME_TERRITORY -> Value.OUTSIDE_HOME_TERRITORY
                            HAS_SUSPENDED_TOKENS -> Value.HAS_SUSPENDED_TOKENS
                            HIGH_RISK -> Value.HIGH_RISK
                            ACCOUNT_SCORE_LOW -> Value.ACCOUNT_SCORE_LOW
                            DEVICE_SCORE_LOW -> Value.DEVICE_SCORE_LOW
                            CARD_STATE_TFA -> Value.CARD_STATE_TFA
                            HARDCODED_TFA -> Value.HARDCODED_TFA
                            CUSTOMER_RULE_TFA -> Value.CUSTOMER_RULE_TFA
                            DEVICE_HOST_CARD_EMULATION -> Value.DEVICE_HOST_CARD_EMULATION
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            WALLET_RECOMMENDED_TFA -> Known.WALLET_RECOMMENDED_TFA
                            SUSPICIOUS_ACTIVITY -> Known.SUSPICIOUS_ACTIVITY
                            DEVICE_RECENTLY_LOST -> Known.DEVICE_RECENTLY_LOST
                            TOO_MANY_RECENT_ATTEMPTS -> Known.TOO_MANY_RECENT_ATTEMPTS
                            TOO_MANY_RECENT_TOKENS -> Known.TOO_MANY_RECENT_TOKENS
                            TOO_MANY_DIFFERENT_CARDHOLDERS -> Known.TOO_MANY_DIFFERENT_CARDHOLDERS
                            OUTSIDE_HOME_TERRITORY -> Known.OUTSIDE_HOME_TERRITORY
                            HAS_SUSPENDED_TOKENS -> Known.HAS_SUSPENDED_TOKENS
                            HIGH_RISK -> Known.HIGH_RISK
                            ACCOUNT_SCORE_LOW -> Known.ACCOUNT_SCORE_LOW
                            DEVICE_SCORE_LOW -> Known.DEVICE_SCORE_LOW
                            CARD_STATE_TFA -> Known.CARD_STATE_TFA
                            HARDCODED_TFA -> Known.HARDCODED_TFA
                            CUSTOMER_RULE_TFA -> Known.CUSTOMER_RULE_TFA
                            DEVICE_HOST_CARD_EMULATION -> Known.DEVICE_HOST_CARD_EMULATION
                            else -> throw LithicInvalidDataException("Unknown Reason: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Reason = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Reason && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is RequireTfaAction &&
                        type == other.type &&
                        explanation == other.explanation &&
                        reason == other.reason &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(type, explanation, reason, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "RequireTfaAction{type=$type, explanation=$explanation, reason=$reason, additionalProperties=$additionalProperties}"
            }
        }

        /** The event stream during which the rule was evaluated */
        class EventStream @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val TOKENIZATION = of("TOKENIZATION")

                @JvmStatic fun of(value: String) = EventStream(JsonField.of(value))
            }

            /** An enum containing [EventStream]'s known values. */
            enum class Known {
                TOKENIZATION
            }

            /**
             * An enum containing [EventStream]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [EventStream] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                TOKENIZATION,
                /**
                 * An enum member indicating that [EventStream] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    TOKENIZATION -> Value.TOKENIZATION
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    TOKENIZATION -> Known.TOKENIZATION
                    else -> throw LithicInvalidDataException("Unknown EventStream: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): EventStream = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EventStream && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The state of the Auth Rule */
        class AuthRuleState @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val INACTIVE = of("INACTIVE")

                @JvmStatic fun of(value: String) = AuthRuleState(JsonField.of(value))
            }

            /** An enum containing [AuthRuleState]'s known values. */
            enum class Known {
                ACTIVE,
                INACTIVE,
            }

            /**
             * An enum containing [AuthRuleState]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AuthRuleState] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACTIVE,
                INACTIVE,
                /**
                 * An enum member indicating that [AuthRuleState] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ACTIVE -> Value.ACTIVE
                    INACTIVE -> Value.INACTIVE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ACTIVE -> Known.ACTIVE
                    INACTIVE -> Known.INACTIVE
                    else -> throw LithicInvalidDataException("Unknown AuthRuleState: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): AuthRuleState = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is AuthRuleState && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TokenizationResult &&
                token == other.token &&
                actions == other.actions &&
                authRuleToken == other.authRuleToken &&
                evaluationTime == other.evaluationTime &&
                eventStream == other.eventStream &&
                eventToken == other.eventToken &&
                mode == other.mode &&
                ruleVersion == other.ruleVersion &&
                transactionToken == other.transactionToken &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                token,
                actions,
                authRuleToken,
                evaluationTime,
                eventStream,
                eventToken,
                mode,
                ruleVersion,
                transactionToken,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "TokenizationResult{token=$token, actions=$actions, authRuleToken=$authRuleToken, evaluationTime=$evaluationTime, eventStream=$eventStream, eventToken=$eventToken, mode=$mode, ruleVersion=$ruleVersion, transactionToken=$transactionToken, additionalProperties=$additionalProperties}"
    }

    class AchResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val actions: JsonField<List<Action>>,
        private val authRuleToken: JsonField<String>,
        private val evaluationTime: JsonField<OffsetDateTime>,
        private val eventStream: JsonField<EventStream>,
        private val eventToken: JsonField<String>,
        private val mode: JsonField<AuthRuleState>,
        private val ruleVersion: JsonField<Long>,
        private val transactionToken: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
            @JsonProperty("actions")
            @ExcludeMissing
            actions: JsonField<List<Action>> = JsonMissing.of(),
            @JsonProperty("auth_rule_token")
            @ExcludeMissing
            authRuleToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("evaluation_time")
            @ExcludeMissing
            evaluationTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("event_stream")
            @ExcludeMissing
            eventStream: JsonField<EventStream> = JsonMissing.of(),
            @JsonProperty("event_token")
            @ExcludeMissing
            eventToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<AuthRuleState> = JsonMissing.of(),
            @JsonProperty("rule_version")
            @ExcludeMissing
            ruleVersion: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("transaction_token")
            @ExcludeMissing
            transactionToken: JsonField<String> = JsonMissing.of(),
        ) : this(
            token,
            actions,
            authRuleToken,
            evaluationTime,
            eventStream,
            eventToken,
            mode,
            ruleVersion,
            transactionToken,
            mutableMapOf(),
        )

        /**
         * Globally unique identifier for the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * Actions returned by the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun actions(): List<Action> = actions.getRequired("actions")

        /**
         * The Auth Rule token
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun authRuleToken(): String = authRuleToken.getRequired("auth_rule_token")

        /**
         * Timestamp of the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun evaluationTime(): OffsetDateTime = evaluationTime.getRequired("evaluation_time")

        /**
         * The event stream during which the rule was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventStream(): EventStream = eventStream.getRequired("event_stream")

        /**
         * Token of the event that triggered the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventToken(): String = eventToken.getRequired("event_token")

        /**
         * The state of the Auth Rule
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun mode(): AuthRuleState = mode.getRequired("mode")

        /**
         * Version of the rule that was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun ruleVersion(): Long = ruleVersion.getRequired("rule_version")

        /**
         * The token of the transaction that triggered the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun transactionToken(): Optional<String> = transactionToken.getOptional("transaction_token")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

        /**
         * Returns the raw JSON value of [actions].
         *
         * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("actions") @ExcludeMissing fun _actions(): JsonField<List<Action>> = actions

        /**
         * Returns the raw JSON value of [authRuleToken].
         *
         * Unlike [authRuleToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auth_rule_token")
        @ExcludeMissing
        fun _authRuleToken(): JsonField<String> = authRuleToken

        /**
         * Returns the raw JSON value of [evaluationTime].
         *
         * Unlike [evaluationTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("evaluation_time")
        @ExcludeMissing
        fun _evaluationTime(): JsonField<OffsetDateTime> = evaluationTime

        /**
         * Returns the raw JSON value of [eventStream].
         *
         * Unlike [eventStream], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_stream")
        @ExcludeMissing
        fun _eventStream(): JsonField<EventStream> = eventStream

        /**
         * Returns the raw JSON value of [eventToken].
         *
         * Unlike [eventToken], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_token")
        @ExcludeMissing
        fun _eventToken(): JsonField<String> = eventToken

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<AuthRuleState> = mode

        /**
         * Returns the raw JSON value of [ruleVersion].
         *
         * Unlike [ruleVersion], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rule_version")
        @ExcludeMissing
        fun _ruleVersion(): JsonField<Long> = ruleVersion

        /**
         * Returns the raw JSON value of [transactionToken].
         *
         * Unlike [transactionToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("transaction_token")
        @ExcludeMissing
        fun _transactionToken(): JsonField<String> = transactionToken

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [AchResult].
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AchResult]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var actions: JsonField<MutableList<Action>>? = null
            private var authRuleToken: JsonField<String>? = null
            private var evaluationTime: JsonField<OffsetDateTime>? = null
            private var eventStream: JsonField<EventStream>? = null
            private var eventToken: JsonField<String>? = null
            private var mode: JsonField<AuthRuleState>? = null
            private var ruleVersion: JsonField<Long>? = null
            private var transactionToken: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(achResult: AchResult) = apply {
                token = achResult.token
                actions = achResult.actions.map { it.toMutableList() }
                authRuleToken = achResult.authRuleToken
                evaluationTime = achResult.evaluationTime
                eventStream = achResult.eventStream
                eventToken = achResult.eventToken
                mode = achResult.mode
                ruleVersion = achResult.ruleVersion
                transactionToken = achResult.transactionToken
                additionalProperties = achResult.additionalProperties.toMutableMap()
            }

            /** Globally unique identifier for the evaluation */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply { this.token = token }

            /** Actions returned by the rule evaluation */
            fun actions(actions: List<Action>) = actions(JsonField.of(actions))

            /**
             * Sets [Builder.actions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.actions] with a well-typed `List<Action>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun actions(actions: JsonField<List<Action>>) = apply {
                this.actions = actions.map { it.toMutableList() }
            }

            /**
             * Adds a single [Action] to [actions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAction(action: Action) = apply {
                actions =
                    (actions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("actions", it).add(action)
                    }
            }

            /** Alias for calling [addAction] with `Action.ofApproveActionAch(approveActionAch)`. */
            fun addAction(approveActionAch: Action.ApproveActionAch) =
                addAction(Action.ofApproveActionAch(approveActionAch))

            /** Alias for calling [addAction] with `Action.ofReturnAction(returnAction)`. */
            fun addAction(returnAction: Action.ReturnAction) =
                addAction(Action.ofReturnAction(returnAction))

            /** The Auth Rule token */
            fun authRuleToken(authRuleToken: String) = authRuleToken(JsonField.of(authRuleToken))

            /**
             * Sets [Builder.authRuleToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authRuleToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authRuleToken(authRuleToken: JsonField<String>) = apply {
                this.authRuleToken = authRuleToken
            }

            /** Timestamp of the rule evaluation */
            fun evaluationTime(evaluationTime: OffsetDateTime) =
                evaluationTime(JsonField.of(evaluationTime))

            /**
             * Sets [Builder.evaluationTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluationTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluationTime(evaluationTime: JsonField<OffsetDateTime>) = apply {
                this.evaluationTime = evaluationTime
            }

            /** The event stream during which the rule was evaluated */
            fun eventStream(eventStream: EventStream) = eventStream(JsonField.of(eventStream))

            /**
             * Sets [Builder.eventStream] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventStream] with a well-typed [EventStream] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventStream(eventStream: JsonField<EventStream>) = apply {
                this.eventStream = eventStream
            }

            /** Token of the event that triggered the evaluation */
            fun eventToken(eventToken: String) = eventToken(JsonField.of(eventToken))

            /**
             * Sets [Builder.eventToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventToken(eventToken: JsonField<String>) = apply { this.eventToken = eventToken }

            /** The state of the Auth Rule */
            fun mode(mode: AuthRuleState) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [AuthRuleState] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mode(mode: JsonField<AuthRuleState>) = apply { this.mode = mode }

            /** Version of the rule that was evaluated */
            fun ruleVersion(ruleVersion: Long) = ruleVersion(JsonField.of(ruleVersion))

            /**
             * Sets [Builder.ruleVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ruleVersion] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ruleVersion(ruleVersion: JsonField<Long>) = apply { this.ruleVersion = ruleVersion }

            /** The token of the transaction that triggered the rule evaluation */
            fun transactionToken(transactionToken: String?) =
                transactionToken(JsonField.ofNullable(transactionToken))

            /**
             * Alias for calling [Builder.transactionToken] with `transactionToken.orElse(null)`.
             */
            fun transactionToken(transactionToken: Optional<String>) =
                transactionToken(transactionToken.getOrNull())

            /**
             * Sets [Builder.transactionToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transactionToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transactionToken(transactionToken: JsonField<String>) = apply {
                this.transactionToken = transactionToken
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AchResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AchResult =
                AchResult(
                    checkRequired("token", token),
                    checkRequired("actions", actions).map { it.toImmutable() },
                    checkRequired("authRuleToken", authRuleToken),
                    checkRequired("evaluationTime", evaluationTime),
                    checkRequired("eventStream", eventStream),
                    checkRequired("eventToken", eventToken),
                    checkRequired("mode", mode),
                    checkRequired("ruleVersion", ruleVersion),
                    checkRequired("transactionToken", transactionToken),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LithicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AchResult = apply {
            if (validated) {
                return@apply
            }

            token()
            actions().forEach { it.validate() }
            authRuleToken()
            evaluationTime()
            eventStream().validate()
            eventToken()
            mode().validate()
            ruleVersion()
            transactionToken()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LithicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (token.asKnown().isPresent) 1 else 0) +
                (actions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (authRuleToken.asKnown().isPresent) 1 else 0) +
                (if (evaluationTime.asKnown().isPresent) 1 else 0) +
                (eventStream.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventToken.asKnown().isPresent) 1 else 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (if (ruleVersion.asKnown().isPresent) 1 else 0) +
                (if (transactionToken.asKnown().isPresent) 1 else 0)

        @JsonDeserialize(using = Action.Deserializer::class)
        @JsonSerialize(using = Action.Serializer::class)
        class Action
        private constructor(
            private val approveActionAch: ApproveActionAch? = null,
            private val returnAction: ReturnAction? = null,
            private val _json: JsonValue? = null,
        ) {

            fun approveActionAch(): Optional<ApproveActionAch> =
                Optional.ofNullable(approveActionAch)

            fun returnAction(): Optional<ReturnAction> = Optional.ofNullable(returnAction)

            fun isApproveActionAch(): Boolean = approveActionAch != null

            fun isReturnAction(): Boolean = returnAction != null

            fun asApproveActionAch(): ApproveActionAch =
                approveActionAch.getOrThrow("approveActionAch")

            fun asReturnAction(): ReturnAction = returnAction.getOrThrow("returnAction")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.lithic.api.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = action.accept(new Action.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitApproveActionAch(ApproveActionAch approveActionAch) {
             *         return Optional.of(approveActionAch.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LithicInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    approveActionAch != null -> visitor.visitApproveActionAch(approveActionAch)
                    returnAction != null -> visitor.visitReturnAction(returnAction)
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Action = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitApproveActionAch(approveActionAch: ApproveActionAch) {
                            approveActionAch.validate()
                        }

                        override fun visitReturnAction(returnAction: ReturnAction) {
                            returnAction.validate()
                        }
                    }
                )
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                accept(
                    object : Visitor<Int> {
                        override fun visitApproveActionAch(approveActionAch: ApproveActionAch) =
                            approveActionAch.validity()

                        override fun visitReturnAction(returnAction: ReturnAction) =
                            returnAction.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Action &&
                    approveActionAch == other.approveActionAch &&
                    returnAction == other.returnAction
            }

            override fun hashCode(): Int = Objects.hash(approveActionAch, returnAction)

            override fun toString(): String =
                when {
                    approveActionAch != null -> "Action{approveActionAch=$approveActionAch}"
                    returnAction != null -> "Action{returnAction=$returnAction}"
                    _json != null -> "Action{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Action")
                }

            companion object {

                @JvmStatic
                fun ofApproveActionAch(approveActionAch: ApproveActionAch) =
                    Action(approveActionAch = approveActionAch)

                @JvmStatic
                fun ofReturnAction(returnAction: ReturnAction) = Action(returnAction = returnAction)
            }

            /**
             * An interface that defines how to map each variant of [Action] to a value of type [T].
             */
            interface Visitor<out T> {

                fun visitApproveActionAch(approveActionAch: ApproveActionAch): T

                fun visitReturnAction(returnAction: ReturnAction): T

                /**
                 * Maps an unknown variant of [Action] to a value of type [T].
                 *
                 * An instance of [Action] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * @throws LithicInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LithicInvalidDataException("Unknown Action: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Action>(Action::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Action {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<ApproveActionAch>())?.let {
                                    Action(approveActionAch = it, _json = json)
                                },
                                tryDeserialize(node, jacksonTypeRef<ReturnAction>())?.let {
                                    Action(returnAction = it, _json = json)
                                },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Action(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Action>(Action::class) {

                override fun serialize(
                    value: Action,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.approveActionAch != null ->
                            generator.writeObject(value.approveActionAch)
                        value.returnAction != null -> generator.writeObject(value.returnAction)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Action")
                    }
                }
            }

            class ApproveActionAch
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(type, explanation, mutableMapOf())

                /**
                 * Approve the ACH transaction
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [ApproveActionAch].
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [ApproveActionAch]. */
                class Builder internal constructor() {

                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(approveActionAch: ApproveActionAch) = apply {
                        type = approveActionAch.type
                        explanation = approveActionAch.explanation
                        additionalProperties = approveActionAch.additionalProperties.toMutableMap()
                    }

                    /** Approve the ACH transaction */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [ApproveActionAch].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): ApproveActionAch =
                        ApproveActionAch(
                            checkRequired("type", type),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): ApproveActionAch = apply {
                    if (validated) {
                        return@apply
                    }

                    type().validate()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                /** Approve the ACH transaction */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val APPROVE = of("APPROVE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        APPROVE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        APPROVE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            APPROVE -> Value.APPROVE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            APPROVE -> Known.APPROVE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is ApproveActionAch &&
                        type == other.type &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(type, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "ApproveActionAch{type=$type, explanation=$explanation, additionalProperties=$additionalProperties}"
            }

            class ReturnAction
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val code: JsonField<Code>,
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("code") @ExcludeMissing code: JsonField<Code> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(code, type, explanation, mutableMapOf())

                /**
                 * NACHA return code to use when returning the transaction. Note that the list of
                 * available return codes is subject to an allowlist configured at the program level
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun code(): Code = code.getRequired("code")

                /**
                 * Return the ACH transaction
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [code].
                 *
                 * Unlike [code], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<Code> = code

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [ReturnAction].
                     *
                     * The following fields are required:
                     * ```java
                     * .code()
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [ReturnAction]. */
                class Builder internal constructor() {

                    private var code: JsonField<Code>? = null
                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(returnAction: ReturnAction) = apply {
                        code = returnAction.code
                        type = returnAction.type
                        explanation = returnAction.explanation
                        additionalProperties = returnAction.additionalProperties.toMutableMap()
                    }

                    /**
                     * NACHA return code to use when returning the transaction. Note that the list
                     * of available return codes is subject to an allowlist configured at the
                     * program level
                     */
                    fun code(code: Code) = code(JsonField.of(code))

                    /**
                     * Sets [Builder.code] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.code] with a well-typed [Code] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun code(code: JsonField<Code>) = apply { this.code = code }

                    /** Return the ACH transaction */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [ReturnAction].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .code()
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): ReturnAction =
                        ReturnAction(
                            checkRequired("code", code),
                            checkRequired("type", type),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): ReturnAction = apply {
                    if (validated) {
                        return@apply
                    }

                    code().validate()
                    type().validate()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (code.asKnown().getOrNull()?.validity() ?: 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                /**
                 * NACHA return code to use when returning the transaction. Note that the list of
                 * available return codes is subject to an allowlist configured at the program level
                 */
                class Code @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val R01 = of("R01")

                        @JvmField val R02 = of("R02")

                        @JvmField val R03 = of("R03")

                        @JvmField val R04 = of("R04")

                        @JvmField val R05 = of("R05")

                        @JvmField val R06 = of("R06")

                        @JvmField val R07 = of("R07")

                        @JvmField val R08 = of("R08")

                        @JvmField val R09 = of("R09")

                        @JvmField val R10 = of("R10")

                        @JvmField val R11 = of("R11")

                        @JvmField val R12 = of("R12")

                        @JvmField val R13 = of("R13")

                        @JvmField val R14 = of("R14")

                        @JvmField val R15 = of("R15")

                        @JvmField val R16 = of("R16")

                        @JvmField val R17 = of("R17")

                        @JvmField val R18 = of("R18")

                        @JvmField val R19 = of("R19")

                        @JvmField val R20 = of("R20")

                        @JvmField val R21 = of("R21")

                        @JvmField val R22 = of("R22")

                        @JvmField val R23 = of("R23")

                        @JvmField val R24 = of("R24")

                        @JvmField val R25 = of("R25")

                        @JvmField val R26 = of("R26")

                        @JvmField val R27 = of("R27")

                        @JvmField val R28 = of("R28")

                        @JvmField val R29 = of("R29")

                        @JvmField val R30 = of("R30")

                        @JvmField val R31 = of("R31")

                        @JvmField val R32 = of("R32")

                        @JvmField val R33 = of("R33")

                        @JvmField val R34 = of("R34")

                        @JvmField val R35 = of("R35")

                        @JvmField val R36 = of("R36")

                        @JvmField val R37 = of("R37")

                        @JvmField val R38 = of("R38")

                        @JvmField val R39 = of("R39")

                        @JvmField val R40 = of("R40")

                        @JvmField val R41 = of("R41")

                        @JvmField val R42 = of("R42")

                        @JvmField val R43 = of("R43")

                        @JvmField val R44 = of("R44")

                        @JvmField val R45 = of("R45")

                        @JvmField val R46 = of("R46")

                        @JvmField val R47 = of("R47")

                        @JvmField val R50 = of("R50")

                        @JvmField val R51 = of("R51")

                        @JvmField val R52 = of("R52")

                        @JvmField val R53 = of("R53")

                        @JvmField val R61 = of("R61")

                        @JvmField val R62 = of("R62")

                        @JvmField val R67 = of("R67")

                        @JvmField val R68 = of("R68")

                        @JvmField val R69 = of("R69")

                        @JvmField val R70 = of("R70")

                        @JvmField val R71 = of("R71")

                        @JvmField val R72 = of("R72")

                        @JvmField val R73 = of("R73")

                        @JvmField val R74 = of("R74")

                        @JvmField val R75 = of("R75")

                        @JvmField val R76 = of("R76")

                        @JvmField val R77 = of("R77")

                        @JvmField val R80 = of("R80")

                        @JvmField val R81 = of("R81")

                        @JvmField val R82 = of("R82")

                        @JvmField val R83 = of("R83")

                        @JvmField val R84 = of("R84")

                        @JvmField val R85 = of("R85")

                        @JvmStatic fun of(value: String) = Code(JsonField.of(value))
                    }

                    /** An enum containing [Code]'s known values. */
                    enum class Known {
                        R01,
                        R02,
                        R03,
                        R04,
                        R05,
                        R06,
                        R07,
                        R08,
                        R09,
                        R10,
                        R11,
                        R12,
                        R13,
                        R14,
                        R15,
                        R16,
                        R17,
                        R18,
                        R19,
                        R20,
                        R21,
                        R22,
                        R23,
                        R24,
                        R25,
                        R26,
                        R27,
                        R28,
                        R29,
                        R30,
                        R31,
                        R32,
                        R33,
                        R34,
                        R35,
                        R36,
                        R37,
                        R38,
                        R39,
                        R40,
                        R41,
                        R42,
                        R43,
                        R44,
                        R45,
                        R46,
                        R47,
                        R50,
                        R51,
                        R52,
                        R53,
                        R61,
                        R62,
                        R67,
                        R68,
                        R69,
                        R70,
                        R71,
                        R72,
                        R73,
                        R74,
                        R75,
                        R76,
                        R77,
                        R80,
                        R81,
                        R82,
                        R83,
                        R84,
                        R85,
                    }

                    /**
                     * An enum containing [Code]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Code] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        R01,
                        R02,
                        R03,
                        R04,
                        R05,
                        R06,
                        R07,
                        R08,
                        R09,
                        R10,
                        R11,
                        R12,
                        R13,
                        R14,
                        R15,
                        R16,
                        R17,
                        R18,
                        R19,
                        R20,
                        R21,
                        R22,
                        R23,
                        R24,
                        R25,
                        R26,
                        R27,
                        R28,
                        R29,
                        R30,
                        R31,
                        R32,
                        R33,
                        R34,
                        R35,
                        R36,
                        R37,
                        R38,
                        R39,
                        R40,
                        R41,
                        R42,
                        R43,
                        R44,
                        R45,
                        R46,
                        R47,
                        R50,
                        R51,
                        R52,
                        R53,
                        R61,
                        R62,
                        R67,
                        R68,
                        R69,
                        R70,
                        R71,
                        R72,
                        R73,
                        R74,
                        R75,
                        R76,
                        R77,
                        R80,
                        R81,
                        R82,
                        R83,
                        R84,
                        R85,
                        /**
                         * An enum member indicating that [Code] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            R01 -> Value.R01
                            R02 -> Value.R02
                            R03 -> Value.R03
                            R04 -> Value.R04
                            R05 -> Value.R05
                            R06 -> Value.R06
                            R07 -> Value.R07
                            R08 -> Value.R08
                            R09 -> Value.R09
                            R10 -> Value.R10
                            R11 -> Value.R11
                            R12 -> Value.R12
                            R13 -> Value.R13
                            R14 -> Value.R14
                            R15 -> Value.R15
                            R16 -> Value.R16
                            R17 -> Value.R17
                            R18 -> Value.R18
                            R19 -> Value.R19
                            R20 -> Value.R20
                            R21 -> Value.R21
                            R22 -> Value.R22
                            R23 -> Value.R23
                            R24 -> Value.R24
                            R25 -> Value.R25
                            R26 -> Value.R26
                            R27 -> Value.R27
                            R28 -> Value.R28
                            R29 -> Value.R29
                            R30 -> Value.R30
                            R31 -> Value.R31
                            R32 -> Value.R32
                            R33 -> Value.R33
                            R34 -> Value.R34
                            R35 -> Value.R35
                            R36 -> Value.R36
                            R37 -> Value.R37
                            R38 -> Value.R38
                            R39 -> Value.R39
                            R40 -> Value.R40
                            R41 -> Value.R41
                            R42 -> Value.R42
                            R43 -> Value.R43
                            R44 -> Value.R44
                            R45 -> Value.R45
                            R46 -> Value.R46
                            R47 -> Value.R47
                            R50 -> Value.R50
                            R51 -> Value.R51
                            R52 -> Value.R52
                            R53 -> Value.R53
                            R61 -> Value.R61
                            R62 -> Value.R62
                            R67 -> Value.R67
                            R68 -> Value.R68
                            R69 -> Value.R69
                            R70 -> Value.R70
                            R71 -> Value.R71
                            R72 -> Value.R72
                            R73 -> Value.R73
                            R74 -> Value.R74
                            R75 -> Value.R75
                            R76 -> Value.R76
                            R77 -> Value.R77
                            R80 -> Value.R80
                            R81 -> Value.R81
                            R82 -> Value.R82
                            R83 -> Value.R83
                            R84 -> Value.R84
                            R85 -> Value.R85
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            R01 -> Known.R01
                            R02 -> Known.R02
                            R03 -> Known.R03
                            R04 -> Known.R04
                            R05 -> Known.R05
                            R06 -> Known.R06
                            R07 -> Known.R07
                            R08 -> Known.R08
                            R09 -> Known.R09
                            R10 -> Known.R10
                            R11 -> Known.R11
                            R12 -> Known.R12
                            R13 -> Known.R13
                            R14 -> Known.R14
                            R15 -> Known.R15
                            R16 -> Known.R16
                            R17 -> Known.R17
                            R18 -> Known.R18
                            R19 -> Known.R19
                            R20 -> Known.R20
                            R21 -> Known.R21
                            R22 -> Known.R22
                            R23 -> Known.R23
                            R24 -> Known.R24
                            R25 -> Known.R25
                            R26 -> Known.R26
                            R27 -> Known.R27
                            R28 -> Known.R28
                            R29 -> Known.R29
                            R30 -> Known.R30
                            R31 -> Known.R31
                            R32 -> Known.R32
                            R33 -> Known.R33
                            R34 -> Known.R34
                            R35 -> Known.R35
                            R36 -> Known.R36
                            R37 -> Known.R37
                            R38 -> Known.R38
                            R39 -> Known.R39
                            R40 -> Known.R40
                            R41 -> Known.R41
                            R42 -> Known.R42
                            R43 -> Known.R43
                            R44 -> Known.R44
                            R45 -> Known.R45
                            R46 -> Known.R46
                            R47 -> Known.R47
                            R50 -> Known.R50
                            R51 -> Known.R51
                            R52 -> Known.R52
                            R53 -> Known.R53
                            R61 -> Known.R61
                            R62 -> Known.R62
                            R67 -> Known.R67
                            R68 -> Known.R68
                            R69 -> Known.R69
                            R70 -> Known.R70
                            R71 -> Known.R71
                            R72 -> Known.R72
                            R73 -> Known.R73
                            R74 -> Known.R74
                            R75 -> Known.R75
                            R76 -> Known.R76
                            R77 -> Known.R77
                            R80 -> Known.R80
                            R81 -> Known.R81
                            R82 -> Known.R82
                            R83 -> Known.R83
                            R84 -> Known.R84
                            R85 -> Known.R85
                            else -> throw LithicInvalidDataException("Unknown Code: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Code = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Code && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /** Return the ACH transaction */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val RETURN = of("RETURN")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        RETURN
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        RETURN,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            RETURN -> Value.RETURN
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            RETURN -> Known.RETURN
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is ReturnAction &&
                        code == other.code &&
                        type == other.type &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(code, type, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "ReturnAction{code=$code, type=$type, explanation=$explanation, additionalProperties=$additionalProperties}"
            }
        }

        /** The event stream during which the rule was evaluated */
        class EventStream @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ACH_CREDIT_RECEIPT = of("ACH_CREDIT_RECEIPT")

                @JvmField val ACH_DEBIT_RECEIPT = of("ACH_DEBIT_RECEIPT")

                @JvmStatic fun of(value: String) = EventStream(JsonField.of(value))
            }

            /** An enum containing [EventStream]'s known values. */
            enum class Known {
                ACH_CREDIT_RECEIPT,
                ACH_DEBIT_RECEIPT,
            }

            /**
             * An enum containing [EventStream]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [EventStream] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACH_CREDIT_RECEIPT,
                ACH_DEBIT_RECEIPT,
                /**
                 * An enum member indicating that [EventStream] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ACH_CREDIT_RECEIPT -> Value.ACH_CREDIT_RECEIPT
                    ACH_DEBIT_RECEIPT -> Value.ACH_DEBIT_RECEIPT
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ACH_CREDIT_RECEIPT -> Known.ACH_CREDIT_RECEIPT
                    ACH_DEBIT_RECEIPT -> Known.ACH_DEBIT_RECEIPT
                    else -> throw LithicInvalidDataException("Unknown EventStream: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): EventStream = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EventStream && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The state of the Auth Rule */
        class AuthRuleState @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val INACTIVE = of("INACTIVE")

                @JvmStatic fun of(value: String) = AuthRuleState(JsonField.of(value))
            }

            /** An enum containing [AuthRuleState]'s known values. */
            enum class Known {
                ACTIVE,
                INACTIVE,
            }

            /**
             * An enum containing [AuthRuleState]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AuthRuleState] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACTIVE,
                INACTIVE,
                /**
                 * An enum member indicating that [AuthRuleState] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ACTIVE -> Value.ACTIVE
                    INACTIVE -> Value.INACTIVE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ACTIVE -> Known.ACTIVE
                    INACTIVE -> Known.INACTIVE
                    else -> throw LithicInvalidDataException("Unknown AuthRuleState: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): AuthRuleState = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is AuthRuleState && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AchResult &&
                token == other.token &&
                actions == other.actions &&
                authRuleToken == other.authRuleToken &&
                evaluationTime == other.evaluationTime &&
                eventStream == other.eventStream &&
                eventToken == other.eventToken &&
                mode == other.mode &&
                ruleVersion == other.ruleVersion &&
                transactionToken == other.transactionToken &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                token,
                actions,
                authRuleToken,
                evaluationTime,
                eventStream,
                eventToken,
                mode,
                ruleVersion,
                transactionToken,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AchResult{token=$token, actions=$actions, authRuleToken=$authRuleToken, evaluationTime=$evaluationTime, eventStream=$eventStream, eventToken=$eventToken, mode=$mode, ruleVersion=$ruleVersion, transactionToken=$transactionToken, additionalProperties=$additionalProperties}"
    }

    class CardTransactionUpdateResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val actions: JsonField<List<Action>>,
        private val authRuleToken: JsonField<String>,
        private val evaluationTime: JsonField<OffsetDateTime>,
        private val eventStream: JsonField<EventStream>,
        private val eventToken: JsonField<String>,
        private val mode: JsonField<AuthRuleState>,
        private val ruleVersion: JsonField<Long>,
        private val transactionToken: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
            @JsonProperty("actions")
            @ExcludeMissing
            actions: JsonField<List<Action>> = JsonMissing.of(),
            @JsonProperty("auth_rule_token")
            @ExcludeMissing
            authRuleToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("evaluation_time")
            @ExcludeMissing
            evaluationTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("event_stream")
            @ExcludeMissing
            eventStream: JsonField<EventStream> = JsonMissing.of(),
            @JsonProperty("event_token")
            @ExcludeMissing
            eventToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<AuthRuleState> = JsonMissing.of(),
            @JsonProperty("rule_version")
            @ExcludeMissing
            ruleVersion: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("transaction_token")
            @ExcludeMissing
            transactionToken: JsonField<String> = JsonMissing.of(),
        ) : this(
            token,
            actions,
            authRuleToken,
            evaluationTime,
            eventStream,
            eventToken,
            mode,
            ruleVersion,
            transactionToken,
            mutableMapOf(),
        )

        /**
         * Globally unique identifier for the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * Actions returned by the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun actions(): List<Action> = actions.getRequired("actions")

        /**
         * The Auth Rule token
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun authRuleToken(): String = authRuleToken.getRequired("auth_rule_token")

        /**
         * Timestamp of the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun evaluationTime(): OffsetDateTime = evaluationTime.getRequired("evaluation_time")

        /**
         * The event stream during which the rule was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventStream(): EventStream = eventStream.getRequired("event_stream")

        /**
         * Token of the event that triggered the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventToken(): String = eventToken.getRequired("event_token")

        /**
         * The state of the Auth Rule
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun mode(): AuthRuleState = mode.getRequired("mode")

        /**
         * Version of the rule that was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun ruleVersion(): Long = ruleVersion.getRequired("rule_version")

        /**
         * The token of the transaction that triggered the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun transactionToken(): Optional<String> = transactionToken.getOptional("transaction_token")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

        /**
         * Returns the raw JSON value of [actions].
         *
         * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("actions") @ExcludeMissing fun _actions(): JsonField<List<Action>> = actions

        /**
         * Returns the raw JSON value of [authRuleToken].
         *
         * Unlike [authRuleToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auth_rule_token")
        @ExcludeMissing
        fun _authRuleToken(): JsonField<String> = authRuleToken

        /**
         * Returns the raw JSON value of [evaluationTime].
         *
         * Unlike [evaluationTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("evaluation_time")
        @ExcludeMissing
        fun _evaluationTime(): JsonField<OffsetDateTime> = evaluationTime

        /**
         * Returns the raw JSON value of [eventStream].
         *
         * Unlike [eventStream], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_stream")
        @ExcludeMissing
        fun _eventStream(): JsonField<EventStream> = eventStream

        /**
         * Returns the raw JSON value of [eventToken].
         *
         * Unlike [eventToken], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_token")
        @ExcludeMissing
        fun _eventToken(): JsonField<String> = eventToken

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<AuthRuleState> = mode

        /**
         * Returns the raw JSON value of [ruleVersion].
         *
         * Unlike [ruleVersion], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rule_version")
        @ExcludeMissing
        fun _ruleVersion(): JsonField<Long> = ruleVersion

        /**
         * Returns the raw JSON value of [transactionToken].
         *
         * Unlike [transactionToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("transaction_token")
        @ExcludeMissing
        fun _transactionToken(): JsonField<String> = transactionToken

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of
             * [CardTransactionUpdateResult].
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [CardTransactionUpdateResult]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var actions: JsonField<MutableList<Action>>? = null
            private var authRuleToken: JsonField<String>? = null
            private var evaluationTime: JsonField<OffsetDateTime>? = null
            private var eventStream: JsonField<EventStream>? = null
            private var eventToken: JsonField<String>? = null
            private var mode: JsonField<AuthRuleState>? = null
            private var ruleVersion: JsonField<Long>? = null
            private var transactionToken: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(cardTransactionUpdateResult: CardTransactionUpdateResult) = apply {
                token = cardTransactionUpdateResult.token
                actions = cardTransactionUpdateResult.actions.map { it.toMutableList() }
                authRuleToken = cardTransactionUpdateResult.authRuleToken
                evaluationTime = cardTransactionUpdateResult.evaluationTime
                eventStream = cardTransactionUpdateResult.eventStream
                eventToken = cardTransactionUpdateResult.eventToken
                mode = cardTransactionUpdateResult.mode
                ruleVersion = cardTransactionUpdateResult.ruleVersion
                transactionToken = cardTransactionUpdateResult.transactionToken
                additionalProperties =
                    cardTransactionUpdateResult.additionalProperties.toMutableMap()
            }

            /** Globally unique identifier for the evaluation */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply { this.token = token }

            /** Actions returned by the rule evaluation */
            fun actions(actions: List<Action>) = actions(JsonField.of(actions))

            /**
             * Sets [Builder.actions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.actions] with a well-typed `List<Action>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun actions(actions: JsonField<List<Action>>) = apply {
                this.actions = actions.map { it.toMutableList() }
            }

            /**
             * Adds a single [Action] to [actions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAction(action: Action) = apply {
                actions =
                    (actions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("actions", it).add(action)
                    }
            }

            /** Alias for calling [addAction] with `Action.ofTag(tag)`. */
            fun addAction(tag: Action.TagAction) = addAction(Action.ofTag(tag))

            /** Alias for calling [addAction] with `Action.ofCreateCase(createCase)`. */
            fun addAction(createCase: Action.CreateCaseAction) =
                addAction(Action.ofCreateCase(createCase))

            /** The Auth Rule token */
            fun authRuleToken(authRuleToken: String) = authRuleToken(JsonField.of(authRuleToken))

            /**
             * Sets [Builder.authRuleToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authRuleToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authRuleToken(authRuleToken: JsonField<String>) = apply {
                this.authRuleToken = authRuleToken
            }

            /** Timestamp of the rule evaluation */
            fun evaluationTime(evaluationTime: OffsetDateTime) =
                evaluationTime(JsonField.of(evaluationTime))

            /**
             * Sets [Builder.evaluationTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluationTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluationTime(evaluationTime: JsonField<OffsetDateTime>) = apply {
                this.evaluationTime = evaluationTime
            }

            /** The event stream during which the rule was evaluated */
            fun eventStream(eventStream: EventStream) = eventStream(JsonField.of(eventStream))

            /**
             * Sets [Builder.eventStream] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventStream] with a well-typed [EventStream] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventStream(eventStream: JsonField<EventStream>) = apply {
                this.eventStream = eventStream
            }

            /** Token of the event that triggered the evaluation */
            fun eventToken(eventToken: String) = eventToken(JsonField.of(eventToken))

            /**
             * Sets [Builder.eventToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventToken(eventToken: JsonField<String>) = apply { this.eventToken = eventToken }

            /** The state of the Auth Rule */
            fun mode(mode: AuthRuleState) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [AuthRuleState] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mode(mode: JsonField<AuthRuleState>) = apply { this.mode = mode }

            /** Version of the rule that was evaluated */
            fun ruleVersion(ruleVersion: Long) = ruleVersion(JsonField.of(ruleVersion))

            /**
             * Sets [Builder.ruleVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ruleVersion] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ruleVersion(ruleVersion: JsonField<Long>) = apply { this.ruleVersion = ruleVersion }

            /** The token of the transaction that triggered the rule evaluation */
            fun transactionToken(transactionToken: String?) =
                transactionToken(JsonField.ofNullable(transactionToken))

            /**
             * Alias for calling [Builder.transactionToken] with `transactionToken.orElse(null)`.
             */
            fun transactionToken(transactionToken: Optional<String>) =
                transactionToken(transactionToken.getOrNull())

            /**
             * Sets [Builder.transactionToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transactionToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transactionToken(transactionToken: JsonField<String>) = apply {
                this.transactionToken = transactionToken
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [CardTransactionUpdateResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): CardTransactionUpdateResult =
                CardTransactionUpdateResult(
                    checkRequired("token", token),
                    checkRequired("actions", actions).map { it.toImmutable() },
                    checkRequired("authRuleToken", authRuleToken),
                    checkRequired("evaluationTime", evaluationTime),
                    checkRequired("eventStream", eventStream),
                    checkRequired("eventToken", eventToken),
                    checkRequired("mode", mode),
                    checkRequired("ruleVersion", ruleVersion),
                    checkRequired("transactionToken", transactionToken),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LithicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): CardTransactionUpdateResult = apply {
            if (validated) {
                return@apply
            }

            token()
            actions().forEach { it.validate() }
            authRuleToken()
            evaluationTime()
            eventStream().validate()
            eventToken()
            mode().validate()
            ruleVersion()
            transactionToken()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LithicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (token.asKnown().isPresent) 1 else 0) +
                (actions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (authRuleToken.asKnown().isPresent) 1 else 0) +
                (if (evaluationTime.asKnown().isPresent) 1 else 0) +
                (eventStream.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventToken.asKnown().isPresent) 1 else 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (if (ruleVersion.asKnown().isPresent) 1 else 0) +
                (if (transactionToken.asKnown().isPresent) 1 else 0)

        @JsonDeserialize(using = Action.Deserializer::class)
        @JsonSerialize(using = Action.Serializer::class)
        class Action
        private constructor(
            private val tag: TagAction? = null,
            private val createCase: CreateCaseAction? = null,
            private val _json: JsonValue? = null,
        ) {

            fun tag(): Optional<TagAction> = Optional.ofNullable(tag)

            fun createCase(): Optional<CreateCaseAction> = Optional.ofNullable(createCase)

            fun isTag(): Boolean = tag != null

            fun isCreateCase(): Boolean = createCase != null

            fun asTag(): TagAction = tag.getOrThrow("tag")

            fun asCreateCase(): CreateCaseAction = createCase.getOrThrow("createCase")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.lithic.api.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = action.accept(new Action.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitTag(TagAction tag) {
             *         return Optional.of(tag.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LithicInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    tag != null -> visitor.visitTag(tag)
                    createCase != null -> visitor.visitCreateCase(createCase)
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Action = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitTag(tag: TagAction) {
                            tag.validate()
                        }

                        override fun visitCreateCase(createCase: CreateCaseAction) {
                            createCase.validate()
                        }
                    }
                )
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                accept(
                    object : Visitor<Int> {
                        override fun visitTag(tag: TagAction) = tag.validity()

                        override fun visitCreateCase(createCase: CreateCaseAction) =
                            createCase.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Action && tag == other.tag && createCase == other.createCase
            }

            override fun hashCode(): Int = Objects.hash(tag, createCase)

            override fun toString(): String =
                when {
                    tag != null -> "Action{tag=$tag}"
                    createCase != null -> "Action{createCase=$createCase}"
                    _json != null -> "Action{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Action")
                }

            companion object {

                @JvmStatic fun ofTag(tag: TagAction) = Action(tag = tag)

                @JvmStatic
                fun ofCreateCase(createCase: CreateCaseAction) = Action(createCase = createCase)
            }

            /**
             * An interface that defines how to map each variant of [Action] to a value of type [T].
             */
            interface Visitor<out T> {

                fun visitTag(tag: TagAction): T

                fun visitCreateCase(createCase: CreateCaseAction): T

                /**
                 * Maps an unknown variant of [Action] to a value of type [T].
                 *
                 * An instance of [Action] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * @throws LithicInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LithicInvalidDataException("Unknown Action: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Action>(Action::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Action {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<TagAction>())?.let {
                                    Action(tag = it, _json = json)
                                },
                                tryDeserialize(node, jacksonTypeRef<CreateCaseAction>())?.let {
                                    Action(createCase = it, _json = json)
                                },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Action(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Action>(Action::class) {

                override fun serialize(
                    value: Action,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.tag != null -> generator.writeObject(value.tag)
                        value.createCase != null -> generator.writeObject(value.createCase)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Action")
                    }
                }
            }

            class TagAction
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val key: JsonField<String>,
                private val type: JsonField<Type>,
                private val value: JsonField<String>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("key") @ExcludeMissing key: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("value")
                    @ExcludeMissing
                    value: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(key, type, value, explanation, mutableMapOf())

                /**
                 * The key of the tag to apply to the transaction
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun key(): String = key.getRequired("key")

                /**
                 * Tag the transaction with key-value metadata
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * The value of the tag to apply to the transaction
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun value(): String = value.getRequired("value")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [key].
                 *
                 * Unlike [key], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("key") @ExcludeMissing fun _key(): JsonField<String> = key

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [value].
                 *
                 * Unlike [value], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<String> = value

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [TagAction].
                     *
                     * The following fields are required:
                     * ```java
                     * .key()
                     * .type()
                     * .value()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [TagAction]. */
                class Builder internal constructor() {

                    private var key: JsonField<String>? = null
                    private var type: JsonField<Type>? = null
                    private var value: JsonField<String>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(tagAction: TagAction) = apply {
                        key = tagAction.key
                        type = tagAction.type
                        value = tagAction.value
                        explanation = tagAction.explanation
                        additionalProperties = tagAction.additionalProperties.toMutableMap()
                    }

                    /** The key of the tag to apply to the transaction */
                    fun key(key: String) = key(JsonField.of(key))

                    /**
                     * Sets [Builder.key] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.key] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun key(key: JsonField<String>) = apply { this.key = key }

                    /** Tag the transaction with key-value metadata */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** The value of the tag to apply to the transaction */
                    fun value(value: String) = value(JsonField.of(value))

                    /**
                     * Sets [Builder.value] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.value] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun value(value: JsonField<String>) = apply { this.value = value }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [TagAction].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .key()
                     * .type()
                     * .value()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): TagAction =
                        TagAction(
                            checkRequired("key", key),
                            checkRequired("type", type),
                            checkRequired("value", value),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): TagAction = apply {
                    if (validated) {
                        return@apply
                    }

                    key()
                    type().validate()
                    value()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (key.asKnown().isPresent) 1 else 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (value.asKnown().isPresent) 1 else 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                /** Tag the transaction with key-value metadata */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val TAG = of("TAG")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        TAG
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        TAG,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            TAG -> Value.TAG
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            TAG -> Known.TAG
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is TagAction &&
                        key == other.key &&
                        type == other.type &&
                        value == other.value &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(key, type, value, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "TagAction{key=$key, type=$type, value=$value, explanation=$explanation, additionalProperties=$additionalProperties}"
            }

            class CreateCaseAction
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val queueToken: JsonField<String>,
                private val scope: JsonField<Scope>,
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("queue_token")
                    @ExcludeMissing
                    queueToken: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("scope")
                    @ExcludeMissing
                    scope: JsonField<Scope> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(queueToken, scope, type, explanation, mutableMapOf())

                /**
                 * The token of the queue to create the case in
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun queueToken(): String = queueToken.getRequired("queue_token")

                /**
                 * The scope of the case to create
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun scope(): Scope = scope.getRequired("scope")

                /**
                 * Create a case for the transaction
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [queueToken].
                 *
                 * Unlike [queueToken], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("queue_token")
                @ExcludeMissing
                fun _queueToken(): JsonField<String> = queueToken

                /**
                 * Returns the raw JSON value of [scope].
                 *
                 * Unlike [scope], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("scope") @ExcludeMissing fun _scope(): JsonField<Scope> = scope

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [CreateCaseAction].
                     *
                     * The following fields are required:
                     * ```java
                     * .queueToken()
                     * .scope()
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [CreateCaseAction]. */
                class Builder internal constructor() {

                    private var queueToken: JsonField<String>? = null
                    private var scope: JsonField<Scope>? = null
                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(createCaseAction: CreateCaseAction) = apply {
                        queueToken = createCaseAction.queueToken
                        scope = createCaseAction.scope
                        type = createCaseAction.type
                        explanation = createCaseAction.explanation
                        additionalProperties = createCaseAction.additionalProperties.toMutableMap()
                    }

                    /** The token of the queue to create the case in */
                    fun queueToken(queueToken: String) = queueToken(JsonField.of(queueToken))

                    /**
                     * Sets [Builder.queueToken] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.queueToken] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun queueToken(queueToken: JsonField<String>) = apply {
                        this.queueToken = queueToken
                    }

                    /** The scope of the case to create */
                    fun scope(scope: Scope) = scope(JsonField.of(scope))

                    /**
                     * Sets [Builder.scope] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.scope] with a well-typed [Scope] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun scope(scope: JsonField<Scope>) = apply { this.scope = scope }

                    /** Create a case for the transaction */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [CreateCaseAction].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .queueToken()
                     * .scope()
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): CreateCaseAction =
                        CreateCaseAction(
                            checkRequired("queueToken", queueToken),
                            checkRequired("scope", scope),
                            checkRequired("type", type),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): CreateCaseAction = apply {
                    if (validated) {
                        return@apply
                    }

                    queueToken()
                    scope().validate()
                    type().validate()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (queueToken.asKnown().isPresent) 1 else 0) +
                        (scope.asKnown().getOrNull()?.validity() ?: 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                /** The scope of the case to create */
                class Scope @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val CARD = of("CARD")

                        @JvmField val ACCOUNT = of("ACCOUNT")

                        @JvmField val PROGRAM = of("PROGRAM")

                        @JvmStatic fun of(value: String) = Scope(JsonField.of(value))
                    }

                    /** An enum containing [Scope]'s known values. */
                    enum class Known {
                        CARD,
                        ACCOUNT,
                        PROGRAM,
                    }

                    /**
                     * An enum containing [Scope]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Scope] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        CARD,
                        ACCOUNT,
                        PROGRAM,
                        /**
                         * An enum member indicating that [Scope] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            CARD -> Value.CARD
                            ACCOUNT -> Value.ACCOUNT
                            PROGRAM -> Value.PROGRAM
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            CARD -> Known.CARD
                            ACCOUNT -> Known.ACCOUNT
                            PROGRAM -> Known.PROGRAM
                            else -> throw LithicInvalidDataException("Unknown Scope: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Scope = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Scope && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /** Create a case for the transaction */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val CREATE_CASE = of("CREATE_CASE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        CREATE_CASE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        CREATE_CASE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            CREATE_CASE -> Value.CREATE_CASE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            CREATE_CASE -> Known.CREATE_CASE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is CreateCaseAction &&
                        queueToken == other.queueToken &&
                        scope == other.scope &&
                        type == other.type &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(queueToken, scope, type, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "CreateCaseAction{queueToken=$queueToken, scope=$scope, type=$type, explanation=$explanation, additionalProperties=$additionalProperties}"
            }
        }

        /** The event stream during which the rule was evaluated */
        class EventStream @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val CARD_TRANSACTION_UPDATE = of("CARD_TRANSACTION_UPDATE")

                @JvmStatic fun of(value: String) = EventStream(JsonField.of(value))
            }

            /** An enum containing [EventStream]'s known values. */
            enum class Known {
                CARD_TRANSACTION_UPDATE
            }

            /**
             * An enum containing [EventStream]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [EventStream] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                CARD_TRANSACTION_UPDATE,
                /**
                 * An enum member indicating that [EventStream] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    CARD_TRANSACTION_UPDATE -> Value.CARD_TRANSACTION_UPDATE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    CARD_TRANSACTION_UPDATE -> Known.CARD_TRANSACTION_UPDATE
                    else -> throw LithicInvalidDataException("Unknown EventStream: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): EventStream = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EventStream && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The state of the Auth Rule */
        class AuthRuleState @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val INACTIVE = of("INACTIVE")

                @JvmStatic fun of(value: String) = AuthRuleState(JsonField.of(value))
            }

            /** An enum containing [AuthRuleState]'s known values. */
            enum class Known {
                ACTIVE,
                INACTIVE,
            }

            /**
             * An enum containing [AuthRuleState]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AuthRuleState] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACTIVE,
                INACTIVE,
                /**
                 * An enum member indicating that [AuthRuleState] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ACTIVE -> Value.ACTIVE
                    INACTIVE -> Value.INACTIVE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ACTIVE -> Known.ACTIVE
                    INACTIVE -> Known.INACTIVE
                    else -> throw LithicInvalidDataException("Unknown AuthRuleState: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): AuthRuleState = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is AuthRuleState && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CardTransactionUpdateResult &&
                token == other.token &&
                actions == other.actions &&
                authRuleToken == other.authRuleToken &&
                evaluationTime == other.evaluationTime &&
                eventStream == other.eventStream &&
                eventToken == other.eventToken &&
                mode == other.mode &&
                ruleVersion == other.ruleVersion &&
                transactionToken == other.transactionToken &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                token,
                actions,
                authRuleToken,
                evaluationTime,
                eventStream,
                eventToken,
                mode,
                ruleVersion,
                transactionToken,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CardTransactionUpdateResult{token=$token, actions=$actions, authRuleToken=$authRuleToken, evaluationTime=$evaluationTime, eventStream=$eventStream, eventToken=$eventToken, mode=$mode, ruleVersion=$ruleVersion, transactionToken=$transactionToken, additionalProperties=$additionalProperties}"
    }

    class AchPaymentUpdateResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val actions: JsonField<List<Action>>,
        private val authRuleToken: JsonField<String>,
        private val evaluationTime: JsonField<OffsetDateTime>,
        private val eventStream: JsonField<EventStream>,
        private val eventToken: JsonField<String>,
        private val mode: JsonField<AuthRuleState>,
        private val ruleVersion: JsonField<Long>,
        private val transactionToken: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
            @JsonProperty("actions")
            @ExcludeMissing
            actions: JsonField<List<Action>> = JsonMissing.of(),
            @JsonProperty("auth_rule_token")
            @ExcludeMissing
            authRuleToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("evaluation_time")
            @ExcludeMissing
            evaluationTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("event_stream")
            @ExcludeMissing
            eventStream: JsonField<EventStream> = JsonMissing.of(),
            @JsonProperty("event_token")
            @ExcludeMissing
            eventToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<AuthRuleState> = JsonMissing.of(),
            @JsonProperty("rule_version")
            @ExcludeMissing
            ruleVersion: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("transaction_token")
            @ExcludeMissing
            transactionToken: JsonField<String> = JsonMissing.of(),
        ) : this(
            token,
            actions,
            authRuleToken,
            evaluationTime,
            eventStream,
            eventToken,
            mode,
            ruleVersion,
            transactionToken,
            mutableMapOf(),
        )

        /**
         * Globally unique identifier for the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * Actions returned by the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun actions(): List<Action> = actions.getRequired("actions")

        /**
         * The Auth Rule token
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun authRuleToken(): String = authRuleToken.getRequired("auth_rule_token")

        /**
         * Timestamp of the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun evaluationTime(): OffsetDateTime = evaluationTime.getRequired("evaluation_time")

        /**
         * The event stream during which the rule was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventStream(): EventStream = eventStream.getRequired("event_stream")

        /**
         * Token of the event that triggered the evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventToken(): String = eventToken.getRequired("event_token")

        /**
         * The state of the Auth Rule
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun mode(): AuthRuleState = mode.getRequired("mode")

        /**
         * Version of the rule that was evaluated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun ruleVersion(): Long = ruleVersion.getRequired("rule_version")

        /**
         * The token of the transaction that triggered the rule evaluation
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun transactionToken(): Optional<String> = transactionToken.getOptional("transaction_token")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

        /**
         * Returns the raw JSON value of [actions].
         *
         * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("actions") @ExcludeMissing fun _actions(): JsonField<List<Action>> = actions

        /**
         * Returns the raw JSON value of [authRuleToken].
         *
         * Unlike [authRuleToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auth_rule_token")
        @ExcludeMissing
        fun _authRuleToken(): JsonField<String> = authRuleToken

        /**
         * Returns the raw JSON value of [evaluationTime].
         *
         * Unlike [evaluationTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("evaluation_time")
        @ExcludeMissing
        fun _evaluationTime(): JsonField<OffsetDateTime> = evaluationTime

        /**
         * Returns the raw JSON value of [eventStream].
         *
         * Unlike [eventStream], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_stream")
        @ExcludeMissing
        fun _eventStream(): JsonField<EventStream> = eventStream

        /**
         * Returns the raw JSON value of [eventToken].
         *
         * Unlike [eventToken], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_token")
        @ExcludeMissing
        fun _eventToken(): JsonField<String> = eventToken

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<AuthRuleState> = mode

        /**
         * Returns the raw JSON value of [ruleVersion].
         *
         * Unlike [ruleVersion], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rule_version")
        @ExcludeMissing
        fun _ruleVersion(): JsonField<Long> = ruleVersion

        /**
         * Returns the raw JSON value of [transactionToken].
         *
         * Unlike [transactionToken], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("transaction_token")
        @ExcludeMissing
        fun _transactionToken(): JsonField<String> = transactionToken

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [AchPaymentUpdateResult].
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AchPaymentUpdateResult]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var actions: JsonField<MutableList<Action>>? = null
            private var authRuleToken: JsonField<String>? = null
            private var evaluationTime: JsonField<OffsetDateTime>? = null
            private var eventStream: JsonField<EventStream>? = null
            private var eventToken: JsonField<String>? = null
            private var mode: JsonField<AuthRuleState>? = null
            private var ruleVersion: JsonField<Long>? = null
            private var transactionToken: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(achPaymentUpdateResult: AchPaymentUpdateResult) = apply {
                token = achPaymentUpdateResult.token
                actions = achPaymentUpdateResult.actions.map { it.toMutableList() }
                authRuleToken = achPaymentUpdateResult.authRuleToken
                evaluationTime = achPaymentUpdateResult.evaluationTime
                eventStream = achPaymentUpdateResult.eventStream
                eventToken = achPaymentUpdateResult.eventToken
                mode = achPaymentUpdateResult.mode
                ruleVersion = achPaymentUpdateResult.ruleVersion
                transactionToken = achPaymentUpdateResult.transactionToken
                additionalProperties = achPaymentUpdateResult.additionalProperties.toMutableMap()
            }

            /** Globally unique identifier for the evaluation */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply { this.token = token }

            /** Actions returned by the rule evaluation */
            fun actions(actions: List<Action>) = actions(JsonField.of(actions))

            /**
             * Sets [Builder.actions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.actions] with a well-typed `List<Action>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun actions(actions: JsonField<List<Action>>) = apply {
                this.actions = actions.map { it.toMutableList() }
            }

            /**
             * Adds a single [Action] to [actions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAction(action: Action) = apply {
                actions =
                    (actions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("actions", it).add(action)
                    }
            }

            /** Alias for calling [addAction] with `Action.ofTag(tag)`. */
            fun addAction(tag: Action.TagAction) = addAction(Action.ofTag(tag))

            /** Alias for calling [addAction] with `Action.ofCreateCase(createCase)`. */
            fun addAction(createCase: Action.CreateCaseAction) =
                addAction(Action.ofCreateCase(createCase))

            /** The Auth Rule token */
            fun authRuleToken(authRuleToken: String) = authRuleToken(JsonField.of(authRuleToken))

            /**
             * Sets [Builder.authRuleToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authRuleToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authRuleToken(authRuleToken: JsonField<String>) = apply {
                this.authRuleToken = authRuleToken
            }

            /** Timestamp of the rule evaluation */
            fun evaluationTime(evaluationTime: OffsetDateTime) =
                evaluationTime(JsonField.of(evaluationTime))

            /**
             * Sets [Builder.evaluationTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluationTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluationTime(evaluationTime: JsonField<OffsetDateTime>) = apply {
                this.evaluationTime = evaluationTime
            }

            /** The event stream during which the rule was evaluated */
            fun eventStream(eventStream: EventStream) = eventStream(JsonField.of(eventStream))

            /**
             * Sets [Builder.eventStream] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventStream] with a well-typed [EventStream] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventStream(eventStream: JsonField<EventStream>) = apply {
                this.eventStream = eventStream
            }

            /** Token of the event that triggered the evaluation */
            fun eventToken(eventToken: String) = eventToken(JsonField.of(eventToken))

            /**
             * Sets [Builder.eventToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventToken(eventToken: JsonField<String>) = apply { this.eventToken = eventToken }

            /** The state of the Auth Rule */
            fun mode(mode: AuthRuleState) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [AuthRuleState] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mode(mode: JsonField<AuthRuleState>) = apply { this.mode = mode }

            /** Version of the rule that was evaluated */
            fun ruleVersion(ruleVersion: Long) = ruleVersion(JsonField.of(ruleVersion))

            /**
             * Sets [Builder.ruleVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ruleVersion] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ruleVersion(ruleVersion: JsonField<Long>) = apply { this.ruleVersion = ruleVersion }

            /** The token of the transaction that triggered the rule evaluation */
            fun transactionToken(transactionToken: String?) =
                transactionToken(JsonField.ofNullable(transactionToken))

            /**
             * Alias for calling [Builder.transactionToken] with `transactionToken.orElse(null)`.
             */
            fun transactionToken(transactionToken: Optional<String>) =
                transactionToken(transactionToken.getOrNull())

            /**
             * Sets [Builder.transactionToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transactionToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transactionToken(transactionToken: JsonField<String>) = apply {
                this.transactionToken = transactionToken
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AchPaymentUpdateResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .token()
             * .actions()
             * .authRuleToken()
             * .evaluationTime()
             * .eventStream()
             * .eventToken()
             * .mode()
             * .ruleVersion()
             * .transactionToken()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AchPaymentUpdateResult =
                AchPaymentUpdateResult(
                    checkRequired("token", token),
                    checkRequired("actions", actions).map { it.toImmutable() },
                    checkRequired("authRuleToken", authRuleToken),
                    checkRequired("evaluationTime", evaluationTime),
                    checkRequired("eventStream", eventStream),
                    checkRequired("eventToken", eventToken),
                    checkRequired("mode", mode),
                    checkRequired("ruleVersion", ruleVersion),
                    checkRequired("transactionToken", transactionToken),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LithicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AchPaymentUpdateResult = apply {
            if (validated) {
                return@apply
            }

            token()
            actions().forEach { it.validate() }
            authRuleToken()
            evaluationTime()
            eventStream().validate()
            eventToken()
            mode().validate()
            ruleVersion()
            transactionToken()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LithicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (token.asKnown().isPresent) 1 else 0) +
                (actions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (authRuleToken.asKnown().isPresent) 1 else 0) +
                (if (evaluationTime.asKnown().isPresent) 1 else 0) +
                (eventStream.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventToken.asKnown().isPresent) 1 else 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (if (ruleVersion.asKnown().isPresent) 1 else 0) +
                (if (transactionToken.asKnown().isPresent) 1 else 0)

        @JsonDeserialize(using = Action.Deserializer::class)
        @JsonSerialize(using = Action.Serializer::class)
        class Action
        private constructor(
            private val tag: TagAction? = null,
            private val createCase: CreateCaseAction? = null,
            private val _json: JsonValue? = null,
        ) {

            fun tag(): Optional<TagAction> = Optional.ofNullable(tag)

            fun createCase(): Optional<CreateCaseAction> = Optional.ofNullable(createCase)

            fun isTag(): Boolean = tag != null

            fun isCreateCase(): Boolean = createCase != null

            fun asTag(): TagAction = tag.getOrThrow("tag")

            fun asCreateCase(): CreateCaseAction = createCase.getOrThrow("createCase")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.lithic.api.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = action.accept(new Action.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitTag(TagAction tag) {
             *         return Optional.of(tag.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LithicInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    tag != null -> visitor.visitTag(tag)
                    createCase != null -> visitor.visitCreateCase(createCase)
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Action = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitTag(tag: TagAction) {
                            tag.validate()
                        }

                        override fun visitCreateCase(createCase: CreateCaseAction) {
                            createCase.validate()
                        }
                    }
                )
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                accept(
                    object : Visitor<Int> {
                        override fun visitTag(tag: TagAction) = tag.validity()

                        override fun visitCreateCase(createCase: CreateCaseAction) =
                            createCase.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Action && tag == other.tag && createCase == other.createCase
            }

            override fun hashCode(): Int = Objects.hash(tag, createCase)

            override fun toString(): String =
                when {
                    tag != null -> "Action{tag=$tag}"
                    createCase != null -> "Action{createCase=$createCase}"
                    _json != null -> "Action{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Action")
                }

            companion object {

                @JvmStatic fun ofTag(tag: TagAction) = Action(tag = tag)

                @JvmStatic
                fun ofCreateCase(createCase: CreateCaseAction) = Action(createCase = createCase)
            }

            /**
             * An interface that defines how to map each variant of [Action] to a value of type [T].
             */
            interface Visitor<out T> {

                fun visitTag(tag: TagAction): T

                fun visitCreateCase(createCase: CreateCaseAction): T

                /**
                 * Maps an unknown variant of [Action] to a value of type [T].
                 *
                 * An instance of [Action] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * @throws LithicInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LithicInvalidDataException("Unknown Action: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Action>(Action::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Action {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<TagAction>())?.let {
                                    Action(tag = it, _json = json)
                                },
                                tryDeserialize(node, jacksonTypeRef<CreateCaseAction>())?.let {
                                    Action(createCase = it, _json = json)
                                },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Action(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Action>(Action::class) {

                override fun serialize(
                    value: Action,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.tag != null -> generator.writeObject(value.tag)
                        value.createCase != null -> generator.writeObject(value.createCase)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Action")
                    }
                }
            }

            class TagAction
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val key: JsonField<String>,
                private val type: JsonField<Type>,
                private val value: JsonField<String>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("key") @ExcludeMissing key: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("value")
                    @ExcludeMissing
                    value: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(key, type, value, explanation, mutableMapOf())

                /**
                 * The key of the tag to apply to the payment
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun key(): String = key.getRequired("key")

                /**
                 * Tag the payment with key-value metadata
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * The value of the tag to apply to the payment
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun value(): String = value.getRequired("value")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [key].
                 *
                 * Unlike [key], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("key") @ExcludeMissing fun _key(): JsonField<String> = key

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [value].
                 *
                 * Unlike [value], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<String> = value

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [TagAction].
                     *
                     * The following fields are required:
                     * ```java
                     * .key()
                     * .type()
                     * .value()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [TagAction]. */
                class Builder internal constructor() {

                    private var key: JsonField<String>? = null
                    private var type: JsonField<Type>? = null
                    private var value: JsonField<String>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(tagAction: TagAction) = apply {
                        key = tagAction.key
                        type = tagAction.type
                        value = tagAction.value
                        explanation = tagAction.explanation
                        additionalProperties = tagAction.additionalProperties.toMutableMap()
                    }

                    /** The key of the tag to apply to the payment */
                    fun key(key: String) = key(JsonField.of(key))

                    /**
                     * Sets [Builder.key] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.key] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun key(key: JsonField<String>) = apply { this.key = key }

                    /** Tag the payment with key-value metadata */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** The value of the tag to apply to the payment */
                    fun value(value: String) = value(JsonField.of(value))

                    /**
                     * Sets [Builder.value] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.value] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun value(value: JsonField<String>) = apply { this.value = value }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [TagAction].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .key()
                     * .type()
                     * .value()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): TagAction =
                        TagAction(
                            checkRequired("key", key),
                            checkRequired("type", type),
                            checkRequired("value", value),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): TagAction = apply {
                    if (validated) {
                        return@apply
                    }

                    key()
                    type().validate()
                    value()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (key.asKnown().isPresent) 1 else 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (value.asKnown().isPresent) 1 else 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                /** Tag the payment with key-value metadata */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val TAG = of("TAG")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        TAG
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        TAG,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            TAG -> Value.TAG
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            TAG -> Known.TAG
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is TagAction &&
                        key == other.key &&
                        type == other.type &&
                        value == other.value &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(key, type, value, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "TagAction{key=$key, type=$type, value=$value, explanation=$explanation, additionalProperties=$additionalProperties}"
            }

            class CreateCaseAction
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val queueToken: JsonField<String>,
                private val scope: JsonField<Scope>,
                private val type: JsonField<Type>,
                private val explanation: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("queue_token")
                    @ExcludeMissing
                    queueToken: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("scope")
                    @ExcludeMissing
                    scope: JsonField<Scope> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("explanation")
                    @ExcludeMissing
                    explanation: JsonField<String> = JsonMissing.of(),
                ) : this(queueToken, scope, type, explanation, mutableMapOf())

                /**
                 * The token of the queue to create the case in
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun queueToken(): String = queueToken.getRequired("queue_token")

                /**
                 * The scope of the case to create
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun scope(): Scope = scope.getRequired("scope")

                /**
                 * Create a case for the payment
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Optional explanation for why this action was taken
                 *
                 * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun explanation(): Optional<String> = explanation.getOptional("explanation")

                /**
                 * Returns the raw JSON value of [queueToken].
                 *
                 * Unlike [queueToken], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("queue_token")
                @ExcludeMissing
                fun _queueToken(): JsonField<String> = queueToken

                /**
                 * Returns the raw JSON value of [scope].
                 *
                 * Unlike [scope], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("scope") @ExcludeMissing fun _scope(): JsonField<Scope> = scope

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [explanation].
                 *
                 * Unlike [explanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("explanation")
                @ExcludeMissing
                fun _explanation(): JsonField<String> = explanation

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [CreateCaseAction].
                     *
                     * The following fields are required:
                     * ```java
                     * .queueToken()
                     * .scope()
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [CreateCaseAction]. */
                class Builder internal constructor() {

                    private var queueToken: JsonField<String>? = null
                    private var scope: JsonField<Scope>? = null
                    private var type: JsonField<Type>? = null
                    private var explanation: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(createCaseAction: CreateCaseAction) = apply {
                        queueToken = createCaseAction.queueToken
                        scope = createCaseAction.scope
                        type = createCaseAction.type
                        explanation = createCaseAction.explanation
                        additionalProperties = createCaseAction.additionalProperties.toMutableMap()
                    }

                    /** The token of the queue to create the case in */
                    fun queueToken(queueToken: String) = queueToken(JsonField.of(queueToken))

                    /**
                     * Sets [Builder.queueToken] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.queueToken] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun queueToken(queueToken: JsonField<String>) = apply {
                        this.queueToken = queueToken
                    }

                    /** The scope of the case to create */
                    fun scope(scope: Scope) = scope(JsonField.of(scope))

                    /**
                     * Sets [Builder.scope] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.scope] with a well-typed [Scope] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun scope(scope: JsonField<Scope>) = apply { this.scope = scope }

                    /** Create a case for the payment */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /** Optional explanation for why this action was taken */
                    fun explanation(explanation: String) = explanation(JsonField.of(explanation))

                    /**
                     * Sets [Builder.explanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.explanation] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun explanation(explanation: JsonField<String>) = apply {
                        this.explanation = explanation
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [CreateCaseAction].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .queueToken()
                     * .scope()
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): CreateCaseAction =
                        CreateCaseAction(
                            checkRequired("queueToken", queueToken),
                            checkRequired("scope", scope),
                            checkRequired("type", type),
                            explanation,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LithicInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): CreateCaseAction = apply {
                    if (validated) {
                        return@apply
                    }

                    queueToken()
                    scope().validate()
                    type().validate()
                    explanation()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LithicInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (queueToken.asKnown().isPresent) 1 else 0) +
                        (scope.asKnown().getOrNull()?.validity() ?: 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (explanation.asKnown().isPresent) 1 else 0)

                /** The scope of the case to create */
                class Scope @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val FINANCIAL_ACCOUNT = of("FINANCIAL_ACCOUNT")

                        @JvmField val PROGRAM = of("PROGRAM")

                        @JvmStatic fun of(value: String) = Scope(JsonField.of(value))
                    }

                    /** An enum containing [Scope]'s known values. */
                    enum class Known {
                        FINANCIAL_ACCOUNT,
                        PROGRAM,
                    }

                    /**
                     * An enum containing [Scope]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Scope] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        FINANCIAL_ACCOUNT,
                        PROGRAM,
                        /**
                         * An enum member indicating that [Scope] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            FINANCIAL_ACCOUNT -> Value.FINANCIAL_ACCOUNT
                            PROGRAM -> Value.PROGRAM
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            FINANCIAL_ACCOUNT -> Known.FINANCIAL_ACCOUNT
                            PROGRAM -> Known.PROGRAM
                            else -> throw LithicInvalidDataException("Unknown Scope: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Scope = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Scope && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /** Create a case for the payment */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val CREATE_CASE = of("CREATE_CASE")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        CREATE_CASE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        CREATE_CASE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            CREATE_CASE -> Value.CREATE_CASE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LithicInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            CREATE_CASE -> Known.CREATE_CASE
                            else -> throw LithicInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LithicInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LithicInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LithicInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: LithicInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is CreateCaseAction &&
                        queueToken == other.queueToken &&
                        scope == other.scope &&
                        type == other.type &&
                        explanation == other.explanation &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(queueToken, scope, type, explanation, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "CreateCaseAction{queueToken=$queueToken, scope=$scope, type=$type, explanation=$explanation, additionalProperties=$additionalProperties}"
            }
        }

        /** The event stream during which the rule was evaluated */
        class EventStream @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ACH_PAYMENT_UPDATE = of("ACH_PAYMENT_UPDATE")

                @JvmStatic fun of(value: String) = EventStream(JsonField.of(value))
            }

            /** An enum containing [EventStream]'s known values. */
            enum class Known {
                ACH_PAYMENT_UPDATE
            }

            /**
             * An enum containing [EventStream]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [EventStream] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACH_PAYMENT_UPDATE,
                /**
                 * An enum member indicating that [EventStream] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ACH_PAYMENT_UPDATE -> Value.ACH_PAYMENT_UPDATE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ACH_PAYMENT_UPDATE -> Known.ACH_PAYMENT_UPDATE
                    else -> throw LithicInvalidDataException("Unknown EventStream: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): EventStream = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EventStream && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The state of the Auth Rule */
        class AuthRuleState @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val INACTIVE = of("INACTIVE")

                @JvmStatic fun of(value: String) = AuthRuleState(JsonField.of(value))
            }

            /** An enum containing [AuthRuleState]'s known values. */
            enum class Known {
                ACTIVE,
                INACTIVE,
            }

            /**
             * An enum containing [AuthRuleState]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AuthRuleState] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACTIVE,
                INACTIVE,
                /**
                 * An enum member indicating that [AuthRuleState] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ACTIVE -> Value.ACTIVE
                    INACTIVE -> Value.INACTIVE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LithicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ACTIVE -> Known.ACTIVE
                    INACTIVE -> Known.INACTIVE
                    else -> throw LithicInvalidDataException("Unknown AuthRuleState: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LithicInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LithicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LithicInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): AuthRuleState = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LithicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is AuthRuleState && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AchPaymentUpdateResult &&
                token == other.token &&
                actions == other.actions &&
                authRuleToken == other.authRuleToken &&
                evaluationTime == other.evaluationTime &&
                eventStream == other.eventStream &&
                eventToken == other.eventToken &&
                mode == other.mode &&
                ruleVersion == other.ruleVersion &&
                transactionToken == other.transactionToken &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                token,
                actions,
                authRuleToken,
                evaluationTime,
                eventStream,
                eventToken,
                mode,
                ruleVersion,
                transactionToken,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AchPaymentUpdateResult{token=$token, actions=$actions, authRuleToken=$authRuleToken, evaluationTime=$evaluationTime, eventStream=$eventStream, eventToken=$eventToken, mode=$mode, ruleVersion=$ruleVersion, transactionToken=$transactionToken, additionalProperties=$additionalProperties}"
    }
}
