// File generated from our OpenAPI spec by Stainless.

package com.lithic.api.services.blocking.authRules

import com.lithic.api.TestServerExtension
import com.lithic.api.client.okhttp.LithicOkHttpClient
import com.lithic.api.core.JsonValue
import com.lithic.api.models.AuthRuleEntities
import com.lithic.api.models.AuthRuleEntity
import com.lithic.api.models.AuthRuleV2CreateParams
import com.lithic.api.models.AuthRuleV2DraftParams
import com.lithic.api.models.AuthRuleV2RetrieveFeaturesParams
import com.lithic.api.models.AuthRuleV2RetrieveReportParams
import com.lithic.api.models.AuthRuleV2UpdateEntitiesParams
import com.lithic.api.models.AuthRuleV2UpdateParams
import com.lithic.api.models.EventStream
import com.lithic.api.models.VelocityLimitFilters
import com.lithic.api.models.VelocityLimitParams
import com.lithic.api.models.VelocityLimitPeriod
import java.time.LocalDate
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class V2ServiceTest {

    @Test
    fun create() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val authRule =
            v2Service.create(
                AuthRuleV2CreateParams.Body.Rule.builder()
                    .entities(
                        AuthRuleEntities.builder()
                            .addExclude(
                                AuthRuleEntity.AuthRuleProgramEntity.builder()
                                    .type(AuthRuleEntity.AuthRuleProgramEntity.Type.PROGRAM)
                                    .build()
                            )
                            .addInclude(
                                AuthRuleEntity.AuthRuleProgramEntity.builder()
                                    .type(AuthRuleEntity.AuthRuleProgramEntity.Type.PROGRAM)
                                    .build()
                            )
                            .build()
                    )
                    .parameters(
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
                                    .addIncludePanEntryMode(
                                        VelocityLimitFilters.IncludePanEntryMode.AUTO_ENTRY
                                    )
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
                    )
                    .type(AuthRuleV2CreateParams.Body.Rule.AuthRuleType.VELOCITY_LIMIT)
                    .eventStream(EventStream.AUTHORIZATION)
                    .name("name")
                    .build()
            )

        authRule.validate()
    }

    @Test
    fun retrieve() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val authRule = v2Service.retrieve("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        authRule.validate()
    }

    @Test
    fun update() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val authRule =
            v2Service.update(
                AuthRuleV2UpdateParams.builder()
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .body(
                        AuthRuleV2UpdateParams.Body.Rule.builder()
                            .entities(
                                AuthRuleEntities.builder()
                                    .addExclude(
                                        AuthRuleEntity.AuthRuleProgramEntity.builder()
                                            .type(AuthRuleEntity.AuthRuleProgramEntity.Type.PROGRAM)
                                            .build()
                                    )
                                    .addInclude(
                                        AuthRuleEntity.AuthRuleProgramEntity.builder()
                                            .type(AuthRuleEntity.AuthRuleProgramEntity.Type.PROGRAM)
                                            .build()
                                    )
                                    .build()
                            )
                            .name("name")
                            .state(AuthRuleV2UpdateParams.Body.Rule.State.INACTIVE)
                            .build()
                    )
                    .build()
            )

        authRule.validate()
    }

    @Test
    fun list() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val page = v2Service.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        v2Service.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun draft() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val authRule =
            v2Service.draft(
                AuthRuleV2DraftParams.builder()
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .parameters(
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
                                    .addIncludePanEntryMode(
                                        VelocityLimitFilters.IncludePanEntryMode.AUTO_ENTRY
                                    )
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
                    )
                    .build()
            )

        authRule.validate()
    }

    @Test
    fun listResults() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val page = v2Service.listResults()

        page.response().validate()
    }

    @Test
    fun listVersions() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val response = v2Service.listVersions("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        response.validate()
    }

    @Test
    fun promote() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val authRule = v2Service.promote("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        authRule.validate()
    }

    @Test
    fun retrieveFeatures() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val response =
            v2Service.retrieveFeatures(
                AuthRuleV2RetrieveFeaturesParams.builder()
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .accountToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .cardToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        response.validate()
    }

    @Test
    fun retrieveReport() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val response =
            v2Service.retrieveReport(
                AuthRuleV2RetrieveReportParams.builder()
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .begin(LocalDate.parse("2019-12-27"))
                    .end(LocalDate.parse("2019-12-27"))
                    .build()
            )

        response.validate()
    }

    @Test
    fun updateEntities() {
        val client =
            LithicOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My Lithic API Key")
                .build()
        val v2Service = client.authRules().v2()

        val authRule =
            v2Service.updateEntities(
                AuthRuleV2UpdateEntitiesParams.builder()
                    .authRuleToken("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .add(
                        AuthRuleEntities.builder()
                            .addExclude(
                                AuthRuleEntity.AuthRuleProgramEntity.builder()
                                    .type(AuthRuleEntity.AuthRuleProgramEntity.Type.PROGRAM)
                                    .build()
                            )
                            .addInclude(
                                AuthRuleEntity.AuthRuleProgramEntity.builder()
                                    .type(AuthRuleEntity.AuthRuleProgramEntity.Type.PROGRAM)
                                    .build()
                            )
                            .build()
                    )
                    .remove(
                        AuthRuleEntities.builder()
                            .addExclude(
                                AuthRuleEntity.AuthRuleProgramEntity.builder()
                                    .type(AuthRuleEntity.AuthRuleProgramEntity.Type.PROGRAM)
                                    .build()
                            )
                            .addInclude(
                                AuthRuleEntity.AuthRuleProgramEntity.builder()
                                    .type(AuthRuleEntity.AuthRuleProgramEntity.Type.PROGRAM)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        authRule.validate()
    }
}
