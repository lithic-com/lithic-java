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
import com.lithic.api.core.Params
import com.lithic.api.core.http.Headers
import com.lithic.api.core.http.QueryParams
import com.lithic.api.errors.LithicInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Update an account's credit configuration. A credit product can only be assigned while the
 * financial account is in the `PENDING` state, and it can't be changed once assigned. For charge
 * card programs, assigning a credit product transitions the account to `OPEN`. For revolving credit
 * programs, the account transitions to `OPEN` once it has a credit product, a credit limit, and an
 * interest tier schedule entry in effect
 */
class FinancialAccountCreditConfigurationUpdateParams
private constructor(
    private val financialAccountToken: String?,
    private val body: FinancialAccountCreditConfigRequest,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun financialAccountToken(): Optional<String> = Optional.ofNullable(financialAccountToken)

    /**
     * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun autoCollectionConfiguration(): Optional<AutoCollectionConfigurationRequest> =
        body.autoCollectionConfiguration()

    /**
     * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun creditLimit(): Optional<Long> = body.creditLimit()

    /**
     * Globally unique identifier for the credit product. This can only be set while the financial
     * account is in the `PENDING` state. Because assigning a credit product transitions the account
     * to `OPEN`, a credit product can be attached only once; updating it on an account in any other
     * state returns a `403`
     *
     * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun creditProductToken(): Optional<String> = body.creditProductToken()

    /**
     * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun externalBankAccountToken(): Optional<String> = body.externalBankAccountToken()

    /**
     * Tier to assign to a financial account
     *
     * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tier(): Optional<String> = body.tier()

    /**
     * Returns the raw JSON value of [autoCollectionConfiguration].
     *
     * Unlike [autoCollectionConfiguration], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _autoCollectionConfiguration(): JsonField<AutoCollectionConfigurationRequest> =
        body._autoCollectionConfiguration()

    /**
     * Returns the raw JSON value of [creditLimit].
     *
     * Unlike [creditLimit], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _creditLimit(): JsonField<Long> = body._creditLimit()

    /**
     * Returns the raw JSON value of [creditProductToken].
     *
     * Unlike [creditProductToken], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _creditProductToken(): JsonField<String> = body._creditProductToken()

    /**
     * Returns the raw JSON value of [externalBankAccountToken].
     *
     * Unlike [externalBankAccountToken], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _externalBankAccountToken(): JsonField<String> = body._externalBankAccountToken()

    /**
     * Returns the raw JSON value of [tier].
     *
     * Unlike [tier], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tier(): JsonField<String> = body._tier()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): FinancialAccountCreditConfigurationUpdateParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of
         * [FinancialAccountCreditConfigurationUpdateParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [FinancialAccountCreditConfigurationUpdateParams]. */
    class Builder internal constructor() {

        private var financialAccountToken: String? = null
        private var body: FinancialAccountCreditConfigRequest.Builder =
            FinancialAccountCreditConfigRequest.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(
            financialAccountCreditConfigurationUpdateParams:
                FinancialAccountCreditConfigurationUpdateParams
        ) = apply {
            financialAccountToken =
                financialAccountCreditConfigurationUpdateParams.financialAccountToken
            body = financialAccountCreditConfigurationUpdateParams.body.toBuilder()
            additionalHeaders =
                financialAccountCreditConfigurationUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams =
                financialAccountCreditConfigurationUpdateParams.additionalQueryParams.toBuilder()
        }

        fun financialAccountToken(financialAccountToken: String?) = apply {
            this.financialAccountToken = financialAccountToken
        }

        /**
         * Alias for calling [Builder.financialAccountToken] with
         * `financialAccountToken.orElse(null)`.
         */
        fun financialAccountToken(financialAccountToken: Optional<String>) =
            financialAccountToken(financialAccountToken.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [autoCollectionConfiguration]
         * - [creditLimit]
         * - [creditProductToken]
         * - [externalBankAccountToken]
         * - [tier]
         * - etc.
         */
        fun body(body: FinancialAccountCreditConfigRequest) = apply { this.body = body.toBuilder() }

        fun autoCollectionConfiguration(
            autoCollectionConfiguration: AutoCollectionConfigurationRequest
        ) = apply { body.autoCollectionConfiguration(autoCollectionConfiguration) }

        /**
         * Sets [Builder.autoCollectionConfiguration] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoCollectionConfiguration] with a well-typed
         * [AutoCollectionConfigurationRequest] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun autoCollectionConfiguration(
            autoCollectionConfiguration: JsonField<AutoCollectionConfigurationRequest>
        ) = apply { body.autoCollectionConfiguration(autoCollectionConfiguration) }

        fun creditLimit(creditLimit: Long) = apply { body.creditLimit(creditLimit) }

        /**
         * Sets [Builder.creditLimit] to an arbitrary JSON value.
         *
         * You should usually call [Builder.creditLimit] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun creditLimit(creditLimit: JsonField<Long>) = apply { body.creditLimit(creditLimit) }

        /**
         * Globally unique identifier for the credit product. This can only be set while the
         * financial account is in the `PENDING` state. Because assigning a credit product
         * transitions the account to `OPEN`, a credit product can be attached only once; updating
         * it on an account in any other state returns a `403`
         */
        fun creditProductToken(creditProductToken: String) = apply {
            body.creditProductToken(creditProductToken)
        }

        /**
         * Sets [Builder.creditProductToken] to an arbitrary JSON value.
         *
         * You should usually call [Builder.creditProductToken] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun creditProductToken(creditProductToken: JsonField<String>) = apply {
            body.creditProductToken(creditProductToken)
        }

        fun externalBankAccountToken(externalBankAccountToken: String) = apply {
            body.externalBankAccountToken(externalBankAccountToken)
        }

        /**
         * Sets [Builder.externalBankAccountToken] to an arbitrary JSON value.
         *
         * You should usually call [Builder.externalBankAccountToken] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun externalBankAccountToken(externalBankAccountToken: JsonField<String>) = apply {
            body.externalBankAccountToken(externalBankAccountToken)
        }

        /** Tier to assign to a financial account */
        fun tier(tier: String) = apply { body.tier(tier) }

        /**
         * Sets [Builder.tier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tier] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tier(tier: JsonField<String>) = apply { body.tier(tier) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [FinancialAccountCreditConfigurationUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): FinancialAccountCreditConfigurationUpdateParams =
            FinancialAccountCreditConfigurationUpdateParams(
                financialAccountToken,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): FinancialAccountCreditConfigRequest = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> financialAccountToken ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class FinancialAccountCreditConfigRequest
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val autoCollectionConfiguration: JsonField<AutoCollectionConfigurationRequest>,
        private val creditLimit: JsonField<Long>,
        private val creditProductToken: JsonField<String>,
        private val externalBankAccountToken: JsonField<String>,
        private val tier: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("auto_collection_configuration")
            @ExcludeMissing
            autoCollectionConfiguration: JsonField<AutoCollectionConfigurationRequest> =
                JsonMissing.of(),
            @JsonProperty("credit_limit")
            @ExcludeMissing
            creditLimit: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("credit_product_token")
            @ExcludeMissing
            creditProductToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("external_bank_account_token")
            @ExcludeMissing
            externalBankAccountToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tier") @ExcludeMissing tier: JsonField<String> = JsonMissing.of(),
        ) : this(
            autoCollectionConfiguration,
            creditLimit,
            creditProductToken,
            externalBankAccountToken,
            tier,
            mutableMapOf(),
        )

        /**
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoCollectionConfiguration(): Optional<AutoCollectionConfigurationRequest> =
            autoCollectionConfiguration.getOptional("auto_collection_configuration")

        /**
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun creditLimit(): Optional<Long> = creditLimit.getOptional("credit_limit")

        /**
         * Globally unique identifier for the credit product. This can only be set while the
         * financial account is in the `PENDING` state. Because assigning a credit product
         * transitions the account to `OPEN`, a credit product can be attached only once; updating
         * it on an account in any other state returns a `403`
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun creditProductToken(): Optional<String> =
            creditProductToken.getOptional("credit_product_token")

        /**
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun externalBankAccountToken(): Optional<String> =
            externalBankAccountToken.getOptional("external_bank_account_token")

        /**
         * Tier to assign to a financial account
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun tier(): Optional<String> = tier.getOptional("tier")

        /**
         * Returns the raw JSON value of [autoCollectionConfiguration].
         *
         * Unlike [autoCollectionConfiguration], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("auto_collection_configuration")
        @ExcludeMissing
        fun _autoCollectionConfiguration(): JsonField<AutoCollectionConfigurationRequest> =
            autoCollectionConfiguration

        /**
         * Returns the raw JSON value of [creditLimit].
         *
         * Unlike [creditLimit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("credit_limit")
        @ExcludeMissing
        fun _creditLimit(): JsonField<Long> = creditLimit

        /**
         * Returns the raw JSON value of [creditProductToken].
         *
         * Unlike [creditProductToken], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("credit_product_token")
        @ExcludeMissing
        fun _creditProductToken(): JsonField<String> = creditProductToken

        /**
         * Returns the raw JSON value of [externalBankAccountToken].
         *
         * Unlike [externalBankAccountToken], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("external_bank_account_token")
        @ExcludeMissing
        fun _externalBankAccountToken(): JsonField<String> = externalBankAccountToken

        /**
         * Returns the raw JSON value of [tier].
         *
         * Unlike [tier], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tier") @ExcludeMissing fun _tier(): JsonField<String> = tier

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
             * [FinancialAccountCreditConfigRequest].
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [FinancialAccountCreditConfigRequest]. */
        class Builder internal constructor() {

            private var autoCollectionConfiguration: JsonField<AutoCollectionConfigurationRequest> =
                JsonMissing.of()
            private var creditLimit: JsonField<Long> = JsonMissing.of()
            private var creditProductToken: JsonField<String> = JsonMissing.of()
            private var externalBankAccountToken: JsonField<String> = JsonMissing.of()
            private var tier: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(
                financialAccountCreditConfigRequest: FinancialAccountCreditConfigRequest
            ) = apply {
                autoCollectionConfiguration =
                    financialAccountCreditConfigRequest.autoCollectionConfiguration
                creditLimit = financialAccountCreditConfigRequest.creditLimit
                creditProductToken = financialAccountCreditConfigRequest.creditProductToken
                externalBankAccountToken =
                    financialAccountCreditConfigRequest.externalBankAccountToken
                tier = financialAccountCreditConfigRequest.tier
                additionalProperties =
                    financialAccountCreditConfigRequest.additionalProperties.toMutableMap()
            }

            fun autoCollectionConfiguration(
                autoCollectionConfiguration: AutoCollectionConfigurationRequest
            ) = autoCollectionConfiguration(JsonField.of(autoCollectionConfiguration))

            /**
             * Sets [Builder.autoCollectionConfiguration] to an arbitrary JSON value.
             *
             * You should usually call [Builder.autoCollectionConfiguration] with a well-typed
             * [AutoCollectionConfigurationRequest] value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun autoCollectionConfiguration(
                autoCollectionConfiguration: JsonField<AutoCollectionConfigurationRequest>
            ) = apply { this.autoCollectionConfiguration = autoCollectionConfiguration }

            fun creditLimit(creditLimit: Long) = creditLimit(JsonField.of(creditLimit))

            /**
             * Sets [Builder.creditLimit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.creditLimit] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun creditLimit(creditLimit: JsonField<Long>) = apply { this.creditLimit = creditLimit }

            /**
             * Globally unique identifier for the credit product. This can only be set while the
             * financial account is in the `PENDING` state. Because assigning a credit product
             * transitions the account to `OPEN`, a credit product can be attached only once;
             * updating it on an account in any other state returns a `403`
             */
            fun creditProductToken(creditProductToken: String) =
                creditProductToken(JsonField.of(creditProductToken))

            /**
             * Sets [Builder.creditProductToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.creditProductToken] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun creditProductToken(creditProductToken: JsonField<String>) = apply {
                this.creditProductToken = creditProductToken
            }

            fun externalBankAccountToken(externalBankAccountToken: String) =
                externalBankAccountToken(JsonField.of(externalBankAccountToken))

            /**
             * Sets [Builder.externalBankAccountToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.externalBankAccountToken] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun externalBankAccountToken(externalBankAccountToken: JsonField<String>) = apply {
                this.externalBankAccountToken = externalBankAccountToken
            }

            /** Tier to assign to a financial account */
            fun tier(tier: String) = tier(JsonField.of(tier))

            /**
             * Sets [Builder.tier] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tier] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun tier(tier: JsonField<String>) = apply { this.tier = tier }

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
             * Returns an immutable instance of [FinancialAccountCreditConfigRequest].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): FinancialAccountCreditConfigRequest =
                FinancialAccountCreditConfigRequest(
                    autoCollectionConfiguration,
                    creditLimit,
                    creditProductToken,
                    externalBankAccountToken,
                    tier,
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
        fun validate(): FinancialAccountCreditConfigRequest = apply {
            if (validated) {
                return@apply
            }

            autoCollectionConfiguration().ifPresent { it.validate() }
            creditLimit()
            creditProductToken()
            externalBankAccountToken()
            tier()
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
            (autoCollectionConfiguration.asKnown().getOrNull()?.validity() ?: 0) +
                (if (creditLimit.asKnown().isPresent) 1 else 0) +
                (if (creditProductToken.asKnown().isPresent) 1 else 0) +
                (if (externalBankAccountToken.asKnown().isPresent) 1 else 0) +
                (if (tier.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is FinancialAccountCreditConfigRequest &&
                autoCollectionConfiguration == other.autoCollectionConfiguration &&
                creditLimit == other.creditLimit &&
                creditProductToken == other.creditProductToken &&
                externalBankAccountToken == other.externalBankAccountToken &&
                tier == other.tier &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                autoCollectionConfiguration,
                creditLimit,
                creditProductToken,
                externalBankAccountToken,
                tier,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "FinancialAccountCreditConfigRequest{autoCollectionConfiguration=$autoCollectionConfiguration, creditLimit=$creditLimit, creditProductToken=$creditProductToken, externalBankAccountToken=$externalBankAccountToken, tier=$tier, additionalProperties=$additionalProperties}"
    }

    class AutoCollectionConfigurationRequest
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val autoCollectionEnabled: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("auto_collection_enabled")
            @ExcludeMissing
            autoCollectionEnabled: JsonField<Boolean> = JsonMissing.of()
        ) : this(autoCollectionEnabled, mutableMapOf())

        /**
         * If auto collection is enabled for this account
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoCollectionEnabled(): Optional<Boolean> =
            autoCollectionEnabled.getOptional("auto_collection_enabled")

        /**
         * Returns the raw JSON value of [autoCollectionEnabled].
         *
         * Unlike [autoCollectionEnabled], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("auto_collection_enabled")
        @ExcludeMissing
        fun _autoCollectionEnabled(): JsonField<Boolean> = autoCollectionEnabled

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
             * [AutoCollectionConfigurationRequest].
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AutoCollectionConfigurationRequest]. */
        class Builder internal constructor() {

            private var autoCollectionEnabled: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(
                autoCollectionConfigurationRequest: AutoCollectionConfigurationRequest
            ) = apply {
                autoCollectionEnabled = autoCollectionConfigurationRequest.autoCollectionEnabled
                additionalProperties =
                    autoCollectionConfigurationRequest.additionalProperties.toMutableMap()
            }

            /** If auto collection is enabled for this account */
            fun autoCollectionEnabled(autoCollectionEnabled: Boolean) =
                autoCollectionEnabled(JsonField.of(autoCollectionEnabled))

            /**
             * Sets [Builder.autoCollectionEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.autoCollectionEnabled] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun autoCollectionEnabled(autoCollectionEnabled: JsonField<Boolean>) = apply {
                this.autoCollectionEnabled = autoCollectionEnabled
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
             * Returns an immutable instance of [AutoCollectionConfigurationRequest].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): AutoCollectionConfigurationRequest =
                AutoCollectionConfigurationRequest(
                    autoCollectionEnabled,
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
        fun validate(): AutoCollectionConfigurationRequest = apply {
            if (validated) {
                return@apply
            }

            autoCollectionEnabled()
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
        internal fun validity(): Int = (if (autoCollectionEnabled.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AutoCollectionConfigurationRequest &&
                autoCollectionEnabled == other.autoCollectionEnabled &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(autoCollectionEnabled, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AutoCollectionConfigurationRequest{autoCollectionEnabled=$autoCollectionEnabled, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FinancialAccountCreditConfigurationUpdateParams &&
            financialAccountToken == other.financialAccountToken &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(financialAccountToken, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "FinancialAccountCreditConfigurationUpdateParams{financialAccountToken=$financialAccountToken, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
