// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.services.async

import com.lithic.api.core.ClientOptions
import com.lithic.api.core.RequestOptions
import com.lithic.api.core.http.HttpResponseFor
import com.lithic.api.models.Card
import com.lithic.api.models.CardConvertPhysicalParams
import com.lithic.api.models.CardCreateParams
import com.lithic.api.models.CardCreateWithPanParams
import com.lithic.api.models.CardEmbedParams
import com.lithic.api.models.CardGetEmbedHtmlParams
import com.lithic.api.models.CardGetEmbedUrlParams
import com.lithic.api.models.CardListPageAsync
import com.lithic.api.models.CardListParams
import com.lithic.api.models.CardProvisionParams
import com.lithic.api.models.CardProvisionResponse
import com.lithic.api.models.CardReassignAccountParams
import com.lithic.api.models.CardReissueParams
import com.lithic.api.models.CardRenewParams
import com.lithic.api.models.CardRetrieveParams
import com.lithic.api.models.CardRetrieveSignalsParams
import com.lithic.api.models.CardRetrieveSpendLimitsParams
import com.lithic.api.models.CardRetrieveWithPanParams
import com.lithic.api.models.CardSearchByPanParams
import com.lithic.api.models.CardSpendLimits
import com.lithic.api.models.CardUpdateParams
import com.lithic.api.models.CardWebProvisionParams
import com.lithic.api.models.CardWebProvisionResponse
import com.lithic.api.models.SignalsResponse
import com.lithic.api.services.async.cards.BalanceServiceAsync
import com.lithic.api.services.async.cards.FinancialTransactionServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CardServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CardServiceAsync

    fun balances(): BalanceServiceAsync

    fun financialTransactions(): FinancialTransactionServiceAsync

    /**
     * Create a new virtual or physical card. Parameters `shipping_address` and `product_id` only
     * apply to physical cards. Scoped API keys do not receive `pan` or `cvv` from this endpoint.
     * Use `POST /v1/cards/with_pan` to create a card and retrieve them.
     */
    fun create(params: CardCreateParams): CompletableFuture<Card> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CardCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /**
     * Get card configuration such as spend limit and state. Scoped API keys do not receive `pan` or
     * `cvv` from this endpoint. Use `GET /v1/cards/{card_token}/with_pan` to retrieve them.
     */
    fun retrieve(cardToken: String): CompletableFuture<Card> =
        retrieve(cardToken, CardRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        cardToken: String,
        params: CardRetrieveParams = CardRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> =
        retrieve(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        cardToken: String,
        params: CardRetrieveParams = CardRetrieveParams.none(),
    ): CompletableFuture<Card> = retrieve(cardToken, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: CardRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /** @see retrieve */
    fun retrieve(params: CardRetrieveParams): CompletableFuture<Card> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(cardToken: String, requestOptions: RequestOptions): CompletableFuture<Card> =
        retrieve(cardToken, CardRetrieveParams.none(), requestOptions)

    /**
     * Update the specified properties of the card. Unsupplied properties will remain unchanged.
     *
     * *Note: setting a card to a `CLOSED` state is a final action that cannot be undone.* Scoped
     * API keys do not receive `pan` or `cvv` from this endpoint. Use `GET
     * /v1/cards/{card_token}/with_pan` to retrieve them.
     */
    fun update(cardToken: String): CompletableFuture<Card> =
        update(cardToken, CardUpdateParams.none())

    /** @see update */
    fun update(
        cardToken: String,
        params: CardUpdateParams = CardUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> =
        update(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see update */
    fun update(
        cardToken: String,
        params: CardUpdateParams = CardUpdateParams.none(),
    ): CompletableFuture<Card> = update(cardToken, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: CardUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /** @see update */
    fun update(params: CardUpdateParams): CompletableFuture<Card> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(cardToken: String, requestOptions: RequestOptions): CompletableFuture<Card> =
        update(cardToken, CardUpdateParams.none(), requestOptions)

    /**
     * List cards. Scoped API keys do not receive `pan` or `cvv` from this endpoint. Use `GET
     * /v1/cards/{card_token}/with_pan` to retrieve them.
     */
    fun list(): CompletableFuture<CardListPageAsync> = list(CardListParams.none())

    /** @see list */
    fun list(
        params: CardListParams = CardListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardListPageAsync>

    /** @see list */
    fun list(params: CardListParams = CardListParams.none()): CompletableFuture<CardListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<CardListPageAsync> =
        list(CardListParams.none(), requestOptions)

    /**
     * Convert a virtual card into a physical card and manufacture it. Customer must supply relevant
     * fields for physical card creation including `product_id`, `carrier`, `shipping_method`, and
     * `shipping_address`. The card token will be unchanged. The card's type will be altered to
     * `PHYSICAL`. The card will be set to state `PENDING_FULFILLMENT` and fulfilled at next
     * fulfillment cycle. Virtual cards created on card programs which do not support physical cards
     * cannot be converted. The card program cannot be changed as part of the conversion. Cards must
     * be in an `OPEN` state to be converted. Only applies to cards of type `VIRTUAL` (or existing
     * cards with deprecated types of `DIGITAL_WALLET` and `UNLOCKED`). Scoped API keys do not
     * receive `pan` or `cvv` from this endpoint. Use `GET /v1/cards/{card_token}/with_pan` to
     * retrieve them.
     */
    fun convertPhysical(
        cardToken: String,
        params: CardConvertPhysicalParams,
    ): CompletableFuture<Card> = convertPhysical(cardToken, params, RequestOptions.none())

    /** @see convertPhysical */
    fun convertPhysical(
        cardToken: String,
        params: CardConvertPhysicalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> =
        convertPhysical(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see convertPhysical */
    fun convertPhysical(params: CardConvertPhysicalParams): CompletableFuture<Card> =
        convertPhysical(params, RequestOptions.none())

    /** @see convertPhysical */
    fun convertPhysical(
        params: CardConvertPhysicalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /**
     * Create a card and return it including the full PAN, and optionally the CVV. Accepts the same
     * parameters as Create card, except `bulk_order_token`, which is not supported. Requires PCI
     * access on your program.
     */
    fun createWithPan(params: CardCreateWithPanParams): CompletableFuture<Card> =
        createWithPan(params, RequestOptions.none())

    /** @see createWithPan */
    fun createWithPan(
        params: CardCreateWithPanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /**
     * **Deprecated.** Use the modern embedded card flow instead: create a session with `POST
     * /v1/cards/{card_token}/embed` and render it via `GET /v1/embed`.
     *
     * Handling full card PANs and CVV codes requires that you comply with the Payment Card Industry
     * Data Security Standards (PCI DSS). Some clients choose to reduce their compliance obligations
     * by leveraging our embedded card UI solution documented below.
     *
     * In this setup, PANs and CVV codes are presented to the end-user via a card UI that we
     * provide, optionally styled in the customer's branding using a specified css stylesheet. A
     * user's browser makes the request directly to api.lithic.com, so card PANs and CVVs never
     * touch the API customer's servers while full card data is displayed to their end-users. The
     * response contains an HTML document (see Embedded Card UI or Changelog for upcoming changes in
     * January). This means that the url for the request can be inserted straight into the `src`
     * attribute of an iframe.
     *
     * ```html
     * <iframe id="card-iframe"
     *         src="https://sandbox.lithic.com/v1/embed/card?embed_request=eyJjc3MiO...;hmac=r8tx1..."
     *         allow="clipboard-write" class="content"></iframe>
     * ```
     *
     * You should compute the request payload on the server side. You can render it (or the whole
     * iframe) on the server or make an ajax call from your front end code, but **do not ever embed
     * your API key into front end code, as doing so introduces a serious security vulnerability**.
     */
    @Deprecated("deprecated")
    fun embed(params: CardEmbedParams): CompletableFuture<String> =
        embed(params, RequestOptions.none())

    /** @see embed */
    @Deprecated("deprecated")
    fun embed(
        params: CardEmbedParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<String>

    /**
     * Allow your cardholders to directly add payment cards to the device's digital wallet (e.g.
     * Apple Pay) with one touch from your app.
     *
     * This requires some additional setup and configuration. Please
     * [Contact Us](https://lithic.com/contact) or your Customer Success representative for more
     * information.
     */
    fun provision(cardToken: String): CompletableFuture<CardProvisionResponse> =
        provision(cardToken, CardProvisionParams.none())

    /** @see provision */
    fun provision(
        cardToken: String,
        params: CardProvisionParams = CardProvisionParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardProvisionResponse> =
        provision(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see provision */
    fun provision(
        cardToken: String,
        params: CardProvisionParams = CardProvisionParams.none(),
    ): CompletableFuture<CardProvisionResponse> =
        provision(cardToken, params, RequestOptions.none())

    /** @see provision */
    fun provision(
        params: CardProvisionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardProvisionResponse>

    /** @see provision */
    fun provision(params: CardProvisionParams): CompletableFuture<CardProvisionResponse> =
        provision(params, RequestOptions.none())

    /** @see provision */
    fun provision(
        cardToken: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CardProvisionResponse> =
        provision(cardToken, CardProvisionParams.none(), requestOptions)

    /**
     * Reassigns a card to another account. The card must be in an `OPEN` or `PAUSED` state, and the
     * destination account must be in an `ACTIVE` state.
     *
     * Clients must contact their Lithic account manager for access to this endpoint.
     *
     * Scoped API keys do not receive `pan` or `cvv` from this endpoint. Use `GET
     * /v1/cards/{card_token}/with_pan` to retrieve them.
     */
    fun reassignAccount(
        cardToken: String,
        params: CardReassignAccountParams,
    ): CompletableFuture<Card> = reassignAccount(cardToken, params, RequestOptions.none())

    /** @see reassignAccount */
    fun reassignAccount(
        cardToken: String,
        params: CardReassignAccountParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> =
        reassignAccount(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see reassignAccount */
    fun reassignAccount(params: CardReassignAccountParams): CompletableFuture<Card> =
        reassignAccount(params, RequestOptions.none())

    /** @see reassignAccount */
    fun reassignAccount(
        params: CardReassignAccountParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /**
     * Initiate print and shipment of a duplicate physical card (e.g. card is physically damaged).
     * The PAN, expiry, and CVC2 will remain the same and the original card can continue to be used
     * until the new card is activated. Only applies to cards of type `PHYSICAL`. A card can be
     * reissued or renewed a total of 8 times. Returns `409` if the card is still ongoing
     * manufacturing when using Thales as a manufacturer. Scoped API keys do not receive `pan` or
     * `cvv` from this endpoint. Use `GET /v1/cards/{card_token}/with_pan` to retrieve them.
     */
    fun reissue(cardToken: String): CompletableFuture<Card> =
        reissue(cardToken, CardReissueParams.none())

    /** @see reissue */
    fun reissue(
        cardToken: String,
        params: CardReissueParams = CardReissueParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> =
        reissue(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see reissue */
    fun reissue(
        cardToken: String,
        params: CardReissueParams = CardReissueParams.none(),
    ): CompletableFuture<Card> = reissue(cardToken, params, RequestOptions.none())

    /** @see reissue */
    fun reissue(
        params: CardReissueParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /** @see reissue */
    fun reissue(params: CardReissueParams): CompletableFuture<Card> =
        reissue(params, RequestOptions.none())

    /** @see reissue */
    fun reissue(cardToken: String, requestOptions: RequestOptions): CompletableFuture<Card> =
        reissue(cardToken, CardReissueParams.none(), requestOptions)

    /**
     * Applies to card types `PHYSICAL` and `VIRTUAL`. For `PHYSICAL`, creates a new card with the
     * same card token and PAN, but updated expiry and CVC2 code. The original card will keep
     * working for card-present transactions until the new card is activated. For card-not-present
     * transactions, the original card details (expiry, CVC2) will also keep working until the new
     * card is activated. A `PHYSICAL` card can be reissued or renewed a total of 8 times. For
     * `VIRTUAL`, the card will retain the same card token and PAN and receive an updated expiry and
     * CVC2 code. `product_id`, `shipping_method`, `shipping_address`, `carrier` are only relevant
     * for renewing `PHYSICAL` cards. Returns `409` if the card is still ongoing manufacturing when
     * using Thales as a manufacturer. Scoped API keys do not receive `pan` or `cvv` from this
     * endpoint. Use `GET /v1/cards/{card_token}/with_pan` to retrieve them.
     */
    fun renew(cardToken: String, params: CardRenewParams): CompletableFuture<Card> =
        renew(cardToken, params, RequestOptions.none())

    /** @see renew */
    fun renew(
        cardToken: String,
        params: CardRenewParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> =
        renew(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see renew */
    fun renew(params: CardRenewParams): CompletableFuture<Card> =
        renew(params, RequestOptions.none())

    /** @see renew */
    fun renew(
        params: CardRenewParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /**
     * Returns behavioral feature state derived from a card's transaction history.
     *
     * These signals expose the same data used by behavioral rule attributes (e.g. `AMOUNT_Z_SCORE`
     * with `scope: CARD`, `IS_NEW_COUNTRY` with `scope: CARD`) and custom code
     * `TRANSACTION_HISTORY_SIGNALS` features, allowing clients to inspect feature values before
     * writing rules and debug rule behavior.
     */
    fun retrieveSignals(cardToken: String): CompletableFuture<SignalsResponse> =
        retrieveSignals(cardToken, CardRetrieveSignalsParams.none())

    /** @see retrieveSignals */
    fun retrieveSignals(
        cardToken: String,
        params: CardRetrieveSignalsParams = CardRetrieveSignalsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SignalsResponse> =
        retrieveSignals(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see retrieveSignals */
    fun retrieveSignals(
        cardToken: String,
        params: CardRetrieveSignalsParams = CardRetrieveSignalsParams.none(),
    ): CompletableFuture<SignalsResponse> =
        retrieveSignals(cardToken, params, RequestOptions.none())

    /** @see retrieveSignals */
    fun retrieveSignals(
        params: CardRetrieveSignalsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SignalsResponse>

    /** @see retrieveSignals */
    fun retrieveSignals(params: CardRetrieveSignalsParams): CompletableFuture<SignalsResponse> =
        retrieveSignals(params, RequestOptions.none())

    /** @see retrieveSignals */
    fun retrieveSignals(
        cardToken: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SignalsResponse> =
        retrieveSignals(cardToken, CardRetrieveSignalsParams.none(), requestOptions)

    /**
     * Get a Card's available spend limit, which is based on the spend limit configured on the Card
     * and the amount already spent over the spend limit's duration. For example, if the Card has a
     * monthly spend limit of $1000 configured, and has spent $600 in the last month, the available
     * spend limit returned would be $400.
     */
    fun retrieveSpendLimits(cardToken: String): CompletableFuture<CardSpendLimits> =
        retrieveSpendLimits(cardToken, CardRetrieveSpendLimitsParams.none())

    /** @see retrieveSpendLimits */
    fun retrieveSpendLimits(
        cardToken: String,
        params: CardRetrieveSpendLimitsParams = CardRetrieveSpendLimitsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardSpendLimits> =
        retrieveSpendLimits(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see retrieveSpendLimits */
    fun retrieveSpendLimits(
        cardToken: String,
        params: CardRetrieveSpendLimitsParams = CardRetrieveSpendLimitsParams.none(),
    ): CompletableFuture<CardSpendLimits> =
        retrieveSpendLimits(cardToken, params, RequestOptions.none())

    /** @see retrieveSpendLimits */
    fun retrieveSpendLimits(
        params: CardRetrieveSpendLimitsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardSpendLimits>

    /** @see retrieveSpendLimits */
    fun retrieveSpendLimits(
        params: CardRetrieveSpendLimitsParams
    ): CompletableFuture<CardSpendLimits> = retrieveSpendLimits(params, RequestOptions.none())

    /** @see retrieveSpendLimits */
    fun retrieveSpendLimits(
        cardToken: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CardSpendLimits> =
        retrieveSpendLimits(cardToken, CardRetrieveSpendLimitsParams.none(), requestOptions)

    /**
     * Get a card including the full PAN, and optionally the CVV. Requires PCI access on your
     * program.
     */
    fun retrieveWithPan(cardToken: String): CompletableFuture<Card> =
        retrieveWithPan(cardToken, CardRetrieveWithPanParams.none())

    /** @see retrieveWithPan */
    fun retrieveWithPan(
        cardToken: String,
        params: CardRetrieveWithPanParams = CardRetrieveWithPanParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> =
        retrieveWithPan(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see retrieveWithPan */
    fun retrieveWithPan(
        cardToken: String,
        params: CardRetrieveWithPanParams = CardRetrieveWithPanParams.none(),
    ): CompletableFuture<Card> = retrieveWithPan(cardToken, params, RequestOptions.none())

    /** @see retrieveWithPan */
    fun retrieveWithPan(
        params: CardRetrieveWithPanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /** @see retrieveWithPan */
    fun retrieveWithPan(params: CardRetrieveWithPanParams): CompletableFuture<Card> =
        retrieveWithPan(params, RequestOptions.none())

    /** @see retrieveWithPan */
    fun retrieveWithPan(
        cardToken: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<Card> =
        retrieveWithPan(cardToken, CardRetrieveWithPanParams.none(), requestOptions)

    /**
     * Get card configuration such as spend limit and state. Customers must be PCI compliant to use
     * this endpoint. Please contact [support.lithic.com](https://support.lithic.com/) for
     * questions. Scoped API keys do not receive `pan` or `cvv` from this endpoint. Use `GET
     * /v1/cards/{card_token}/with_pan` to retrieve the CVV. *Note: this is a `POST` endpoint
     * because it is more secure to send sensitive data in a request body than in a URL.*
     */
    fun searchByPan(params: CardSearchByPanParams): CompletableFuture<Card> =
        searchByPan(params, RequestOptions.none())

    /** @see searchByPan */
    fun searchByPan(
        params: CardSearchByPanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /**
     * Allow your cardholders to directly add payment cards to the device's digital wallet from a
     * browser on the web.
     *
     * This requires some additional setup and configuration. Please
     * [Contact Us](https://lithic.com/contact) or your Customer Success representative for more
     * information.
     */
    fun webProvision(cardToken: String): CompletableFuture<CardWebProvisionResponse> =
        webProvision(cardToken, CardWebProvisionParams.none())

    /** @see webProvision */
    fun webProvision(
        cardToken: String,
        params: CardWebProvisionParams = CardWebProvisionParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardWebProvisionResponse> =
        webProvision(params.toBuilder().cardToken(cardToken).build(), requestOptions)

    /** @see webProvision */
    fun webProvision(
        cardToken: String,
        params: CardWebProvisionParams = CardWebProvisionParams.none(),
    ): CompletableFuture<CardWebProvisionResponse> =
        webProvision(cardToken, params, RequestOptions.none())

    /** @see webProvision */
    fun webProvision(
        params: CardWebProvisionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardWebProvisionResponse>

    /** @see webProvision */
    fun webProvision(params: CardWebProvisionParams): CompletableFuture<CardWebProvisionResponse> =
        webProvision(params, RequestOptions.none())

    /** @see webProvision */
    fun webProvision(
        cardToken: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CardWebProvisionResponse> =
        webProvision(cardToken, CardWebProvisionParams.none(), requestOptions)

    fun getEmbedHtml(
        params: CardGetEmbedHtmlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<String>

    fun getEmbedUrl(
        params: CardGetEmbedUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): String

    /** A view of [CardServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CardServiceAsync.WithRawResponse

        fun balances(): BalanceServiceAsync.WithRawResponse

        fun financialTransactions(): FinancialTransactionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/cards`, but is otherwise the same as
         * [CardServiceAsync.create].
         */
        fun create(params: CardCreateParams): CompletableFuture<HttpResponseFor<Card>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: CardCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /**
         * Returns a raw HTTP response for `get /v1/cards/{card_token}`, but is otherwise the same
         * as [CardServiceAsync.retrieve].
         */
        fun retrieve(cardToken: String): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(cardToken, CardRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            cardToken: String,
            params: CardRetrieveParams = CardRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            cardToken: String,
            params: CardRetrieveParams = CardRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(cardToken, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: CardRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /** @see retrieve */
        fun retrieve(params: CardRetrieveParams): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            cardToken: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(cardToken, CardRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /v1/cards/{card_token}`, but is otherwise the same
         * as [CardServiceAsync.update].
         */
        fun update(cardToken: String): CompletableFuture<HttpResponseFor<Card>> =
            update(cardToken, CardUpdateParams.none())

        /** @see update */
        fun update(
            cardToken: String,
            params: CardUpdateParams = CardUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            update(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see update */
        fun update(
            cardToken: String,
            params: CardUpdateParams = CardUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            update(cardToken, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: CardUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /** @see update */
        fun update(params: CardUpdateParams): CompletableFuture<HttpResponseFor<Card>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            cardToken: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Card>> =
            update(cardToken, CardUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/cards`, but is otherwise the same as
         * [CardServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<CardListPageAsync>> =
            list(CardListParams.none())

        /** @see list */
        fun list(
            params: CardListParams = CardListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardListPageAsync>>

        /** @see list */
        fun list(
            params: CardListParams = CardListParams.none()
        ): CompletableFuture<HttpResponseFor<CardListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<CardListPageAsync>> =
            list(CardListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/cards/{card_token}/convert_physical`, but is
         * otherwise the same as [CardServiceAsync.convertPhysical].
         */
        fun convertPhysical(
            cardToken: String,
            params: CardConvertPhysicalParams,
        ): CompletableFuture<HttpResponseFor<Card>> =
            convertPhysical(cardToken, params, RequestOptions.none())

        /** @see convertPhysical */
        fun convertPhysical(
            cardToken: String,
            params: CardConvertPhysicalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            convertPhysical(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see convertPhysical */
        fun convertPhysical(
            params: CardConvertPhysicalParams
        ): CompletableFuture<HttpResponseFor<Card>> = convertPhysical(params, RequestOptions.none())

        /** @see convertPhysical */
        fun convertPhysical(
            params: CardConvertPhysicalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /**
         * Returns a raw HTTP response for `post /v1/cards/with_pan`, but is otherwise the same as
         * [CardServiceAsync.createWithPan].
         */
        fun createWithPan(
            params: CardCreateWithPanParams
        ): CompletableFuture<HttpResponseFor<Card>> = createWithPan(params, RequestOptions.none())

        /** @see createWithPan */
        fun createWithPan(
            params: CardCreateWithPanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /**
         * Returns a raw HTTP response for `get /v1/embed/card`, but is otherwise the same as
         * [CardServiceAsync.embed].
         */
        @Deprecated("deprecated")
        fun embed(params: CardEmbedParams): CompletableFuture<HttpResponseFor<String>> =
            embed(params, RequestOptions.none())

        /** @see embed */
        @Deprecated("deprecated")
        fun embed(
            params: CardEmbedParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<String>>

        /**
         * Returns a raw HTTP response for `post /v1/cards/{card_token}/provision`, but is otherwise
         * the same as [CardServiceAsync.provision].
         */
        fun provision(
            cardToken: String
        ): CompletableFuture<HttpResponseFor<CardProvisionResponse>> =
            provision(cardToken, CardProvisionParams.none())

        /** @see provision */
        fun provision(
            cardToken: String,
            params: CardProvisionParams = CardProvisionParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardProvisionResponse>> =
            provision(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see provision */
        fun provision(
            cardToken: String,
            params: CardProvisionParams = CardProvisionParams.none(),
        ): CompletableFuture<HttpResponseFor<CardProvisionResponse>> =
            provision(cardToken, params, RequestOptions.none())

        /** @see provision */
        fun provision(
            params: CardProvisionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardProvisionResponse>>

        /** @see provision */
        fun provision(
            params: CardProvisionParams
        ): CompletableFuture<HttpResponseFor<CardProvisionResponse>> =
            provision(params, RequestOptions.none())

        /** @see provision */
        fun provision(
            cardToken: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CardProvisionResponse>> =
            provision(cardToken, CardProvisionParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/cards/{card_token}/reassign_account`, but is
         * otherwise the same as [CardServiceAsync.reassignAccount].
         */
        fun reassignAccount(
            cardToken: String,
            params: CardReassignAccountParams,
        ): CompletableFuture<HttpResponseFor<Card>> =
            reassignAccount(cardToken, params, RequestOptions.none())

        /** @see reassignAccount */
        fun reassignAccount(
            cardToken: String,
            params: CardReassignAccountParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            reassignAccount(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see reassignAccount */
        fun reassignAccount(
            params: CardReassignAccountParams
        ): CompletableFuture<HttpResponseFor<Card>> = reassignAccount(params, RequestOptions.none())

        /** @see reassignAccount */
        fun reassignAccount(
            params: CardReassignAccountParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /**
         * Returns a raw HTTP response for `post /v1/cards/{card_token}/reissue`, but is otherwise
         * the same as [CardServiceAsync.reissue].
         */
        fun reissue(cardToken: String): CompletableFuture<HttpResponseFor<Card>> =
            reissue(cardToken, CardReissueParams.none())

        /** @see reissue */
        fun reissue(
            cardToken: String,
            params: CardReissueParams = CardReissueParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            reissue(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see reissue */
        fun reissue(
            cardToken: String,
            params: CardReissueParams = CardReissueParams.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            reissue(cardToken, params, RequestOptions.none())

        /** @see reissue */
        fun reissue(
            params: CardReissueParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /** @see reissue */
        fun reissue(params: CardReissueParams): CompletableFuture<HttpResponseFor<Card>> =
            reissue(params, RequestOptions.none())

        /** @see reissue */
        fun reissue(
            cardToken: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Card>> =
            reissue(cardToken, CardReissueParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/cards/{card_token}/renew`, but is otherwise the
         * same as [CardServiceAsync.renew].
         */
        fun renew(
            cardToken: String,
            params: CardRenewParams,
        ): CompletableFuture<HttpResponseFor<Card>> =
            renew(cardToken, params, RequestOptions.none())

        /** @see renew */
        fun renew(
            cardToken: String,
            params: CardRenewParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            renew(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see renew */
        fun renew(params: CardRenewParams): CompletableFuture<HttpResponseFor<Card>> =
            renew(params, RequestOptions.none())

        /** @see renew */
        fun renew(
            params: CardRenewParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /**
         * Returns a raw HTTP response for `get /v1/cards/{card_token}/signals`, but is otherwise
         * the same as [CardServiceAsync.retrieveSignals].
         */
        fun retrieveSignals(
            cardToken: String
        ): CompletableFuture<HttpResponseFor<SignalsResponse>> =
            retrieveSignals(cardToken, CardRetrieveSignalsParams.none())

        /** @see retrieveSignals */
        fun retrieveSignals(
            cardToken: String,
            params: CardRetrieveSignalsParams = CardRetrieveSignalsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SignalsResponse>> =
            retrieveSignals(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see retrieveSignals */
        fun retrieveSignals(
            cardToken: String,
            params: CardRetrieveSignalsParams = CardRetrieveSignalsParams.none(),
        ): CompletableFuture<HttpResponseFor<SignalsResponse>> =
            retrieveSignals(cardToken, params, RequestOptions.none())

        /** @see retrieveSignals */
        fun retrieveSignals(
            params: CardRetrieveSignalsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SignalsResponse>>

        /** @see retrieveSignals */
        fun retrieveSignals(
            params: CardRetrieveSignalsParams
        ): CompletableFuture<HttpResponseFor<SignalsResponse>> =
            retrieveSignals(params, RequestOptions.none())

        /** @see retrieveSignals */
        fun retrieveSignals(
            cardToken: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SignalsResponse>> =
            retrieveSignals(cardToken, CardRetrieveSignalsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/cards/{card_token}/spend_limits`, but is
         * otherwise the same as [CardServiceAsync.retrieveSpendLimits].
         */
        fun retrieveSpendLimits(
            cardToken: String
        ): CompletableFuture<HttpResponseFor<CardSpendLimits>> =
            retrieveSpendLimits(cardToken, CardRetrieveSpendLimitsParams.none())

        /** @see retrieveSpendLimits */
        fun retrieveSpendLimits(
            cardToken: String,
            params: CardRetrieveSpendLimitsParams = CardRetrieveSpendLimitsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardSpendLimits>> =
            retrieveSpendLimits(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see retrieveSpendLimits */
        fun retrieveSpendLimits(
            cardToken: String,
            params: CardRetrieveSpendLimitsParams = CardRetrieveSpendLimitsParams.none(),
        ): CompletableFuture<HttpResponseFor<CardSpendLimits>> =
            retrieveSpendLimits(cardToken, params, RequestOptions.none())

        /** @see retrieveSpendLimits */
        fun retrieveSpendLimits(
            params: CardRetrieveSpendLimitsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardSpendLimits>>

        /** @see retrieveSpendLimits */
        fun retrieveSpendLimits(
            params: CardRetrieveSpendLimitsParams
        ): CompletableFuture<HttpResponseFor<CardSpendLimits>> =
            retrieveSpendLimits(params, RequestOptions.none())

        /** @see retrieveSpendLimits */
        fun retrieveSpendLimits(
            cardToken: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CardSpendLimits>> =
            retrieveSpendLimits(cardToken, CardRetrieveSpendLimitsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/cards/{card_token}/with_pan`, but is otherwise
         * the same as [CardServiceAsync.retrieveWithPan].
         */
        fun retrieveWithPan(cardToken: String): CompletableFuture<HttpResponseFor<Card>> =
            retrieveWithPan(cardToken, CardRetrieveWithPanParams.none())

        /** @see retrieveWithPan */
        fun retrieveWithPan(
            cardToken: String,
            params: CardRetrieveWithPanParams = CardRetrieveWithPanParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            retrieveWithPan(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see retrieveWithPan */
        fun retrieveWithPan(
            cardToken: String,
            params: CardRetrieveWithPanParams = CardRetrieveWithPanParams.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            retrieveWithPan(cardToken, params, RequestOptions.none())

        /** @see retrieveWithPan */
        fun retrieveWithPan(
            params: CardRetrieveWithPanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /** @see retrieveWithPan */
        fun retrieveWithPan(
            params: CardRetrieveWithPanParams
        ): CompletableFuture<HttpResponseFor<Card>> = retrieveWithPan(params, RequestOptions.none())

        /** @see retrieveWithPan */
        fun retrieveWithPan(
            cardToken: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Card>> =
            retrieveWithPan(cardToken, CardRetrieveWithPanParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/cards/search_by_pan`, but is otherwise the same
         * as [CardServiceAsync.searchByPan].
         */
        fun searchByPan(params: CardSearchByPanParams): CompletableFuture<HttpResponseFor<Card>> =
            searchByPan(params, RequestOptions.none())

        /** @see searchByPan */
        fun searchByPan(
            params: CardSearchByPanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /**
         * Returns a raw HTTP response for `post /v1/cards/{card_token}/web_provision`, but is
         * otherwise the same as [CardServiceAsync.webProvision].
         */
        fun webProvision(
            cardToken: String
        ): CompletableFuture<HttpResponseFor<CardWebProvisionResponse>> =
            webProvision(cardToken, CardWebProvisionParams.none())

        /** @see webProvision */
        fun webProvision(
            cardToken: String,
            params: CardWebProvisionParams = CardWebProvisionParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardWebProvisionResponse>> =
            webProvision(params.toBuilder().cardToken(cardToken).build(), requestOptions)

        /** @see webProvision */
        fun webProvision(
            cardToken: String,
            params: CardWebProvisionParams = CardWebProvisionParams.none(),
        ): CompletableFuture<HttpResponseFor<CardWebProvisionResponse>> =
            webProvision(cardToken, params, RequestOptions.none())

        /** @see webProvision */
        fun webProvision(
            params: CardWebProvisionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardWebProvisionResponse>>

        /** @see webProvision */
        fun webProvision(
            params: CardWebProvisionParams
        ): CompletableFuture<HttpResponseFor<CardWebProvisionResponse>> =
            webProvision(params, RequestOptions.none())

        /** @see webProvision */
        fun webProvision(
            cardToken: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CardWebProvisionResponse>> =
            webProvision(cardToken, CardWebProvisionParams.none(), requestOptions)
    }
}
