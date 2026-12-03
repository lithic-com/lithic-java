// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.lithic.api.core.JsonValue
import com.lithic.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VelocityLimitFiltersTest {

    @Test
    fun create() {
        val velocityLimitFilters =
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

        assertThat(velocityLimitFilters.excludeCountries().getOrNull()).containsExactly("USD")
        assertThat(velocityLimitFilters.excludeMccs().getOrNull()).containsExactly("5542")
        assertThat(velocityLimitFilters.excludeTags())
            .contains(
                VelocityLimitFilters.ExcludeTags.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(velocityLimitFilters.includeCountries().getOrNull()).containsExactly("USD")
        assertThat(velocityLimitFilters.includeMccs().getOrNull()).containsExactly("5542")
        assertThat(velocityLimitFilters.includePanEntryModes().getOrNull())
            .containsExactly(VelocityLimitFilters.IncludePanEntryMode.AUTO_ENTRY)
        assertThat(velocityLimitFilters.includeTags())
            .contains(
                VelocityLimitFilters.IncludeTags.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val velocityLimitFilters =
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

        val roundtrippedVelocityLimitFilters =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(velocityLimitFilters),
                jacksonTypeRef<VelocityLimitFilters>(),
            )

        assertThat(roundtrippedVelocityLimitFilters).isEqualTo(velocityLimitFilters)
    }
}
