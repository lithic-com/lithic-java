// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.lithic.api.core.ExcludeMissing
import com.lithic.api.core.JsonField
import com.lithic.api.core.JsonMissing
import com.lithic.api.core.JsonValue
import com.lithic.api.core.checkKnown
import com.lithic.api.core.checkRequired
import com.lithic.api.core.toImmutable
import com.lithic.api.errors.LithicInvalidDataException
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class AuthRuleV2ListResultsPageResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<V2ListResultsResponse>>,
    private val hasMore: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data")
        @ExcludeMissing
        data: JsonField<List<V2ListResultsResponse>> = JsonMissing.of(),
        @JsonProperty("has_more") @ExcludeMissing hasMore: JsonField<Boolean> = JsonMissing.of(),
    ) : this(data, hasMore, mutableMapOf())

    /**
     * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<V2ListResultsResponse> = data.getRequired("data")

    /**
     * Indicates whether there are more results to be retrieved by paging through the results.
     *
     * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun hasMore(): Boolean = hasMore.getRequired("has_more")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<V2ListResultsResponse>> = data

    /**
     * Returns the raw JSON value of [hasMore].
     *
     * Unlike [hasMore], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("has_more") @ExcludeMissing fun _hasMore(): JsonField<Boolean> = hasMore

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
         * [AuthRuleV2ListResultsPageResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * .hasMore()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AuthRuleV2ListResultsPageResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<V2ListResultsResponse>>? = null
        private var hasMore: JsonField<Boolean>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(authRuleV2ListResultsPageResponse: AuthRuleV2ListResultsPageResponse) =
            apply {
                data = authRuleV2ListResultsPageResponse.data.map { it.toMutableList() }
                hasMore = authRuleV2ListResultsPageResponse.hasMore
                additionalProperties =
                    authRuleV2ListResultsPageResponse.additionalProperties.toMutableMap()
            }

        fun data(data: List<V2ListResultsResponse>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed `List<V2ListResultsResponse>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun data(data: JsonField<List<V2ListResultsResponse>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [V2ListResultsResponse] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: V2ListResultsResponse) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        /**
         * Alias for calling [addData] with
         * `V2ListResultsResponse.ofAuthorizationResult(authorizationResult)`.
         */
        fun addData(authorizationResult: V2ListResultsResponse.AuthorizationResult) =
            addData(V2ListResultsResponse.ofAuthorizationResult(authorizationResult))

        /**
         * Alias for calling [addData] with
         * `V2ListResultsResponse.ofAsaFallbackAuthorizationResult(asaFallbackAuthorizationResult)`.
         */
        fun addData(
            asaFallbackAuthorizationResult: V2ListResultsResponse.AsaFallbackAuthorizationResult
        ) =
            addData(
                V2ListResultsResponse.ofAsaFallbackAuthorizationResult(
                    asaFallbackAuthorizationResult
                )
            )

        /**
         * Alias for calling [addData] with
         * `V2ListResultsResponse.ofAuthentication3dsResult(authentication3dsResult)`.
         */
        fun addData(authentication3dsResult: V2ListResultsResponse.Authentication3dsResult) =
            addData(V2ListResultsResponse.ofAuthentication3dsResult(authentication3dsResult))

        /**
         * Alias for calling [addData] with
         * `V2ListResultsResponse.ofTokenizationResult(tokenizationResult)`.
         */
        fun addData(tokenizationResult: V2ListResultsResponse.TokenizationResult) =
            addData(V2ListResultsResponse.ofTokenizationResult(tokenizationResult))

        /** Alias for calling [addData] with `V2ListResultsResponse.ofAchResult(achResult)`. */
        fun addData(achResult: V2ListResultsResponse.AchResult) =
            addData(V2ListResultsResponse.ofAchResult(achResult))

        /**
         * Alias for calling [addData] with
         * `V2ListResultsResponse.ofCardTransactionUpdateResult(cardTransactionUpdateResult)`.
         */
        fun addData(
            cardTransactionUpdateResult: V2ListResultsResponse.CardTransactionUpdateResult
        ) =
            addData(
                V2ListResultsResponse.ofCardTransactionUpdateResult(cardTransactionUpdateResult)
            )

        /**
         * Alias for calling [addData] with
         * `V2ListResultsResponse.ofAchPaymentUpdateResult(achPaymentUpdateResult)`.
         */
        fun addData(achPaymentUpdateResult: V2ListResultsResponse.AchPaymentUpdateResult) =
            addData(V2ListResultsResponse.ofAchPaymentUpdateResult(achPaymentUpdateResult))

        /**
         * Indicates whether there are more results to be retrieved by paging through the results.
         */
        fun hasMore(hasMore: Boolean) = hasMore(JsonField.of(hasMore))

        /**
         * Sets [Builder.hasMore] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasMore] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun hasMore(hasMore: JsonField<Boolean>) = apply { this.hasMore = hasMore }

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
         * Returns an immutable instance of [AuthRuleV2ListResultsPageResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * .hasMore()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AuthRuleV2ListResultsPageResponse =
            AuthRuleV2ListResultsPageResponse(
                checkRequired("data", data).map { it.toImmutable() },
                checkRequired("hasMore", hasMore),
                additionalProperties.toMutableMap(),
            )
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
    fun validate(): AuthRuleV2ListResultsPageResponse = apply {
        if (validated) {
            return@apply
        }

        data().forEach { it.validate() }
        hasMore()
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
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (hasMore.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AuthRuleV2ListResultsPageResponse &&
            data == other.data &&
            hasMore == other.hasMore &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, hasMore, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AuthRuleV2ListResultsPageResponse{data=$data, hasMore=$hasMore, additionalProperties=$additionalProperties}"
}
