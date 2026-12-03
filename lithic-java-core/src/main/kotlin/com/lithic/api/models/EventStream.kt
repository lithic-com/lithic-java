// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.models

import com.fasterxml.jackson.annotation.JsonCreator
import com.lithic.api.core.Enum
import com.lithic.api.core.JsonField
import com.lithic.api.errors.LithicInvalidDataException

/** The event stream during which the rule will be evaluated. */
class EventStream @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        @JvmField val AUTHORIZATION = of("AUTHORIZATION")

        @JvmField val THREE_DS_AUTHENTICATION = of("THREE_DS_AUTHENTICATION")

        @JvmField val TOKENIZATION = of("TOKENIZATION")

        @JvmField val ACH_CREDIT_RECEIPT = of("ACH_CREDIT_RECEIPT")

        @JvmField val ACH_DEBIT_RECEIPT = of("ACH_DEBIT_RECEIPT")

        @JvmField val CARD_TRANSACTION_UPDATE = of("CARD_TRANSACTION_UPDATE")

        @JvmField val ACH_PAYMENT_UPDATE = of("ACH_PAYMENT_UPDATE")

        @JvmField val ASA_FALLBACK_AUTHORIZATION = of("ASA_FALLBACK_AUTHORIZATION")

        @JvmStatic fun of(value: String) = EventStream(JsonField.of(value))
    }

    /** An enum containing [EventStream]'s known values. */
    enum class Known {
        AUTHORIZATION,
        THREE_DS_AUTHENTICATION,
        TOKENIZATION,
        ACH_CREDIT_RECEIPT,
        ACH_DEBIT_RECEIPT,
        CARD_TRANSACTION_UPDATE,
        ACH_PAYMENT_UPDATE,
        ASA_FALLBACK_AUTHORIZATION,
    }

    /**
     * An enum containing [EventStream]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [EventStream] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        AUTHORIZATION,
        THREE_DS_AUTHENTICATION,
        TOKENIZATION,
        ACH_CREDIT_RECEIPT,
        ACH_DEBIT_RECEIPT,
        CARD_TRANSACTION_UPDATE,
        ACH_PAYMENT_UPDATE,
        ASA_FALLBACK_AUTHORIZATION,
        /** An enum member indicating that [EventStream] was instantiated with an unknown value. */
        _UNKNOWN,
    }

    /**
     * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if
     * the class was instantiated with an unknown value.
     *
     * Use the [known] method instead if you're certain the value is always known or if you want to
     * throw for the unknown case.
     */
    fun value(): Value =
        when (this) {
            AUTHORIZATION -> Value.AUTHORIZATION
            THREE_DS_AUTHENTICATION -> Value.THREE_DS_AUTHENTICATION
            TOKENIZATION -> Value.TOKENIZATION
            ACH_CREDIT_RECEIPT -> Value.ACH_CREDIT_RECEIPT
            ACH_DEBIT_RECEIPT -> Value.ACH_DEBIT_RECEIPT
            CARD_TRANSACTION_UPDATE -> Value.CARD_TRANSACTION_UPDATE
            ACH_PAYMENT_UPDATE -> Value.ACH_PAYMENT_UPDATE
            ASA_FALLBACK_AUTHORIZATION -> Value.ASA_FALLBACK_AUTHORIZATION
            else -> Value._UNKNOWN
        }

    /**
     * Returns an enum member corresponding to this class instance's value.
     *
     * Use the [value] method instead if you're uncertain the value is always known and don't want
     * to throw for the unknown case.
     *
     * @throws LithicInvalidDataException if this class instance's value is a not a known member.
     */
    fun known(): Known =
        when (this) {
            AUTHORIZATION -> Known.AUTHORIZATION
            THREE_DS_AUTHENTICATION -> Known.THREE_DS_AUTHENTICATION
            TOKENIZATION -> Known.TOKENIZATION
            ACH_CREDIT_RECEIPT -> Known.ACH_CREDIT_RECEIPT
            ACH_DEBIT_RECEIPT -> Known.ACH_DEBIT_RECEIPT
            CARD_TRANSACTION_UPDATE -> Known.CARD_TRANSACTION_UPDATE
            ACH_PAYMENT_UPDATE -> Known.ACH_PAYMENT_UPDATE
            ASA_FALLBACK_AUTHORIZATION -> Known.ASA_FALLBACK_AUTHORIZATION
            else -> throw LithicInvalidDataException("Unknown EventStream: $value")
        }

    /**
     * Returns this class instance's primitive wire representation.
     *
     * This differs from the [toString] method because that method is primarily for debugging and
     * generally doesn't throw.
     *
     * @throws LithicInvalidDataException if this class instance's value does not have the expected
     *   primitive type.
     */
    fun asString(): String =
        _value().asString().orElseThrow { LithicInvalidDataException("Value is not a String") }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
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
     * Returns a score indicating how many valid values are contained in this object recursively.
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
