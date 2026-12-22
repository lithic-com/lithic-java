// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.models

import com.lithic.api.core.JsonValue
import com.lithic.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CardCreateWithPanParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun queryParams() {
        val params =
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

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("include", listOf("cvv").joinToString(",")).build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            CardCreateWithPanParams.builder()
                .type(CardCreateWithPanParams.Type.MERCHANT_LOCKED)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.type()).isEqualTo(CardCreateWithPanParams.Type.MERCHANT_LOCKED)
        assertThat(body.accountToken()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.bulkOrderToken()).contains("5e9483eb-8103-4e16-9794-2106111b2eca")
        assertThat(body.cardProgramToken()).contains("5e9483eb-8103-4e16-9794-2106111b2eca")
        assertThat(body.carrier()).contains(Carrier.builder().qrCodeUrl("qr_code_url").build())
        assertThat(body.digitalCardArtToken()).contains("5e9483eb-8103-4e16-9794-2106111b2eca")
        assertThat(body.expMonth()).contains("06")
        assertThat(body.expYear()).contains("2027")
        assertThat(body.memo()).contains("New Card")
        assertThat(body.pin()).contains("pin")
        assertThat(body.productId()).contains("1")
        assertThat(body.replacementAccountToken()).contains("5e9483eb-8103-4e16-9794-2106111b2eca")
        assertThat(body.replacementComment()).contains("replacement_comment")
        assertThat(body.replacementFor()).contains("5e9483eb-8103-4e16-9794-2106111b2eca")
        assertThat(body.replacementSubstatus())
            .contains(CardCreateWithPanParams.ReplacementSubstatus.LOST)
        assertThat(body.shippingAddress())
            .contains(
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
        assertThat(body.shippingMethod()).contains(CardCreateWithPanParams.ShippingMethod._2_DAY)
        assertThat(body.spendLimit()).contains(0L)
        assertThat(body.spendLimitDuration()).contains(SpendLimitDuration.ANNUALLY)
        assertThat(body.state()).contains(CardCreateWithPanParams.State.OPEN)
        assertThat(body.tags())
            .contains(
                CardCreateWithPanParams.Tags.builder()
                    .putAdditionalProperty("risk-level", JsonValue.from("high"))
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CardCreateWithPanParams.builder()
                .type(CardCreateWithPanParams.Type.MERCHANT_LOCKED)
                .build()

        val body = params._body()

        assertThat(body.type()).isEqualTo(CardCreateWithPanParams.Type.MERCHANT_LOCKED)
    }
}
