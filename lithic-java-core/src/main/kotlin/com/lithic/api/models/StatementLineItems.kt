// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.lithic.api.core.Enum
import com.lithic.api.core.ExcludeMissing
import com.lithic.api.core.JsonField
import com.lithic.api.core.JsonMissing
import com.lithic.api.core.JsonValue
import com.lithic.api.core.checkKnown
import com.lithic.api.core.checkRequired
import com.lithic.api.core.toImmutable
import com.lithic.api.errors.LithicInvalidDataException
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class StatementLineItems
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<StatementLineItemResponse>>,
    private val hasMore: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data")
        @ExcludeMissing
        data: JsonField<List<StatementLineItemResponse>> = JsonMissing.of(),
        @JsonProperty("has_more") @ExcludeMissing hasMore: JsonField<Boolean> = JsonMissing.of(),
    ) : this(data, hasMore, mutableMapOf())

    /**
     * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<StatementLineItemResponse> = data.getRequired("data")

    /**
     * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun hasMore(): Boolean = hasMore.getRequired("has_more")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data")
    @ExcludeMissing
    fun _data(): JsonField<List<StatementLineItemResponse>> = data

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
         * Returns a mutable builder for constructing an instance of [StatementLineItems].
         *
         * The following fields are required:
         * ```java
         * .data()
         * .hasMore()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [StatementLineItems]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<StatementLineItemResponse>>? = null
        private var hasMore: JsonField<Boolean>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(statementLineItems: StatementLineItems) = apply {
            data = statementLineItems.data.map { it.toMutableList() }
            hasMore = statementLineItems.hasMore
            additionalProperties = statementLineItems.additionalProperties.toMutableMap()
        }

        fun data(data: List<StatementLineItemResponse>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed
         * `List<StatementLineItemResponse>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<List<StatementLineItemResponse>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [StatementLineItemResponse] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: StatementLineItemResponse) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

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
         * Returns an immutable instance of [StatementLineItems].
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
        fun build(): StatementLineItems =
            StatementLineItems(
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
    fun validate(): StatementLineItems = apply {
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

    class StatementLineItemResponse
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val amount: JsonField<Long>,
        private val category: JsonField<TransactionCategory>,
        private val created: JsonField<OffsetDateTime>,
        private val currency: JsonField<String>,
        private val effectiveDate: JsonField<LocalDate>,
        private val eventType: JsonField<FinancialEventType>,
        private val financialAccountToken: JsonField<String>,
        private val financialTransactionEventToken: JsonField<String>,
        private val financialTransactionToken: JsonField<String>,
        private val cardToken: JsonField<String>,
        private val descriptor: JsonField<String>,
        private val eventSubtype: JsonField<String>,
        private val loanTapeDate: JsonField<LocalDate>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
            @JsonProperty("amount") @ExcludeMissing amount: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("category")
            @ExcludeMissing
            category: JsonField<TransactionCategory> = JsonMissing.of(),
            @JsonProperty("created")
            @ExcludeMissing
            created: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("currency")
            @ExcludeMissing
            currency: JsonField<String> = JsonMissing.of(),
            @JsonProperty("effective_date")
            @ExcludeMissing
            effectiveDate: JsonField<LocalDate> = JsonMissing.of(),
            @JsonProperty("event_type")
            @ExcludeMissing
            eventType: JsonField<FinancialEventType> = JsonMissing.of(),
            @JsonProperty("financial_account_token")
            @ExcludeMissing
            financialAccountToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("financial_transaction_event_token")
            @ExcludeMissing
            financialTransactionEventToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("financial_transaction_token")
            @ExcludeMissing
            financialTransactionToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("card_token")
            @ExcludeMissing
            cardToken: JsonField<String> = JsonMissing.of(),
            @JsonProperty("descriptor")
            @ExcludeMissing
            descriptor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("event_subtype")
            @ExcludeMissing
            eventSubtype: JsonField<String> = JsonMissing.of(),
            @JsonProperty("loan_tape_date")
            @ExcludeMissing
            loanTapeDate: JsonField<LocalDate> = JsonMissing.of(),
        ) : this(
            token,
            amount,
            category,
            created,
            currency,
            effectiveDate,
            eventType,
            financialAccountToken,
            financialTransactionEventToken,
            financialTransactionToken,
            cardToken,
            descriptor,
            eventSubtype,
            loanTapeDate,
            mutableMapOf(),
        )

        /**
         * Globally unique identifier for a Statement Line Item
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * Transaction amount in cents
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun amount(): Long = amount.getRequired("amount")

        /**
         * Note: Inbound wire transfers are coming soon (availability varies by partner bank). The
         * WIRE category is a preview. To learn more, contact your customer success manager.
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun category(): TransactionCategory = category.getRequired("category")

        /**
         * Timestamp of when the line item was generated
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun created(): OffsetDateTime = created.getRequired("created")

        /**
         * 3-character alphabetic ISO 4217 code for the settling currency of the transaction
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun currency(): String = currency.getRequired("currency")

        /**
         * Date that the transaction effected the account balance
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun effectiveDate(): LocalDate = effectiveDate.getRequired("effective_date")

        /**
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun eventType(): FinancialEventType = eventType.getRequired("event_type")

        /**
         * Globally unique identifier for a financial account
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun financialAccountToken(): String =
            financialAccountToken.getRequired("financial_account_token")

        /**
         * Globally unique identifier for a financial transaction event
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun financialTransactionEventToken(): String =
            financialTransactionEventToken.getRequired("financial_transaction_event_token")

        /**
         * Globally unique identifier for a financial transaction
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun financialTransactionToken(): String =
            financialTransactionToken.getRequired("financial_transaction_token")

        /**
         * Globally unique identifier for a card
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun cardToken(): Optional<String> = cardToken.getOptional("card_token")

        /**
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun descriptor(): Optional<String> = descriptor.getOptional("descriptor")

        /**
         * Subtype of the event that generated the line items
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun eventSubtype(): Optional<String> = eventSubtype.getOptional("event_subtype")

        /**
         * Date of the loan tape that generated this line item
         *
         * @throws LithicInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun loanTapeDate(): Optional<LocalDate> = loanTapeDate.getOptional("loan_tape_date")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

        /**
         * Returns the raw JSON value of [amount].
         *
         * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Long> = amount

        /**
         * Returns the raw JSON value of [category].
         *
         * Unlike [category], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("category")
        @ExcludeMissing
        fun _category(): JsonField<TransactionCategory> = category

        /**
         * Returns the raw JSON value of [created].
         *
         * Unlike [created], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created") @ExcludeMissing fun _created(): JsonField<OffsetDateTime> = created

        /**
         * Returns the raw JSON value of [currency].
         *
         * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

        /**
         * Returns the raw JSON value of [effectiveDate].
         *
         * Unlike [effectiveDate], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("effective_date")
        @ExcludeMissing
        fun _effectiveDate(): JsonField<LocalDate> = effectiveDate

        /**
         * Returns the raw JSON value of [eventType].
         *
         * Unlike [eventType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_type")
        @ExcludeMissing
        fun _eventType(): JsonField<FinancialEventType> = eventType

        /**
         * Returns the raw JSON value of [financialAccountToken].
         *
         * Unlike [financialAccountToken], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("financial_account_token")
        @ExcludeMissing
        fun _financialAccountToken(): JsonField<String> = financialAccountToken

        /**
         * Returns the raw JSON value of [financialTransactionEventToken].
         *
         * Unlike [financialTransactionEventToken], this method doesn't throw if the JSON field has
         * an unexpected type.
         */
        @JsonProperty("financial_transaction_event_token")
        @ExcludeMissing
        fun _financialTransactionEventToken(): JsonField<String> = financialTransactionEventToken

        /**
         * Returns the raw JSON value of [financialTransactionToken].
         *
         * Unlike [financialTransactionToken], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("financial_transaction_token")
        @ExcludeMissing
        fun _financialTransactionToken(): JsonField<String> = financialTransactionToken

        /**
         * Returns the raw JSON value of [cardToken].
         *
         * Unlike [cardToken], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("card_token") @ExcludeMissing fun _cardToken(): JsonField<String> = cardToken

        /**
         * Returns the raw JSON value of [descriptor].
         *
         * Unlike [descriptor], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("descriptor")
        @ExcludeMissing
        fun _descriptor(): JsonField<String> = descriptor

        /**
         * Returns the raw JSON value of [eventSubtype].
         *
         * Unlike [eventSubtype], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("event_subtype")
        @ExcludeMissing
        fun _eventSubtype(): JsonField<String> = eventSubtype

        /**
         * Returns the raw JSON value of [loanTapeDate].
         *
         * Unlike [loanTapeDate], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("loan_tape_date")
        @ExcludeMissing
        fun _loanTapeDate(): JsonField<LocalDate> = loanTapeDate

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
             * [StatementLineItemResponse].
             *
             * The following fields are required:
             * ```java
             * .token()
             * .amount()
             * .category()
             * .created()
             * .currency()
             * .effectiveDate()
             * .eventType()
             * .financialAccountToken()
             * .financialTransactionEventToken()
             * .financialTransactionToken()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [StatementLineItemResponse]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var amount: JsonField<Long>? = null
            private var category: JsonField<TransactionCategory>? = null
            private var created: JsonField<OffsetDateTime>? = null
            private var currency: JsonField<String>? = null
            private var effectiveDate: JsonField<LocalDate>? = null
            private var eventType: JsonField<FinancialEventType>? = null
            private var financialAccountToken: JsonField<String>? = null
            private var financialTransactionEventToken: JsonField<String>? = null
            private var financialTransactionToken: JsonField<String>? = null
            private var cardToken: JsonField<String> = JsonMissing.of()
            private var descriptor: JsonField<String> = JsonMissing.of()
            private var eventSubtype: JsonField<String> = JsonMissing.of()
            private var loanTapeDate: JsonField<LocalDate> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(statementLineItemResponse: StatementLineItemResponse) = apply {
                token = statementLineItemResponse.token
                amount = statementLineItemResponse.amount
                category = statementLineItemResponse.category
                created = statementLineItemResponse.created
                currency = statementLineItemResponse.currency
                effectiveDate = statementLineItemResponse.effectiveDate
                eventType = statementLineItemResponse.eventType
                financialAccountToken = statementLineItemResponse.financialAccountToken
                financialTransactionEventToken =
                    statementLineItemResponse.financialTransactionEventToken
                financialTransactionToken = statementLineItemResponse.financialTransactionToken
                cardToken = statementLineItemResponse.cardToken
                descriptor = statementLineItemResponse.descriptor
                eventSubtype = statementLineItemResponse.eventSubtype
                loanTapeDate = statementLineItemResponse.loanTapeDate
                additionalProperties = statementLineItemResponse.additionalProperties.toMutableMap()
            }

            /** Globally unique identifier for a Statement Line Item */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply { this.token = token }

            /** Transaction amount in cents */
            fun amount(amount: Long) = amount(JsonField.of(amount))

            /**
             * Sets [Builder.amount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.amount] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun amount(amount: JsonField<Long>) = apply { this.amount = amount }

            /**
             * Note: Inbound wire transfers are coming soon (availability varies by partner bank).
             * The WIRE category is a preview. To learn more, contact your customer success manager.
             */
            fun category(category: TransactionCategory) = category(JsonField.of(category))

            /**
             * Sets [Builder.category] to an arbitrary JSON value.
             *
             * You should usually call [Builder.category] with a well-typed [TransactionCategory]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun category(category: JsonField<TransactionCategory>) = apply {
                this.category = category
            }

            /** Timestamp of when the line item was generated */
            fun created(created: OffsetDateTime) = created(JsonField.of(created))

            /**
             * Sets [Builder.created] to an arbitrary JSON value.
             *
             * You should usually call [Builder.created] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun created(created: JsonField<OffsetDateTime>) = apply { this.created = created }

            /** 3-character alphabetic ISO 4217 code for the settling currency of the transaction */
            fun currency(currency: String) = currency(JsonField.of(currency))

            /**
             * Sets [Builder.currency] to an arbitrary JSON value.
             *
             * You should usually call [Builder.currency] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun currency(currency: JsonField<String>) = apply { this.currency = currency }

            /** Date that the transaction effected the account balance */
            fun effectiveDate(effectiveDate: LocalDate) = effectiveDate(JsonField.of(effectiveDate))

            /**
             * Sets [Builder.effectiveDate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.effectiveDate] with a well-typed [LocalDate] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun effectiveDate(effectiveDate: JsonField<LocalDate>) = apply {
                this.effectiveDate = effectiveDate
            }

            fun eventType(eventType: FinancialEventType) = eventType(JsonField.of(eventType))

            /**
             * Sets [Builder.eventType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventType] with a well-typed [FinancialEventType]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun eventType(eventType: JsonField<FinancialEventType>) = apply {
                this.eventType = eventType
            }

            /** Globally unique identifier for a financial account */
            fun financialAccountToken(financialAccountToken: String) =
                financialAccountToken(JsonField.of(financialAccountToken))

            /**
             * Sets [Builder.financialAccountToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.financialAccountToken] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun financialAccountToken(financialAccountToken: JsonField<String>) = apply {
                this.financialAccountToken = financialAccountToken
            }

            /** Globally unique identifier for a financial transaction event */
            fun financialTransactionEventToken(financialTransactionEventToken: String) =
                financialTransactionEventToken(JsonField.of(financialTransactionEventToken))

            /**
             * Sets [Builder.financialTransactionEventToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.financialTransactionEventToken] with a well-typed
             * [String] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun financialTransactionEventToken(financialTransactionEventToken: JsonField<String>) =
                apply {
                    this.financialTransactionEventToken = financialTransactionEventToken
                }

            /** Globally unique identifier for a financial transaction */
            fun financialTransactionToken(financialTransactionToken: String) =
                financialTransactionToken(JsonField.of(financialTransactionToken))

            /**
             * Sets [Builder.financialTransactionToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.financialTransactionToken] with a well-typed
             * [String] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun financialTransactionToken(financialTransactionToken: JsonField<String>) = apply {
                this.financialTransactionToken = financialTransactionToken
            }

            /** Globally unique identifier for a card */
            fun cardToken(cardToken: String?) = cardToken(JsonField.ofNullable(cardToken))

            /** Alias for calling [Builder.cardToken] with `cardToken.orElse(null)`. */
            fun cardToken(cardToken: Optional<String>) = cardToken(cardToken.getOrNull())

            /**
             * Sets [Builder.cardToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cardToken] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cardToken(cardToken: JsonField<String>) = apply { this.cardToken = cardToken }

            fun descriptor(descriptor: String) = descriptor(JsonField.of(descriptor))

            /**
             * Sets [Builder.descriptor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.descriptor] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun descriptor(descriptor: JsonField<String>) = apply { this.descriptor = descriptor }

            /** Subtype of the event that generated the line items */
            fun eventSubtype(eventSubtype: String?) =
                eventSubtype(JsonField.ofNullable(eventSubtype))

            /** Alias for calling [Builder.eventSubtype] with `eventSubtype.orElse(null)`. */
            fun eventSubtype(eventSubtype: Optional<String>) =
                eventSubtype(eventSubtype.getOrNull())

            /**
             * Sets [Builder.eventSubtype] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventSubtype] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventSubtype(eventSubtype: JsonField<String>) = apply {
                this.eventSubtype = eventSubtype
            }

            /** Date of the loan tape that generated this line item */
            fun loanTapeDate(loanTapeDate: LocalDate?) =
                loanTapeDate(JsonField.ofNullable(loanTapeDate))

            /** Alias for calling [Builder.loanTapeDate] with `loanTapeDate.orElse(null)`. */
            fun loanTapeDate(loanTapeDate: Optional<LocalDate>) =
                loanTapeDate(loanTapeDate.getOrNull())

            /**
             * Sets [Builder.loanTapeDate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.loanTapeDate] with a well-typed [LocalDate] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun loanTapeDate(loanTapeDate: JsonField<LocalDate>) = apply {
                this.loanTapeDate = loanTapeDate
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
             * Returns an immutable instance of [StatementLineItemResponse].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .token()
             * .amount()
             * .category()
             * .created()
             * .currency()
             * .effectiveDate()
             * .eventType()
             * .financialAccountToken()
             * .financialTransactionEventToken()
             * .financialTransactionToken()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): StatementLineItemResponse =
                StatementLineItemResponse(
                    checkRequired("token", token),
                    checkRequired("amount", amount),
                    checkRequired("category", category),
                    checkRequired("created", created),
                    checkRequired("currency", currency),
                    checkRequired("effectiveDate", effectiveDate),
                    checkRequired("eventType", eventType),
                    checkRequired("financialAccountToken", financialAccountToken),
                    checkRequired("financialTransactionEventToken", financialTransactionEventToken),
                    checkRequired("financialTransactionToken", financialTransactionToken),
                    cardToken,
                    descriptor,
                    eventSubtype,
                    loanTapeDate,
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
        fun validate(): StatementLineItemResponse = apply {
            if (validated) {
                return@apply
            }

            token()
            amount()
            category().validate()
            created()
            currency()
            effectiveDate()
            eventType().validate()
            financialAccountToken()
            financialTransactionEventToken()
            financialTransactionToken()
            cardToken()
            descriptor()
            eventSubtype()
            loanTapeDate()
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
                (if (amount.asKnown().isPresent) 1 else 0) +
                (category.asKnown().getOrNull()?.validity() ?: 0) +
                (if (created.asKnown().isPresent) 1 else 0) +
                (if (currency.asKnown().isPresent) 1 else 0) +
                (if (effectiveDate.asKnown().isPresent) 1 else 0) +
                (eventType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (financialAccountToken.asKnown().isPresent) 1 else 0) +
                (if (financialTransactionEventToken.asKnown().isPresent) 1 else 0) +
                (if (financialTransactionToken.asKnown().isPresent) 1 else 0) +
                (if (cardToken.asKnown().isPresent) 1 else 0) +
                (if (descriptor.asKnown().isPresent) 1 else 0) +
                (if (eventSubtype.asKnown().isPresent) 1 else 0) +
                (if (loanTapeDate.asKnown().isPresent) 1 else 0)

        /**
         * Note: Inbound wire transfers are coming soon (availability varies by partner bank). The
         * WIRE category is a preview. To learn more, contact your customer success manager.
         */
        class TransactionCategory
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val ACH = of("ACH")

                @JvmField val WIRE = of("WIRE")

                @JvmField val STABLECOIN = of("STABLECOIN")

                @JvmField val INTRA_BANK = of("INTRA_BANK")

                @JvmField val BALANCE_OR_FUNDING = of("BALANCE_OR_FUNDING")

                @JvmField val FEE = of("FEE")

                @JvmField val REWARD = of("REWARD")

                @JvmField val ADJUSTMENT = of("ADJUSTMENT")

                @JvmField val DERECOGNITION = of("DERECOGNITION")

                @JvmField val DISPUTE = of("DISPUTE")

                @JvmField val CARD = of("CARD")

                @JvmField val EXTERNAL_ACH = of("EXTERNAL_ACH")

                @JvmField val EXTERNAL_CHECK = of("EXTERNAL_CHECK")

                @JvmField val EXTERNAL_FEDNOW = of("EXTERNAL_FEDNOW")

                @JvmField val EXTERNAL_RTP = of("EXTERNAL_RTP")

                @JvmField val EXTERNAL_STABLECOIN = of("EXTERNAL_STABLECOIN")

                @JvmField val EXTERNAL_TRANSFER = of("EXTERNAL_TRANSFER")

                @JvmField val EXTERNAL_WIRE = of("EXTERNAL_WIRE")

                @JvmField val MANAGEMENT_ADJUSTMENT = of("MANAGEMENT_ADJUSTMENT")

                @JvmField val MANAGEMENT_DISPUTE = of("MANAGEMENT_DISPUTE")

                @JvmField val MANAGEMENT_FEE = of("MANAGEMENT_FEE")

                @JvmField val MANAGEMENT_REWARD = of("MANAGEMENT_REWARD")

                @JvmField val MANAGEMENT_DISBURSEMENT = of("MANAGEMENT_DISBURSEMENT")

                @JvmField val HOLD = of("HOLD")

                @JvmField val PROGRAM_FUNDING = of("PROGRAM_FUNDING")

                @JvmField val PROGRAM_TRANSFER = of("PROGRAM_TRANSFER")

                @JvmStatic fun of(value: String) = TransactionCategory(JsonField.of(value))
            }

            /** An enum containing [TransactionCategory]'s known values. */
            enum class Known {
                ACH,
                WIRE,
                STABLECOIN,
                INTRA_BANK,
                BALANCE_OR_FUNDING,
                FEE,
                REWARD,
                ADJUSTMENT,
                DERECOGNITION,
                DISPUTE,
                CARD,
                EXTERNAL_ACH,
                EXTERNAL_CHECK,
                EXTERNAL_FEDNOW,
                EXTERNAL_RTP,
                EXTERNAL_STABLECOIN,
                EXTERNAL_TRANSFER,
                EXTERNAL_WIRE,
                MANAGEMENT_ADJUSTMENT,
                MANAGEMENT_DISPUTE,
                MANAGEMENT_FEE,
                MANAGEMENT_REWARD,
                MANAGEMENT_DISBURSEMENT,
                HOLD,
                PROGRAM_FUNDING,
                PROGRAM_TRANSFER,
            }

            /**
             * An enum containing [TransactionCategory]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [TransactionCategory] can contain an unknown value in a couple of
             * cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACH,
                WIRE,
                STABLECOIN,
                INTRA_BANK,
                BALANCE_OR_FUNDING,
                FEE,
                REWARD,
                ADJUSTMENT,
                DERECOGNITION,
                DISPUTE,
                CARD,
                EXTERNAL_ACH,
                EXTERNAL_CHECK,
                EXTERNAL_FEDNOW,
                EXTERNAL_RTP,
                EXTERNAL_STABLECOIN,
                EXTERNAL_TRANSFER,
                EXTERNAL_WIRE,
                MANAGEMENT_ADJUSTMENT,
                MANAGEMENT_DISPUTE,
                MANAGEMENT_FEE,
                MANAGEMENT_REWARD,
                MANAGEMENT_DISBURSEMENT,
                HOLD,
                PROGRAM_FUNDING,
                PROGRAM_TRANSFER,
                /**
                 * An enum member indicating that [TransactionCategory] was instantiated with an
                 * unknown value.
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
                    ACH -> Value.ACH
                    WIRE -> Value.WIRE
                    STABLECOIN -> Value.STABLECOIN
                    INTRA_BANK -> Value.INTRA_BANK
                    BALANCE_OR_FUNDING -> Value.BALANCE_OR_FUNDING
                    FEE -> Value.FEE
                    REWARD -> Value.REWARD
                    ADJUSTMENT -> Value.ADJUSTMENT
                    DERECOGNITION -> Value.DERECOGNITION
                    DISPUTE -> Value.DISPUTE
                    CARD -> Value.CARD
                    EXTERNAL_ACH -> Value.EXTERNAL_ACH
                    EXTERNAL_CHECK -> Value.EXTERNAL_CHECK
                    EXTERNAL_FEDNOW -> Value.EXTERNAL_FEDNOW
                    EXTERNAL_RTP -> Value.EXTERNAL_RTP
                    EXTERNAL_STABLECOIN -> Value.EXTERNAL_STABLECOIN
                    EXTERNAL_TRANSFER -> Value.EXTERNAL_TRANSFER
                    EXTERNAL_WIRE -> Value.EXTERNAL_WIRE
                    MANAGEMENT_ADJUSTMENT -> Value.MANAGEMENT_ADJUSTMENT
                    MANAGEMENT_DISPUTE -> Value.MANAGEMENT_DISPUTE
                    MANAGEMENT_FEE -> Value.MANAGEMENT_FEE
                    MANAGEMENT_REWARD -> Value.MANAGEMENT_REWARD
                    MANAGEMENT_DISBURSEMENT -> Value.MANAGEMENT_DISBURSEMENT
                    HOLD -> Value.HOLD
                    PROGRAM_FUNDING -> Value.PROGRAM_FUNDING
                    PROGRAM_TRANSFER -> Value.PROGRAM_TRANSFER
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
                    ACH -> Known.ACH
                    WIRE -> Known.WIRE
                    STABLECOIN -> Known.STABLECOIN
                    INTRA_BANK -> Known.INTRA_BANK
                    BALANCE_OR_FUNDING -> Known.BALANCE_OR_FUNDING
                    FEE -> Known.FEE
                    REWARD -> Known.REWARD
                    ADJUSTMENT -> Known.ADJUSTMENT
                    DERECOGNITION -> Known.DERECOGNITION
                    DISPUTE -> Known.DISPUTE
                    CARD -> Known.CARD
                    EXTERNAL_ACH -> Known.EXTERNAL_ACH
                    EXTERNAL_CHECK -> Known.EXTERNAL_CHECK
                    EXTERNAL_FEDNOW -> Known.EXTERNAL_FEDNOW
                    EXTERNAL_RTP -> Known.EXTERNAL_RTP
                    EXTERNAL_STABLECOIN -> Known.EXTERNAL_STABLECOIN
                    EXTERNAL_TRANSFER -> Known.EXTERNAL_TRANSFER
                    EXTERNAL_WIRE -> Known.EXTERNAL_WIRE
                    MANAGEMENT_ADJUSTMENT -> Known.MANAGEMENT_ADJUSTMENT
                    MANAGEMENT_DISPUTE -> Known.MANAGEMENT_DISPUTE
                    MANAGEMENT_FEE -> Known.MANAGEMENT_FEE
                    MANAGEMENT_REWARD -> Known.MANAGEMENT_REWARD
                    MANAGEMENT_DISBURSEMENT -> Known.MANAGEMENT_DISBURSEMENT
                    HOLD -> Known.HOLD
                    PROGRAM_FUNDING -> Known.PROGRAM_FUNDING
                    PROGRAM_TRANSFER -> Known.PROGRAM_TRANSFER
                    else -> throw LithicInvalidDataException("Unknown TransactionCategory: $value")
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
            fun validate(): TransactionCategory = apply {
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

                return other is TransactionCategory && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class FinancialEventType
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val ACH_ORIGINATION_CANCELLED = of("ACH_ORIGINATION_CANCELLED")

                @JvmField val ACH_ORIGINATION_INITIATED = of("ACH_ORIGINATION_INITIATED")

                @JvmField val ACH_ORIGINATION_PROCESSED = of("ACH_ORIGINATION_PROCESSED")

                @JvmField val ACH_ORIGINATION_RELEASED = of("ACH_ORIGINATION_RELEASED")

                @JvmField val ACH_ORIGINATION_REJECTED = of("ACH_ORIGINATION_REJECTED")

                @JvmField val ACH_ORIGINATION_REVIEWED = of("ACH_ORIGINATION_REVIEWED")

                @JvmField val ACH_ORIGINATION_SETTLED = of("ACH_ORIGINATION_SETTLED")

                @JvmField val ACH_ORIGINATION_SUBMITTED = of("ACH_ORIGINATION_SUBMITTED")

                @JvmField val ACH_RECEIPT_PROCESSED = of("ACH_RECEIPT_PROCESSED")

                @JvmField val ACH_RECEIPT_RELEASED = of("ACH_RECEIPT_RELEASED")

                @JvmField val ACH_RECEIPT_SETTLED = of("ACH_RECEIPT_SETTLED")

                @JvmField val ACH_RETURN_INITIATED = of("ACH_RETURN_INITIATED")

                @JvmField val ACH_RETURN_PROCESSED = of("ACH_RETURN_PROCESSED")

                @JvmField val ACH_RETURN_REJECTED = of("ACH_RETURN_REJECTED")

                @JvmField val ACH_RETURN_SETTLED = of("ACH_RETURN_SETTLED")

                @JvmField val AUTHORIZATION = of("AUTHORIZATION")

                @JvmField val AUTHORIZATION_ADVICE = of("AUTHORIZATION_ADVICE")

                @JvmField val AUTHORIZATION_EXPIRY = of("AUTHORIZATION_EXPIRY")

                @JvmField val AUTHORIZATION_REVERSAL = of("AUTHORIZATION_REVERSAL")

                @JvmField val BALANCE_INQUIRY = of("BALANCE_INQUIRY")

                @JvmField val BILLING_ERROR = of("BILLING_ERROR")

                @JvmField val BILLING_ERROR_REVERSAL = of("BILLING_ERROR_REVERSAL")

                @JvmField val CARD_TO_CARD = of("CARD_TO_CARD")

                @JvmField val CASH_BACK = of("CASH_BACK")

                @JvmField val CASH_BACK_REVERSAL = of("CASH_BACK_REVERSAL")

                @JvmField val CLEARING = of("CLEARING")

                @JvmField val COLLECTION = of("COLLECTION")

                @JvmField val CORRECTION_CREDIT = of("CORRECTION_CREDIT")

                @JvmField val CORRECTION_DEBIT = of("CORRECTION_DEBIT")

                @JvmField val CREDIT_AUTHORIZATION = of("CREDIT_AUTHORIZATION")

                @JvmField val CREDIT_AUTHORIZATION_ADVICE = of("CREDIT_AUTHORIZATION_ADVICE")

                @JvmField val CURRENCY_CONVERSION = of("CURRENCY_CONVERSION")

                @JvmField val CURRENCY_CONVERSION_REVERSAL = of("CURRENCY_CONVERSION_REVERSAL")

                @JvmField val DISPUTE_WON = of("DISPUTE_WON")

                @JvmField val EXTERNAL_ACH_CANCELED = of("EXTERNAL_ACH_CANCELED")

                @JvmField val EXTERNAL_ACH_INITIATED = of("EXTERNAL_ACH_INITIATED")

                @JvmField val EXTERNAL_ACH_RELEASED = of("EXTERNAL_ACH_RELEASED")

                @JvmField val EXTERNAL_ACH_REVERSED = of("EXTERNAL_ACH_REVERSED")

                @JvmField val EXTERNAL_ACH_SETTLED = of("EXTERNAL_ACH_SETTLED")

                @JvmField val EXTERNAL_CHECK_CANCELED = of("EXTERNAL_CHECK_CANCELED")

                @JvmField val EXTERNAL_CHECK_INITIATED = of("EXTERNAL_CHECK_INITIATED")

                @JvmField val EXTERNAL_CHECK_RELEASED = of("EXTERNAL_CHECK_RELEASED")

                @JvmField val EXTERNAL_CHECK_REVERSED = of("EXTERNAL_CHECK_REVERSED")

                @JvmField val EXTERNAL_CHECK_SETTLED = of("EXTERNAL_CHECK_SETTLED")

                @JvmField val EXTERNAL_FEDNOW_CANCELED = of("EXTERNAL_FEDNOW_CANCELED")

                @JvmField val EXTERNAL_FEDNOW_INITIATED = of("EXTERNAL_FEDNOW_INITIATED")

                @JvmField val EXTERNAL_FEDNOW_RELEASED = of("EXTERNAL_FEDNOW_RELEASED")

                @JvmField val EXTERNAL_FEDNOW_REVERSED = of("EXTERNAL_FEDNOW_REVERSED")

                @JvmField val EXTERNAL_FEDNOW_SETTLED = of("EXTERNAL_FEDNOW_SETTLED")

                @JvmField val EXTERNAL_INTEREST_EARNED = of("EXTERNAL_INTEREST_EARNED")

                @JvmField
                val EXTERNAL_INTEREST_EARNED_REVERSAL = of("EXTERNAL_INTEREST_EARNED_REVERSAL")

                @JvmField val EXTERNAL_RTP_CANCELED = of("EXTERNAL_RTP_CANCELED")

                @JvmField val EXTERNAL_RTP_INITIATED = of("EXTERNAL_RTP_INITIATED")

                @JvmField val EXTERNAL_RTP_RELEASED = of("EXTERNAL_RTP_RELEASED")

                @JvmField val EXTERNAL_RTP_REVERSED = of("EXTERNAL_RTP_REVERSED")

                @JvmField val EXTERNAL_RTP_SETTLED = of("EXTERNAL_RTP_SETTLED")

                @JvmField val EXTERNAL_STABLECOIN_CANCELED = of("EXTERNAL_STABLECOIN_CANCELED")

                @JvmField val EXTERNAL_STABLECOIN_INITIATED = of("EXTERNAL_STABLECOIN_INITIATED")

                @JvmField val EXTERNAL_STABLECOIN_RELEASED = of("EXTERNAL_STABLECOIN_RELEASED")

                @JvmField val EXTERNAL_STABLECOIN_REVERSED = of("EXTERNAL_STABLECOIN_REVERSED")

                @JvmField val EXTERNAL_STABLECOIN_SETTLED = of("EXTERNAL_STABLECOIN_SETTLED")

                @JvmField val EXTERNAL_TRANSFER_CANCELED = of("EXTERNAL_TRANSFER_CANCELED")

                @JvmField val EXTERNAL_TRANSFER_INITIATED = of("EXTERNAL_TRANSFER_INITIATED")

                @JvmField val EXTERNAL_TRANSFER_RELEASED = of("EXTERNAL_TRANSFER_RELEASED")

                @JvmField val EXTERNAL_TRANSFER_REVERSED = of("EXTERNAL_TRANSFER_REVERSED")

                @JvmField val EXTERNAL_TRANSFER_SETTLED = of("EXTERNAL_TRANSFER_SETTLED")

                @JvmField val EXTERNAL_WIRE_CANCELED = of("EXTERNAL_WIRE_CANCELED")

                @JvmField val EXTERNAL_WIRE_INITIATED = of("EXTERNAL_WIRE_INITIATED")

                @JvmField val EXTERNAL_WIRE_RELEASED = of("EXTERNAL_WIRE_RELEASED")

                @JvmField val EXTERNAL_WIRE_REVERSED = of("EXTERNAL_WIRE_REVERSED")

                @JvmField val EXTERNAL_WIRE_SETTLED = of("EXTERNAL_WIRE_SETTLED")

                @JvmField val FEE = of("FEE")

                @JvmField val FEE_REVERSAL = of("FEE_REVERSAL")

                @JvmField val FINANCIAL_AUTHORIZATION = of("FINANCIAL_AUTHORIZATION")

                @JvmField val FINANCIAL_CREDIT_AUTHORIZATION = of("FINANCIAL_CREDIT_AUTHORIZATION")

                @JvmField val INSTALLMENT_FEE = of("INSTALLMENT_FEE")

                @JvmField val INSTALLMENT_FEE_REVERSAL = of("INSTALLMENT_FEE_REVERSAL")

                @JvmField val INTEREST = of("INTEREST")

                @JvmField val INTEREST_REVERSAL = of("INTEREST_REVERSAL")

                @JvmField val INTERNAL_ADJUSTMENT = of("INTERNAL_ADJUSTMENT")

                @JvmField val INTRA_BANK_CANCELED = of("INTRA_BANK_CANCELED")

                @JvmField val INTRA_BANK_INITIATED = of("INTRA_BANK_INITIATED")

                @JvmField val INTRA_BANK_SETTLED = of("INTRA_BANK_SETTLED")

                @JvmField val LATE_PAYMENT = of("LATE_PAYMENT")

                @JvmField val LATE_PAYMENT_REVERSAL = of("LATE_PAYMENT_REVERSAL")

                @JvmField val LOSS_WRITE_OFF = of("LOSS_WRITE_OFF")

                @JvmField val PROVISIONAL_CREDIT = of("PROVISIONAL_CREDIT")

                @JvmField val PROVISIONAL_CREDIT_REVERSAL = of("PROVISIONAL_CREDIT_REVERSAL")

                @JvmField val SERVICE = of("SERVICE")

                @JvmField val RETURN = of("RETURN")

                @JvmField val RETURN_REVERSAL = of("RETURN_REVERSAL")

                @JvmField val TRANSFER = of("TRANSFER")

                @JvmField val TRANSFER_INSUFFICIENT_FUNDS = of("TRANSFER_INSUFFICIENT_FUNDS")

                @JvmField val RETURNED_PAYMENT = of("RETURNED_PAYMENT")

                @JvmField val RETURNED_PAYMENT_REVERSAL = of("RETURNED_PAYMENT_REVERSAL")

                @JvmField val LITHIC_NETWORK_PAYMENT = of("LITHIC_NETWORK_PAYMENT")

                @JvmField val LITHIC_PROGRAM_TRANSFER = of("LITHIC_PROGRAM_TRANSFER")

                @JvmField val BANK_PROGRAM_TRANSFER = of("BANK_PROGRAM_TRANSFER")

                @JvmField val ANNUAL = of("ANNUAL")

                @JvmField val ANNUAL_REVERSAL = of("ANNUAL_REVERSAL")

                @JvmField val QUARTERLY = of("QUARTERLY")

                @JvmField val QUARTERLY_REVERSAL = of("QUARTERLY_REVERSAL")

                @JvmField val MONTHLY = of("MONTHLY")

                @JvmField val MONTHLY_REVERSAL = of("MONTHLY_REVERSAL")

                @JvmField val ACCOUNT_TO_ACCOUNT = of("ACCOUNT_TO_ACCOUNT")

                @JvmField val STABLECOIN_RECEIVED = of("STABLECOIN_RECEIVED")

                @JvmField val STABLECOIN_INITIATED = of("STABLECOIN_INITIATED")

                @JvmField val STABLECOIN_REVIEWED = of("STABLECOIN_REVIEWED")

                @JvmField val STABLECOIN_SENT = of("STABLECOIN_SENT")

                @JvmField val STABLECOIN_SETTLED = of("STABLECOIN_SETTLED")

                @JvmField val STABLECOIN_REJECTED = of("STABLECOIN_REJECTED")

                @JvmField val INSTANCE_TO_INSTANCE = of("INSTANCE_TO_INSTANCE")

                @JvmStatic fun of(value: String) = FinancialEventType(JsonField.of(value))
            }

            /** An enum containing [FinancialEventType]'s known values. */
            enum class Known {
                ACH_ORIGINATION_CANCELLED,
                ACH_ORIGINATION_INITIATED,
                ACH_ORIGINATION_PROCESSED,
                ACH_ORIGINATION_RELEASED,
                ACH_ORIGINATION_REJECTED,
                ACH_ORIGINATION_REVIEWED,
                ACH_ORIGINATION_SETTLED,
                ACH_ORIGINATION_SUBMITTED,
                ACH_RECEIPT_PROCESSED,
                ACH_RECEIPT_RELEASED,
                ACH_RECEIPT_SETTLED,
                ACH_RETURN_INITIATED,
                ACH_RETURN_PROCESSED,
                ACH_RETURN_REJECTED,
                ACH_RETURN_SETTLED,
                AUTHORIZATION,
                AUTHORIZATION_ADVICE,
                AUTHORIZATION_EXPIRY,
                AUTHORIZATION_REVERSAL,
                BALANCE_INQUIRY,
                BILLING_ERROR,
                BILLING_ERROR_REVERSAL,
                CARD_TO_CARD,
                CASH_BACK,
                CASH_BACK_REVERSAL,
                CLEARING,
                COLLECTION,
                CORRECTION_CREDIT,
                CORRECTION_DEBIT,
                CREDIT_AUTHORIZATION,
                CREDIT_AUTHORIZATION_ADVICE,
                CURRENCY_CONVERSION,
                CURRENCY_CONVERSION_REVERSAL,
                DISPUTE_WON,
                EXTERNAL_ACH_CANCELED,
                EXTERNAL_ACH_INITIATED,
                EXTERNAL_ACH_RELEASED,
                EXTERNAL_ACH_REVERSED,
                EXTERNAL_ACH_SETTLED,
                EXTERNAL_CHECK_CANCELED,
                EXTERNAL_CHECK_INITIATED,
                EXTERNAL_CHECK_RELEASED,
                EXTERNAL_CHECK_REVERSED,
                EXTERNAL_CHECK_SETTLED,
                EXTERNAL_FEDNOW_CANCELED,
                EXTERNAL_FEDNOW_INITIATED,
                EXTERNAL_FEDNOW_RELEASED,
                EXTERNAL_FEDNOW_REVERSED,
                EXTERNAL_FEDNOW_SETTLED,
                EXTERNAL_INTEREST_EARNED,
                EXTERNAL_INTEREST_EARNED_REVERSAL,
                EXTERNAL_RTP_CANCELED,
                EXTERNAL_RTP_INITIATED,
                EXTERNAL_RTP_RELEASED,
                EXTERNAL_RTP_REVERSED,
                EXTERNAL_RTP_SETTLED,
                EXTERNAL_STABLECOIN_CANCELED,
                EXTERNAL_STABLECOIN_INITIATED,
                EXTERNAL_STABLECOIN_RELEASED,
                EXTERNAL_STABLECOIN_REVERSED,
                EXTERNAL_STABLECOIN_SETTLED,
                EXTERNAL_TRANSFER_CANCELED,
                EXTERNAL_TRANSFER_INITIATED,
                EXTERNAL_TRANSFER_RELEASED,
                EXTERNAL_TRANSFER_REVERSED,
                EXTERNAL_TRANSFER_SETTLED,
                EXTERNAL_WIRE_CANCELED,
                EXTERNAL_WIRE_INITIATED,
                EXTERNAL_WIRE_RELEASED,
                EXTERNAL_WIRE_REVERSED,
                EXTERNAL_WIRE_SETTLED,
                FEE,
                FEE_REVERSAL,
                FINANCIAL_AUTHORIZATION,
                FINANCIAL_CREDIT_AUTHORIZATION,
                INSTALLMENT_FEE,
                INSTALLMENT_FEE_REVERSAL,
                INTEREST,
                INTEREST_REVERSAL,
                INTERNAL_ADJUSTMENT,
                INTRA_BANK_CANCELED,
                INTRA_BANK_INITIATED,
                INTRA_BANK_SETTLED,
                LATE_PAYMENT,
                LATE_PAYMENT_REVERSAL,
                LOSS_WRITE_OFF,
                PROVISIONAL_CREDIT,
                PROVISIONAL_CREDIT_REVERSAL,
                SERVICE,
                RETURN,
                RETURN_REVERSAL,
                TRANSFER,
                TRANSFER_INSUFFICIENT_FUNDS,
                RETURNED_PAYMENT,
                RETURNED_PAYMENT_REVERSAL,
                LITHIC_NETWORK_PAYMENT,
                LITHIC_PROGRAM_TRANSFER,
                BANK_PROGRAM_TRANSFER,
                ANNUAL,
                ANNUAL_REVERSAL,
                QUARTERLY,
                QUARTERLY_REVERSAL,
                MONTHLY,
                MONTHLY_REVERSAL,
                ACCOUNT_TO_ACCOUNT,
                STABLECOIN_RECEIVED,
                STABLECOIN_INITIATED,
                STABLECOIN_REVIEWED,
                STABLECOIN_SENT,
                STABLECOIN_SETTLED,
                STABLECOIN_REJECTED,
                INSTANCE_TO_INSTANCE,
            }

            /**
             * An enum containing [FinancialEventType]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [FinancialEventType] can contain an unknown value in a couple of
             * cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ACH_ORIGINATION_CANCELLED,
                ACH_ORIGINATION_INITIATED,
                ACH_ORIGINATION_PROCESSED,
                ACH_ORIGINATION_RELEASED,
                ACH_ORIGINATION_REJECTED,
                ACH_ORIGINATION_REVIEWED,
                ACH_ORIGINATION_SETTLED,
                ACH_ORIGINATION_SUBMITTED,
                ACH_RECEIPT_PROCESSED,
                ACH_RECEIPT_RELEASED,
                ACH_RECEIPT_SETTLED,
                ACH_RETURN_INITIATED,
                ACH_RETURN_PROCESSED,
                ACH_RETURN_REJECTED,
                ACH_RETURN_SETTLED,
                AUTHORIZATION,
                AUTHORIZATION_ADVICE,
                AUTHORIZATION_EXPIRY,
                AUTHORIZATION_REVERSAL,
                BALANCE_INQUIRY,
                BILLING_ERROR,
                BILLING_ERROR_REVERSAL,
                CARD_TO_CARD,
                CASH_BACK,
                CASH_BACK_REVERSAL,
                CLEARING,
                COLLECTION,
                CORRECTION_CREDIT,
                CORRECTION_DEBIT,
                CREDIT_AUTHORIZATION,
                CREDIT_AUTHORIZATION_ADVICE,
                CURRENCY_CONVERSION,
                CURRENCY_CONVERSION_REVERSAL,
                DISPUTE_WON,
                EXTERNAL_ACH_CANCELED,
                EXTERNAL_ACH_INITIATED,
                EXTERNAL_ACH_RELEASED,
                EXTERNAL_ACH_REVERSED,
                EXTERNAL_ACH_SETTLED,
                EXTERNAL_CHECK_CANCELED,
                EXTERNAL_CHECK_INITIATED,
                EXTERNAL_CHECK_RELEASED,
                EXTERNAL_CHECK_REVERSED,
                EXTERNAL_CHECK_SETTLED,
                EXTERNAL_FEDNOW_CANCELED,
                EXTERNAL_FEDNOW_INITIATED,
                EXTERNAL_FEDNOW_RELEASED,
                EXTERNAL_FEDNOW_REVERSED,
                EXTERNAL_FEDNOW_SETTLED,
                EXTERNAL_INTEREST_EARNED,
                EXTERNAL_INTEREST_EARNED_REVERSAL,
                EXTERNAL_RTP_CANCELED,
                EXTERNAL_RTP_INITIATED,
                EXTERNAL_RTP_RELEASED,
                EXTERNAL_RTP_REVERSED,
                EXTERNAL_RTP_SETTLED,
                EXTERNAL_STABLECOIN_CANCELED,
                EXTERNAL_STABLECOIN_INITIATED,
                EXTERNAL_STABLECOIN_RELEASED,
                EXTERNAL_STABLECOIN_REVERSED,
                EXTERNAL_STABLECOIN_SETTLED,
                EXTERNAL_TRANSFER_CANCELED,
                EXTERNAL_TRANSFER_INITIATED,
                EXTERNAL_TRANSFER_RELEASED,
                EXTERNAL_TRANSFER_REVERSED,
                EXTERNAL_TRANSFER_SETTLED,
                EXTERNAL_WIRE_CANCELED,
                EXTERNAL_WIRE_INITIATED,
                EXTERNAL_WIRE_RELEASED,
                EXTERNAL_WIRE_REVERSED,
                EXTERNAL_WIRE_SETTLED,
                FEE,
                FEE_REVERSAL,
                FINANCIAL_AUTHORIZATION,
                FINANCIAL_CREDIT_AUTHORIZATION,
                INSTALLMENT_FEE,
                INSTALLMENT_FEE_REVERSAL,
                INTEREST,
                INTEREST_REVERSAL,
                INTERNAL_ADJUSTMENT,
                INTRA_BANK_CANCELED,
                INTRA_BANK_INITIATED,
                INTRA_BANK_SETTLED,
                LATE_PAYMENT,
                LATE_PAYMENT_REVERSAL,
                LOSS_WRITE_OFF,
                PROVISIONAL_CREDIT,
                PROVISIONAL_CREDIT_REVERSAL,
                SERVICE,
                RETURN,
                RETURN_REVERSAL,
                TRANSFER,
                TRANSFER_INSUFFICIENT_FUNDS,
                RETURNED_PAYMENT,
                RETURNED_PAYMENT_REVERSAL,
                LITHIC_NETWORK_PAYMENT,
                LITHIC_PROGRAM_TRANSFER,
                BANK_PROGRAM_TRANSFER,
                ANNUAL,
                ANNUAL_REVERSAL,
                QUARTERLY,
                QUARTERLY_REVERSAL,
                MONTHLY,
                MONTHLY_REVERSAL,
                ACCOUNT_TO_ACCOUNT,
                STABLECOIN_RECEIVED,
                STABLECOIN_INITIATED,
                STABLECOIN_REVIEWED,
                STABLECOIN_SENT,
                STABLECOIN_SETTLED,
                STABLECOIN_REJECTED,
                INSTANCE_TO_INSTANCE,
                /**
                 * An enum member indicating that [FinancialEventType] was instantiated with an
                 * unknown value.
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
                    ACH_ORIGINATION_CANCELLED -> Value.ACH_ORIGINATION_CANCELLED
                    ACH_ORIGINATION_INITIATED -> Value.ACH_ORIGINATION_INITIATED
                    ACH_ORIGINATION_PROCESSED -> Value.ACH_ORIGINATION_PROCESSED
                    ACH_ORIGINATION_RELEASED -> Value.ACH_ORIGINATION_RELEASED
                    ACH_ORIGINATION_REJECTED -> Value.ACH_ORIGINATION_REJECTED
                    ACH_ORIGINATION_REVIEWED -> Value.ACH_ORIGINATION_REVIEWED
                    ACH_ORIGINATION_SETTLED -> Value.ACH_ORIGINATION_SETTLED
                    ACH_ORIGINATION_SUBMITTED -> Value.ACH_ORIGINATION_SUBMITTED
                    ACH_RECEIPT_PROCESSED -> Value.ACH_RECEIPT_PROCESSED
                    ACH_RECEIPT_RELEASED -> Value.ACH_RECEIPT_RELEASED
                    ACH_RECEIPT_SETTLED -> Value.ACH_RECEIPT_SETTLED
                    ACH_RETURN_INITIATED -> Value.ACH_RETURN_INITIATED
                    ACH_RETURN_PROCESSED -> Value.ACH_RETURN_PROCESSED
                    ACH_RETURN_REJECTED -> Value.ACH_RETURN_REJECTED
                    ACH_RETURN_SETTLED -> Value.ACH_RETURN_SETTLED
                    AUTHORIZATION -> Value.AUTHORIZATION
                    AUTHORIZATION_ADVICE -> Value.AUTHORIZATION_ADVICE
                    AUTHORIZATION_EXPIRY -> Value.AUTHORIZATION_EXPIRY
                    AUTHORIZATION_REVERSAL -> Value.AUTHORIZATION_REVERSAL
                    BALANCE_INQUIRY -> Value.BALANCE_INQUIRY
                    BILLING_ERROR -> Value.BILLING_ERROR
                    BILLING_ERROR_REVERSAL -> Value.BILLING_ERROR_REVERSAL
                    CARD_TO_CARD -> Value.CARD_TO_CARD
                    CASH_BACK -> Value.CASH_BACK
                    CASH_BACK_REVERSAL -> Value.CASH_BACK_REVERSAL
                    CLEARING -> Value.CLEARING
                    COLLECTION -> Value.COLLECTION
                    CORRECTION_CREDIT -> Value.CORRECTION_CREDIT
                    CORRECTION_DEBIT -> Value.CORRECTION_DEBIT
                    CREDIT_AUTHORIZATION -> Value.CREDIT_AUTHORIZATION
                    CREDIT_AUTHORIZATION_ADVICE -> Value.CREDIT_AUTHORIZATION_ADVICE
                    CURRENCY_CONVERSION -> Value.CURRENCY_CONVERSION
                    CURRENCY_CONVERSION_REVERSAL -> Value.CURRENCY_CONVERSION_REVERSAL
                    DISPUTE_WON -> Value.DISPUTE_WON
                    EXTERNAL_ACH_CANCELED -> Value.EXTERNAL_ACH_CANCELED
                    EXTERNAL_ACH_INITIATED -> Value.EXTERNAL_ACH_INITIATED
                    EXTERNAL_ACH_RELEASED -> Value.EXTERNAL_ACH_RELEASED
                    EXTERNAL_ACH_REVERSED -> Value.EXTERNAL_ACH_REVERSED
                    EXTERNAL_ACH_SETTLED -> Value.EXTERNAL_ACH_SETTLED
                    EXTERNAL_CHECK_CANCELED -> Value.EXTERNAL_CHECK_CANCELED
                    EXTERNAL_CHECK_INITIATED -> Value.EXTERNAL_CHECK_INITIATED
                    EXTERNAL_CHECK_RELEASED -> Value.EXTERNAL_CHECK_RELEASED
                    EXTERNAL_CHECK_REVERSED -> Value.EXTERNAL_CHECK_REVERSED
                    EXTERNAL_CHECK_SETTLED -> Value.EXTERNAL_CHECK_SETTLED
                    EXTERNAL_FEDNOW_CANCELED -> Value.EXTERNAL_FEDNOW_CANCELED
                    EXTERNAL_FEDNOW_INITIATED -> Value.EXTERNAL_FEDNOW_INITIATED
                    EXTERNAL_FEDNOW_RELEASED -> Value.EXTERNAL_FEDNOW_RELEASED
                    EXTERNAL_FEDNOW_REVERSED -> Value.EXTERNAL_FEDNOW_REVERSED
                    EXTERNAL_FEDNOW_SETTLED -> Value.EXTERNAL_FEDNOW_SETTLED
                    EXTERNAL_INTEREST_EARNED -> Value.EXTERNAL_INTEREST_EARNED
                    EXTERNAL_INTEREST_EARNED_REVERSAL -> Value.EXTERNAL_INTEREST_EARNED_REVERSAL
                    EXTERNAL_RTP_CANCELED -> Value.EXTERNAL_RTP_CANCELED
                    EXTERNAL_RTP_INITIATED -> Value.EXTERNAL_RTP_INITIATED
                    EXTERNAL_RTP_RELEASED -> Value.EXTERNAL_RTP_RELEASED
                    EXTERNAL_RTP_REVERSED -> Value.EXTERNAL_RTP_REVERSED
                    EXTERNAL_RTP_SETTLED -> Value.EXTERNAL_RTP_SETTLED
                    EXTERNAL_STABLECOIN_CANCELED -> Value.EXTERNAL_STABLECOIN_CANCELED
                    EXTERNAL_STABLECOIN_INITIATED -> Value.EXTERNAL_STABLECOIN_INITIATED
                    EXTERNAL_STABLECOIN_RELEASED -> Value.EXTERNAL_STABLECOIN_RELEASED
                    EXTERNAL_STABLECOIN_REVERSED -> Value.EXTERNAL_STABLECOIN_REVERSED
                    EXTERNAL_STABLECOIN_SETTLED -> Value.EXTERNAL_STABLECOIN_SETTLED
                    EXTERNAL_TRANSFER_CANCELED -> Value.EXTERNAL_TRANSFER_CANCELED
                    EXTERNAL_TRANSFER_INITIATED -> Value.EXTERNAL_TRANSFER_INITIATED
                    EXTERNAL_TRANSFER_RELEASED -> Value.EXTERNAL_TRANSFER_RELEASED
                    EXTERNAL_TRANSFER_REVERSED -> Value.EXTERNAL_TRANSFER_REVERSED
                    EXTERNAL_TRANSFER_SETTLED -> Value.EXTERNAL_TRANSFER_SETTLED
                    EXTERNAL_WIRE_CANCELED -> Value.EXTERNAL_WIRE_CANCELED
                    EXTERNAL_WIRE_INITIATED -> Value.EXTERNAL_WIRE_INITIATED
                    EXTERNAL_WIRE_RELEASED -> Value.EXTERNAL_WIRE_RELEASED
                    EXTERNAL_WIRE_REVERSED -> Value.EXTERNAL_WIRE_REVERSED
                    EXTERNAL_WIRE_SETTLED -> Value.EXTERNAL_WIRE_SETTLED
                    FEE -> Value.FEE
                    FEE_REVERSAL -> Value.FEE_REVERSAL
                    FINANCIAL_AUTHORIZATION -> Value.FINANCIAL_AUTHORIZATION
                    FINANCIAL_CREDIT_AUTHORIZATION -> Value.FINANCIAL_CREDIT_AUTHORIZATION
                    INSTALLMENT_FEE -> Value.INSTALLMENT_FEE
                    INSTALLMENT_FEE_REVERSAL -> Value.INSTALLMENT_FEE_REVERSAL
                    INTEREST -> Value.INTEREST
                    INTEREST_REVERSAL -> Value.INTEREST_REVERSAL
                    INTERNAL_ADJUSTMENT -> Value.INTERNAL_ADJUSTMENT
                    INTRA_BANK_CANCELED -> Value.INTRA_BANK_CANCELED
                    INTRA_BANK_INITIATED -> Value.INTRA_BANK_INITIATED
                    INTRA_BANK_SETTLED -> Value.INTRA_BANK_SETTLED
                    LATE_PAYMENT -> Value.LATE_PAYMENT
                    LATE_PAYMENT_REVERSAL -> Value.LATE_PAYMENT_REVERSAL
                    LOSS_WRITE_OFF -> Value.LOSS_WRITE_OFF
                    PROVISIONAL_CREDIT -> Value.PROVISIONAL_CREDIT
                    PROVISIONAL_CREDIT_REVERSAL -> Value.PROVISIONAL_CREDIT_REVERSAL
                    SERVICE -> Value.SERVICE
                    RETURN -> Value.RETURN
                    RETURN_REVERSAL -> Value.RETURN_REVERSAL
                    TRANSFER -> Value.TRANSFER
                    TRANSFER_INSUFFICIENT_FUNDS -> Value.TRANSFER_INSUFFICIENT_FUNDS
                    RETURNED_PAYMENT -> Value.RETURNED_PAYMENT
                    RETURNED_PAYMENT_REVERSAL -> Value.RETURNED_PAYMENT_REVERSAL
                    LITHIC_NETWORK_PAYMENT -> Value.LITHIC_NETWORK_PAYMENT
                    LITHIC_PROGRAM_TRANSFER -> Value.LITHIC_PROGRAM_TRANSFER
                    BANK_PROGRAM_TRANSFER -> Value.BANK_PROGRAM_TRANSFER
                    ANNUAL -> Value.ANNUAL
                    ANNUAL_REVERSAL -> Value.ANNUAL_REVERSAL
                    QUARTERLY -> Value.QUARTERLY
                    QUARTERLY_REVERSAL -> Value.QUARTERLY_REVERSAL
                    MONTHLY -> Value.MONTHLY
                    MONTHLY_REVERSAL -> Value.MONTHLY_REVERSAL
                    ACCOUNT_TO_ACCOUNT -> Value.ACCOUNT_TO_ACCOUNT
                    STABLECOIN_RECEIVED -> Value.STABLECOIN_RECEIVED
                    STABLECOIN_INITIATED -> Value.STABLECOIN_INITIATED
                    STABLECOIN_REVIEWED -> Value.STABLECOIN_REVIEWED
                    STABLECOIN_SENT -> Value.STABLECOIN_SENT
                    STABLECOIN_SETTLED -> Value.STABLECOIN_SETTLED
                    STABLECOIN_REJECTED -> Value.STABLECOIN_REJECTED
                    INSTANCE_TO_INSTANCE -> Value.INSTANCE_TO_INSTANCE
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
                    ACH_ORIGINATION_CANCELLED -> Known.ACH_ORIGINATION_CANCELLED
                    ACH_ORIGINATION_INITIATED -> Known.ACH_ORIGINATION_INITIATED
                    ACH_ORIGINATION_PROCESSED -> Known.ACH_ORIGINATION_PROCESSED
                    ACH_ORIGINATION_RELEASED -> Known.ACH_ORIGINATION_RELEASED
                    ACH_ORIGINATION_REJECTED -> Known.ACH_ORIGINATION_REJECTED
                    ACH_ORIGINATION_REVIEWED -> Known.ACH_ORIGINATION_REVIEWED
                    ACH_ORIGINATION_SETTLED -> Known.ACH_ORIGINATION_SETTLED
                    ACH_ORIGINATION_SUBMITTED -> Known.ACH_ORIGINATION_SUBMITTED
                    ACH_RECEIPT_PROCESSED -> Known.ACH_RECEIPT_PROCESSED
                    ACH_RECEIPT_RELEASED -> Known.ACH_RECEIPT_RELEASED
                    ACH_RECEIPT_SETTLED -> Known.ACH_RECEIPT_SETTLED
                    ACH_RETURN_INITIATED -> Known.ACH_RETURN_INITIATED
                    ACH_RETURN_PROCESSED -> Known.ACH_RETURN_PROCESSED
                    ACH_RETURN_REJECTED -> Known.ACH_RETURN_REJECTED
                    ACH_RETURN_SETTLED -> Known.ACH_RETURN_SETTLED
                    AUTHORIZATION -> Known.AUTHORIZATION
                    AUTHORIZATION_ADVICE -> Known.AUTHORIZATION_ADVICE
                    AUTHORIZATION_EXPIRY -> Known.AUTHORIZATION_EXPIRY
                    AUTHORIZATION_REVERSAL -> Known.AUTHORIZATION_REVERSAL
                    BALANCE_INQUIRY -> Known.BALANCE_INQUIRY
                    BILLING_ERROR -> Known.BILLING_ERROR
                    BILLING_ERROR_REVERSAL -> Known.BILLING_ERROR_REVERSAL
                    CARD_TO_CARD -> Known.CARD_TO_CARD
                    CASH_BACK -> Known.CASH_BACK
                    CASH_BACK_REVERSAL -> Known.CASH_BACK_REVERSAL
                    CLEARING -> Known.CLEARING
                    COLLECTION -> Known.COLLECTION
                    CORRECTION_CREDIT -> Known.CORRECTION_CREDIT
                    CORRECTION_DEBIT -> Known.CORRECTION_DEBIT
                    CREDIT_AUTHORIZATION -> Known.CREDIT_AUTHORIZATION
                    CREDIT_AUTHORIZATION_ADVICE -> Known.CREDIT_AUTHORIZATION_ADVICE
                    CURRENCY_CONVERSION -> Known.CURRENCY_CONVERSION
                    CURRENCY_CONVERSION_REVERSAL -> Known.CURRENCY_CONVERSION_REVERSAL
                    DISPUTE_WON -> Known.DISPUTE_WON
                    EXTERNAL_ACH_CANCELED -> Known.EXTERNAL_ACH_CANCELED
                    EXTERNAL_ACH_INITIATED -> Known.EXTERNAL_ACH_INITIATED
                    EXTERNAL_ACH_RELEASED -> Known.EXTERNAL_ACH_RELEASED
                    EXTERNAL_ACH_REVERSED -> Known.EXTERNAL_ACH_REVERSED
                    EXTERNAL_ACH_SETTLED -> Known.EXTERNAL_ACH_SETTLED
                    EXTERNAL_CHECK_CANCELED -> Known.EXTERNAL_CHECK_CANCELED
                    EXTERNAL_CHECK_INITIATED -> Known.EXTERNAL_CHECK_INITIATED
                    EXTERNAL_CHECK_RELEASED -> Known.EXTERNAL_CHECK_RELEASED
                    EXTERNAL_CHECK_REVERSED -> Known.EXTERNAL_CHECK_REVERSED
                    EXTERNAL_CHECK_SETTLED -> Known.EXTERNAL_CHECK_SETTLED
                    EXTERNAL_FEDNOW_CANCELED -> Known.EXTERNAL_FEDNOW_CANCELED
                    EXTERNAL_FEDNOW_INITIATED -> Known.EXTERNAL_FEDNOW_INITIATED
                    EXTERNAL_FEDNOW_RELEASED -> Known.EXTERNAL_FEDNOW_RELEASED
                    EXTERNAL_FEDNOW_REVERSED -> Known.EXTERNAL_FEDNOW_REVERSED
                    EXTERNAL_FEDNOW_SETTLED -> Known.EXTERNAL_FEDNOW_SETTLED
                    EXTERNAL_INTEREST_EARNED -> Known.EXTERNAL_INTEREST_EARNED
                    EXTERNAL_INTEREST_EARNED_REVERSAL -> Known.EXTERNAL_INTEREST_EARNED_REVERSAL
                    EXTERNAL_RTP_CANCELED -> Known.EXTERNAL_RTP_CANCELED
                    EXTERNAL_RTP_INITIATED -> Known.EXTERNAL_RTP_INITIATED
                    EXTERNAL_RTP_RELEASED -> Known.EXTERNAL_RTP_RELEASED
                    EXTERNAL_RTP_REVERSED -> Known.EXTERNAL_RTP_REVERSED
                    EXTERNAL_RTP_SETTLED -> Known.EXTERNAL_RTP_SETTLED
                    EXTERNAL_STABLECOIN_CANCELED -> Known.EXTERNAL_STABLECOIN_CANCELED
                    EXTERNAL_STABLECOIN_INITIATED -> Known.EXTERNAL_STABLECOIN_INITIATED
                    EXTERNAL_STABLECOIN_RELEASED -> Known.EXTERNAL_STABLECOIN_RELEASED
                    EXTERNAL_STABLECOIN_REVERSED -> Known.EXTERNAL_STABLECOIN_REVERSED
                    EXTERNAL_STABLECOIN_SETTLED -> Known.EXTERNAL_STABLECOIN_SETTLED
                    EXTERNAL_TRANSFER_CANCELED -> Known.EXTERNAL_TRANSFER_CANCELED
                    EXTERNAL_TRANSFER_INITIATED -> Known.EXTERNAL_TRANSFER_INITIATED
                    EXTERNAL_TRANSFER_RELEASED -> Known.EXTERNAL_TRANSFER_RELEASED
                    EXTERNAL_TRANSFER_REVERSED -> Known.EXTERNAL_TRANSFER_REVERSED
                    EXTERNAL_TRANSFER_SETTLED -> Known.EXTERNAL_TRANSFER_SETTLED
                    EXTERNAL_WIRE_CANCELED -> Known.EXTERNAL_WIRE_CANCELED
                    EXTERNAL_WIRE_INITIATED -> Known.EXTERNAL_WIRE_INITIATED
                    EXTERNAL_WIRE_RELEASED -> Known.EXTERNAL_WIRE_RELEASED
                    EXTERNAL_WIRE_REVERSED -> Known.EXTERNAL_WIRE_REVERSED
                    EXTERNAL_WIRE_SETTLED -> Known.EXTERNAL_WIRE_SETTLED
                    FEE -> Known.FEE
                    FEE_REVERSAL -> Known.FEE_REVERSAL
                    FINANCIAL_AUTHORIZATION -> Known.FINANCIAL_AUTHORIZATION
                    FINANCIAL_CREDIT_AUTHORIZATION -> Known.FINANCIAL_CREDIT_AUTHORIZATION
                    INSTALLMENT_FEE -> Known.INSTALLMENT_FEE
                    INSTALLMENT_FEE_REVERSAL -> Known.INSTALLMENT_FEE_REVERSAL
                    INTEREST -> Known.INTEREST
                    INTEREST_REVERSAL -> Known.INTEREST_REVERSAL
                    INTERNAL_ADJUSTMENT -> Known.INTERNAL_ADJUSTMENT
                    INTRA_BANK_CANCELED -> Known.INTRA_BANK_CANCELED
                    INTRA_BANK_INITIATED -> Known.INTRA_BANK_INITIATED
                    INTRA_BANK_SETTLED -> Known.INTRA_BANK_SETTLED
                    LATE_PAYMENT -> Known.LATE_PAYMENT
                    LATE_PAYMENT_REVERSAL -> Known.LATE_PAYMENT_REVERSAL
                    LOSS_WRITE_OFF -> Known.LOSS_WRITE_OFF
                    PROVISIONAL_CREDIT -> Known.PROVISIONAL_CREDIT
                    PROVISIONAL_CREDIT_REVERSAL -> Known.PROVISIONAL_CREDIT_REVERSAL
                    SERVICE -> Known.SERVICE
                    RETURN -> Known.RETURN
                    RETURN_REVERSAL -> Known.RETURN_REVERSAL
                    TRANSFER -> Known.TRANSFER
                    TRANSFER_INSUFFICIENT_FUNDS -> Known.TRANSFER_INSUFFICIENT_FUNDS
                    RETURNED_PAYMENT -> Known.RETURNED_PAYMENT
                    RETURNED_PAYMENT_REVERSAL -> Known.RETURNED_PAYMENT_REVERSAL
                    LITHIC_NETWORK_PAYMENT -> Known.LITHIC_NETWORK_PAYMENT
                    LITHIC_PROGRAM_TRANSFER -> Known.LITHIC_PROGRAM_TRANSFER
                    BANK_PROGRAM_TRANSFER -> Known.BANK_PROGRAM_TRANSFER
                    ANNUAL -> Known.ANNUAL
                    ANNUAL_REVERSAL -> Known.ANNUAL_REVERSAL
                    QUARTERLY -> Known.QUARTERLY
                    QUARTERLY_REVERSAL -> Known.QUARTERLY_REVERSAL
                    MONTHLY -> Known.MONTHLY
                    MONTHLY_REVERSAL -> Known.MONTHLY_REVERSAL
                    ACCOUNT_TO_ACCOUNT -> Known.ACCOUNT_TO_ACCOUNT
                    STABLECOIN_RECEIVED -> Known.STABLECOIN_RECEIVED
                    STABLECOIN_INITIATED -> Known.STABLECOIN_INITIATED
                    STABLECOIN_REVIEWED -> Known.STABLECOIN_REVIEWED
                    STABLECOIN_SENT -> Known.STABLECOIN_SENT
                    STABLECOIN_SETTLED -> Known.STABLECOIN_SETTLED
                    STABLECOIN_REJECTED -> Known.STABLECOIN_REJECTED
                    INSTANCE_TO_INSTANCE -> Known.INSTANCE_TO_INSTANCE
                    else -> throw LithicInvalidDataException("Unknown FinancialEventType: $value")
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
            fun validate(): FinancialEventType = apply {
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

                return other is FinancialEventType && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is StatementLineItemResponse &&
                token == other.token &&
                amount == other.amount &&
                category == other.category &&
                created == other.created &&
                currency == other.currency &&
                effectiveDate == other.effectiveDate &&
                eventType == other.eventType &&
                financialAccountToken == other.financialAccountToken &&
                financialTransactionEventToken == other.financialTransactionEventToken &&
                financialTransactionToken == other.financialTransactionToken &&
                cardToken == other.cardToken &&
                descriptor == other.descriptor &&
                eventSubtype == other.eventSubtype &&
                loanTapeDate == other.loanTapeDate &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                token,
                amount,
                category,
                created,
                currency,
                effectiveDate,
                eventType,
                financialAccountToken,
                financialTransactionEventToken,
                financialTransactionToken,
                cardToken,
                descriptor,
                eventSubtype,
                loanTapeDate,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "StatementLineItemResponse{token=$token, amount=$amount, category=$category, created=$created, currency=$currency, effectiveDate=$effectiveDate, eventType=$eventType, financialAccountToken=$financialAccountToken, financialTransactionEventToken=$financialTransactionEventToken, financialTransactionToken=$financialTransactionToken, cardToken=$cardToken, descriptor=$descriptor, eventSubtype=$eventSubtype, loanTapeDate=$loanTapeDate, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is StatementLineItems &&
            data == other.data &&
            hasMore == other.hasMore &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, hasMore, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "StatementLineItems{data=$data, hasMore=$hasMore, additionalProperties=$additionalProperties}"
}
