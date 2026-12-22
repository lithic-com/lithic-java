// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.services.async

import com.lithic.api.TestServerExtension
import com.lithic.api.client.okhttp.LithicOkHttpClientAsync
import com.lithic.api.core.JsonValue
import com.lithic.api.models.CardConvertPhysicalParams
import com.lithic.api.models.CardCreateParams
import com.lithic.api.models.CardCreateWithPanParams
import com.lithic.api.models.CardEmbedParams
import com.lithic.api.models.CardProvisionParams
import com.lithic.api.models.CardReassignAccountParams
import com.lithic.api.models.CardReissueParams
import com.lithic.api.models.CardRenewParams
import com.lithic.api.models.CardRetrieveWithPanParams
import com.lithic.api.models.CardSearchByPanParams
import com.lithic.api.models.CardUpdateParams
import com.lithic.api.models.CardWebProvisionParams
import com.lithic.api.models.Carrier
import com.lithic.api.models.ShippingAddress
import com.lithic.api.models.SpendLimitDuration
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CardServiceAsyncTest {

    @Test
    fun create() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture =
            cardServiceAsync.create(
                CardCreateParams.builder()
                    .type(CardCreateParams.Type.VIRTUAL)
                    .accountToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .bulkOrderToken("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .cardProgramToken("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .carrier(Carrier.builder().qrCodeUrl("qr_code_url").build())
                    .digitalCardArtToken("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .expMonth("06")
                    .expYear("2027")
                    .memo("New Card")
                    .pin("pin")
                    .productId("1")
                    .replacementAccountToken("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .replacementComment("replacement_comment")
                    .replacementFor("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .replacementSubstatus(CardCreateParams.ReplacementSubstatus.LOST)
                    .shippingAddress(
                        ShippingAddress.builder()
                            .address1("5 Broad Street")
                            .city("NEW YORK")
                            .country("USA")
                            .firstName("Michael")
                            .lastName("Bluth")
                            .postalCode("10001-1809")
                            .state("NY")
                            .address2("Unit 25A")
                            .email("johnny@appleseed.com")
                            .line2Text("The Bluth Company")
                            .phoneNumber("+15555555555")
                            .build()
                    )
                    .shippingMethod(CardCreateParams.ShippingMethod._2_DAY)
                    .spendLimit(1000L)
                    .spendLimitDuration(SpendLimitDuration.TRANSACTION)
                    .state(CardCreateParams.State.OPEN)
                    .tags(
                        CardCreateParams.Tags.builder()
                            .putAdditionalProperty("risk-level", JsonValue.from("high"))
                            .build()
                    )
                    .build()
            )

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun retrieve() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture = cardServiceAsync.retrieve("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun update() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture =
            cardServiceAsync.update(
                CardUpdateParams.builder()
                    .cardToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .comment("comment")
                    .digitalCardArtToken("00000000-0000-0000-1000-000000000000")
                    .memo("Updated Name")
                    .networkProgramToken("00000000-0000-0000-1000-000000000000")
                    .pin("pin")
                    .pinStatus(CardUpdateParams.PinStatus.OK)
                    .spendLimit(100L)
                    .spendLimitDuration(SpendLimitDuration.FOREVER)
                    .state(CardUpdateParams.State.OPEN)
                    .substatus(CardUpdateParams.Substatus.LOST)
                    .tags(
                        CardUpdateParams.TagsPatch.builder()
                            .putAdditionalProperty("risk-level", JsonValue.from("high"))
                            .build()
                    )
                    .build()
            )

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun list() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val pageFuture = cardServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun convertPhysical() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture =
            cardServiceAsync.convertPhysical(
                CardConvertPhysicalParams.builder()
                    .cardToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .shippingAddress(
                        ShippingAddress.builder()
                            .address1("5 Broad Street")
                            .city("NEW YORK")
                            .country("USA")
                            .firstName("Janet")
                            .lastName("Yellen")
                            .postalCode("10001")
                            .state("NY")
                            .address2("Unit 5A")
                            .email("johnny@appleseed.com")
                            .line2Text("The Bluth Company")
                            .phoneNumber("+15555555555")
                            .build()
                    )
                    .carrier(
                        Carrier.builder().qrCodeUrl("https://lithic.com/activate-card/1").build()
                    )
                    .productId("100")
                    .shippingMethod(CardConvertPhysicalParams.ShippingMethod.STANDARD)
                    .build()
            )

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun createWithPan() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture =
            cardServiceAsync.createWithPan(
                CardCreateWithPanParams.builder()
                    .addInclude(CardCreateWithPanParams.Include.CVV)
                    .type(CardCreateWithPanParams.Type.MERCHANT_LOCKED)
                    .accountToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .bulkOrderToken("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .cardProgramToken("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .carrier(Carrier.builder().qrCodeUrl("qr_code_url").build())
                    .digitalCardArtToken("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .expMonth("06")
                    .expYear("2027")
                    .memo("New Card")
                    .pin("pin")
                    .productId("1")
                    .replacementAccountToken("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .replacementComment("replacement_comment")
                    .replacementFor("5e9483eb-8103-4e16-9794-2106111b2eca")
                    .replacementSubstatus(CardCreateWithPanParams.ReplacementSubstatus.LOST)
                    .shippingAddress(
                        ShippingAddress.builder()
                            .address1("5 Broad Street")
                            .city("NEW YORK")
                            .country("USA")
                            .firstName("Michael")
                            .lastName("Bluth")
                            .postalCode("10001-1809")
                            .state("NY")
                            .address2("Unit 25A")
                            .email("johnny@appleseed.com")
                            .line2Text("The Bluth Company")
                            .phoneNumber("+15555555555")
                            .build()
                    )
                    .shippingMethod(CardCreateWithPanParams.ShippingMethod._2_DAY)
                    .spendLimit(0L)
                    .spendLimitDuration(SpendLimitDuration.ANNUALLY)
                    .state(CardCreateWithPanParams.State.OPEN)
                    .tags(
                        CardCreateWithPanParams.Tags.builder()
                            .putAdditionalProperty("risk-level", JsonValue.from("high"))
                            .build()
                    )
                    .build()
            )

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun embed() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val responseFuture =
            cardServiceAsync.embed(
                CardEmbedParams.builder().embedRequest("embed_request").hmac("hmac").build()
            )

        val response = responseFuture.get()
    }

    @Test
    fun provision() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val responseFuture =
            cardServiceAsync.provision(
                CardProvisionParams.builder()
                    .cardToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .certificate("U3RhaW5sZXNzIHJvY2tz")
                    .clientDeviceId("d3538acf-e5df-4446-8ce6-588fa4472ac1")
                    .clientWalletAccountId("d3538acf-e5df-4446-8ce6-588fa4472ac1")
                    .digitalWallet(CardProvisionParams.DigitalWallet.GOOGLE_PAY)
                    .nonce("U3RhaW5sZXNzIHJvY2tz")
                    .nonceSignature("U3RhaW5sZXNzIHJvY2tz")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun reassignAccount() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture =
            cardServiceAsync.reassignAccount(
                CardReassignAccountParams.builder()
                    .cardToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .newAccountToken("82d7c408-2bbb-4f63-889a-8a2a2b1601af")
                    .build()
            )

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun reissue() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture =
            cardServiceAsync.reissue(
                CardReissueParams.builder()
                    .cardToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .carrier(
                        Carrier.builder().qrCodeUrl("https://lithic.com/activate-card/1").build()
                    )
                    .productId("100")
                    .shippingAddress(
                        ShippingAddress.builder()
                            .address1("5 Broad Street")
                            .city("NEW YORK")
                            .country("USA")
                            .firstName("Janet")
                            .lastName("Yellen")
                            .postalCode("10001")
                            .state("NY")
                            .address2("Unit 5A")
                            .email("johnny@appleseed.com")
                            .line2Text("The Bluth Company")
                            .phoneNumber("+15555555555")
                            .build()
                    )
                    .shippingMethod(CardReissueParams.ShippingMethod.STANDARD)
                    .build()
            )

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun renew() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture =
            cardServiceAsync.renew(
                CardRenewParams.builder()
                    .cardToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .shippingAddress(
                        ShippingAddress.builder()
                            .address1("5 Broad Street")
                            .city("NEW YORK")
                            .country("USA")
                            .firstName("Janet")
                            .lastName("Yellen")
                            .postalCode("10001")
                            .state("NY")
                            .address2("Unit 5A")
                            .email("johnny@appleseed.com")
                            .line2Text("The Bluth Company")
                            .phoneNumber("+15555555555")
                            .build()
                    )
                    .carrier(
                        Carrier.builder().qrCodeUrl("https://lithic.com/activate-card/1").build()
                    )
                    .expMonth("06")
                    .expYear("2027")
                    .productId("100")
                    .shippingMethod(CardRenewParams.ShippingMethod.STANDARD)
                    .build()
            )

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun retrieveSignals() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val signalsResponseFuture =
            cardServiceAsync.retrieveSignals("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val signalsResponse = signalsResponseFuture.get()
        signalsResponse.validate()
    }

    @Test
    fun retrieveSpendLimits() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardSpendLimitsFuture =
            cardServiceAsync.retrieveSpendLimits("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val cardSpendLimits = cardSpendLimitsFuture.get()
        cardSpendLimits.validate()
    }

    @Test
    fun retrieveWithPan() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture =
            cardServiceAsync.retrieveWithPan(
                CardRetrieveWithPanParams.builder()
                    .cardToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addInclude(CardRetrieveWithPanParams.Include.CVV)
                    .build()
            )

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun searchByPan() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val cardFuture =
            cardServiceAsync.searchByPan(
                CardSearchByPanParams.builder().pan("4111111289144142").build()
            )

        val card = cardFuture.get()
        card.validate()
    }

    @Test
    fun webProvision() {
        val client =
            LithicOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val cardServiceAsync = client.cards()

        val responseFuture =
            cardServiceAsync.webProvision(
                CardWebProvisionParams.builder()
                    .cardToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .clientDeviceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .clientWalletAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .digitalWallet(CardWebProvisionParams.DigitalWallet.APPLE_PAY)
                    .serverSessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
