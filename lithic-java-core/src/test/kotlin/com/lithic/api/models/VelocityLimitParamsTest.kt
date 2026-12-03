// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.lithic.api.core.JsonValue
import com.lithic.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VelocityLimitParamsTest {

    @Test
    fun create() {
        val velocityLimitParams =
            VelocityLimitParams.builder()
                .period(
                    VelocityLimitPeriod.TrailingWindowObject.builder()
                        .duration(10L)
                        .type(VelocityLimitPeriod.TrailingWindowObject.Type.CUSTOM)
                        .build()
                )
                .scope(VelocityLimitParams.VelocityScope.CARD)
                .filters(
                    VelocityLimitFilters.builder()
                        .addExcludeCountry("USD")
                        .addExcludeMcc("5542")
                        .excludeTags(
                            VelocityLimitFilters.ExcludeTags.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .addIncludeCountry("USD")
                        .addIncludeMcc("5542")
                        .addIncludePanEntryMode(VelocityLimitFilters.IncludePanEntryMode.AUTO_ENTRY)
                        .includeTags(
                            VelocityLimitFilters.IncludeTags.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .build()
                )
                .limitAmount(10000L)
                .limitCashAmount(5000L)
                .limitCashCount(0L)
                .limitCount(0L)
                .build()

        assertThat(velocityLimitParams.period())
            .isEqualTo(
                VelocityLimitPeriod.ofTrailingWindowObject(
                    VelocityLimitPeriod.TrailingWindowObject.builder()
                        .duration(10L)
                        .type(VelocityLimitPeriod.TrailingWindowObject.Type.CUSTOM)
                        .build()
                )
            )
        assertThat(velocityLimitParams.scope()).isEqualTo(VelocityLimitParams.VelocityScope.CARD)
        assertThat(velocityLimitParams.filters())
            .contains(
                VelocityLimitFilters.builder()
                    .addExcludeCountry("USD")
                    .addExcludeMcc("5542")
                    .excludeTags(
                        VelocityLimitFilters.ExcludeTags.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .addIncludeCountry("USD")
                    .addIncludeMcc("5542")
                    .addIncludePanEntryMode(VelocityLimitFilters.IncludePanEntryMode.AUTO_ENTRY)
                    .includeTags(
                        VelocityLimitFilters.IncludeTags.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .build()
            )
        assertThat(velocityLimitParams.limitAmount()).contains(10000L)
        assertThat(velocityLimitParams.limitCashAmount()).contains(5000L)
        assertThat(velocityLimitParams.limitCashCount()).contains(0L)
        assertThat(velocityLimitParams.limitCount()).contains(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val velocityLimitParams =
            VelocityLimitParams.builder()
                .period(
                    VelocityLimitPeriod.TrailingWindowObject.builder()
                        .duration(10L)
                        .type(VelocityLimitPeriod.TrailingWindowObject.Type.CUSTOM)
                        .build()
                )
                .scope(VelocityLimitParams.VelocityScope.CARD)
                .filters(
                    VelocityLimitFilters.builder()
                        .addExcludeCountry("USD")
                        .addExcludeMcc("5542")
                        .excludeTags(
                            VelocityLimitFilters.ExcludeTags.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .addIncludeCountry("USD")
                        .addIncludeMcc("5542")
                        .addIncludePanEntryMode(VelocityLimitFilters.IncludePanEntryMode.AUTO_ENTRY)
                        .includeTags(
                            VelocityLimitFilters.IncludeTags.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .build()
                )
                .limitAmount(10000L)
                .limitCashAmount(5000L)
                .limitCashCount(0L)
                .limitCount(0L)
                .build()

        val roundtrippedVelocityLimitParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(velocityLimitParams),
                jacksonTypeRef<VelocityLimitParams>(),
            )

        assertThat(roundtrippedVelocityLimitParams).isEqualTo(velocityLimitParams)
    }
}
