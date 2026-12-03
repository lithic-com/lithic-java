// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.lithic.api.core.JsonValue
import com.lithic.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpendVelocityFiltersTest {

    @Test
    fun create() {
        val spendVelocityFilters =
            SpendVelocityFilters.builder()
                .addExcludeCountry("USD")
                .addExcludeMcc("5542")
                .excludeTags(
                    SpendVelocityFilters.ExcludeTags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .addIncludeCountry("USD")
                .addIncludeMcc("5542")
                .addIncludePanEntryMode(SpendVelocityFilters.IncludePanEntryMode.AUTO_ENTRY)
                .includeTags(
                    SpendVelocityFilters.IncludeTags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .build()

        assertThat(spendVelocityFilters.excludeCountries().getOrNull()).containsExactly("USD")
        assertThat(spendVelocityFilters.excludeMccs().getOrNull()).containsExactly("5542")
        assertThat(spendVelocityFilters.excludeTags())
            .contains(
                SpendVelocityFilters.ExcludeTags.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(spendVelocityFilters.includeCountries().getOrNull()).containsExactly("USD")
        assertThat(spendVelocityFilters.includeMccs().getOrNull()).containsExactly("5542")
        assertThat(spendVelocityFilters.includePanEntryModes().getOrNull())
            .containsExactly(SpendVelocityFilters.IncludePanEntryMode.AUTO_ENTRY)
        assertThat(spendVelocityFilters.includeTags())
            .contains(
                SpendVelocityFilters.IncludeTags.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val spendVelocityFilters =
            SpendVelocityFilters.builder()
                .addExcludeCountry("USD")
                .addExcludeMcc("5542")
                .excludeTags(
                    SpendVelocityFilters.ExcludeTags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .addIncludeCountry("USD")
                .addIncludeMcc("5542")
                .addIncludePanEntryMode(SpendVelocityFilters.IncludePanEntryMode.AUTO_ENTRY)
                .includeTags(
                    SpendVelocityFilters.IncludeTags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .build()

        val roundtrippedSpendVelocityFilters =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendVelocityFilters),
                jacksonTypeRef<SpendVelocityFilters>(),
            )

        assertThat(roundtrippedSpendVelocityFilters).isEqualTo(spendVelocityFilters)
    }
}
