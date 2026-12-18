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

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.gravitee.json.validation.InvalidJsonException;
import io.gravitee.json.validation.JsonSchemaValidatorImpl;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class SslOptionsSchemaTest {

    private static String schema;

    private final JsonSchemaValidatorImpl validator = new JsonSchemaValidatorImpl();

    @BeforeAll
    static void loadSchema() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream in = SslOptionsSchemaTest.class.getResourceAsStream("/schemas/schema-form-ssl.json")) {
            ObjectNode root = mapper.createObjectNode().put("type", "object");
            root.putObject("properties").putObject("ssl").put("$ref", "#/gioExternalDefinitions/sslOptions");
            root.set("gioExternalDefinitions", mapper.readTree(in).get("gioExternalDefinitions"));
            schema = mapper.writeValueAsString(root);
        }
    }

    @ParameterizedTest
    @ValueSource(strings = { "{\"type\": \"NONE\"}", "{\"type\": \"\"}", "{}" })
    void should_accept_every_none_trust_store_and_key_store(String store) {
        String configuration = "{\"ssl\": {\"trustStore\": %s, \"keyStore\": %s}}".formatted(store, store);

        assertThatCode(() -> validator.validate(schema, configuration)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = { "trustStore", "keyStore" })
    void should_reject_an_unknown_store_type(String store) {
        String configuration = "{\"ssl\": {\"%s\": {\"type\": \"UNKNOWN\"}}}".formatted(store);

        assertThatThrownBy(() -> validator.validate(schema, configuration)).isInstanceOf(InvalidJsonException.class);
    }
}
