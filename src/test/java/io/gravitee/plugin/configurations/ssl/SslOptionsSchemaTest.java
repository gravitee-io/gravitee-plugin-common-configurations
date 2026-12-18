/*
 * Copyright © 2015 The Gravitee team (http://gravitee.io)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.gravitee.plugin.configurations.ssl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.gravitee.json.validation.InvalidJsonException;
import io.gravitee.json.validation.JsonSchemaValidatorImpl;
import io.gravitee.plugin.configurations.ssl.none.NoneKeyStore;
import io.gravitee.plugin.configurations.ssl.none.NoneTrustStore;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class SslOptionsSchemaTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static String schema;

    @BeforeAll
    static void loadSchema() throws IOException {
        try (InputStream in = SslOptionsSchemaTest.class.getResourceAsStream("/schemas/schema-form-ssl.json")) {
            ObjectNode root = MAPPER.createObjectNode().put("type", "object");
            root.putObject("properties").putObject("ssl").put("$ref", "#/gioExternalDefinitions/sslOptions");
            root.set("gioExternalDefinitions", MAPPER.readTree(in).get("gioExternalDefinitions"));
            schema = MAPPER.writeValueAsString(root);
        }
    }

    @Nested
    class Validation {

        private final JsonSchemaValidatorImpl validator = new JsonSchemaValidatorImpl();

        @ParameterizedTest
        @CsvSource(
            delimiterString = " -> ",
            value = { "{\"type\": \"NONE\"} -> {\"type\": \"NONE\"}", "{\"type\": \"\"} -> {\"type\": \"\"}", "{} -> {\"type\": \"NONE\"}" }
        )
        void should_accept_every_none_trust_store_and_key_store(String store, String expectedStore) throws IOException {
            // Given
            String configuration = "{\"ssl\": {\"trustStore\": %s, \"keyStore\": %s}}".formatted(store, store);

            // When
            JsonNode validated = MAPPER.readTree(validator.validate(schema, configuration));

            // Then
            JsonNode expected = MAPPER.readTree(expectedStore);
            assertThat(validated.at("/ssl/trustStore")).isEqualTo(expected);
            assertThat(validated.at("/ssl/keyStore")).isEqualTo(expected);
        }

        @ParameterizedTest
        @ValueSource(strings = { "trustStore", "keyStore" })
        void should_reject_an_unknown_store_type(String store) {
            // Given
            String configuration = "{\"ssl\": {\"%s\": {\"type\": \"UNKNOWN\"}}}".formatted(store);

            // When / Then
            assertThatThrownBy(() -> validator.validate(schema, configuration)).isInstanceOf(InvalidJsonException.class);
        }
    }

    @Nested
    class Deserialization {

        @ParameterizedTest
        @ValueSource(strings = { "{\"type\": \"NONE\"}", "{\"type\": \"\"}", "{}" })
        void should_read_every_none_trust_store_as_none(String store) throws IOException {
            // When
            TrustStore trustStore = MAPPER.readValue(store, TrustStore.class);

            // Then
            assertThat(trustStore).isInstanceOf(NoneTrustStore.class);
        }

        @ParameterizedTest
        @ValueSource(strings = { "{\"type\": \"NONE\"}", "{\"type\": \"\"}", "{}" })
        void should_read_every_none_key_store_as_none(String store) throws IOException {
            // When
            KeyStore keyStore = MAPPER.readValue(store, KeyStore.class);

            // Then
            assertThat(keyStore).isInstanceOf(NoneKeyStore.class);
        }
    }
}
