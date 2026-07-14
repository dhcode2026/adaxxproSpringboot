package com.adz.adzimpression.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class StringOrArrayToListDeserializer extends JsonDeserializer<List<String>> {

    @Override
    public List<String> deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        List<String> out = new ArrayList<>();

        JsonToken current = p.currentToken();
        if (current == JsonToken.START_ARRAY) {
            // parse array of strings
            while (p.nextToken() != JsonToken.END_ARRAY) {
                String value = p.getValueAsString();
                if (value != null && !value.isBlank()) out.add(value.trim());
            }
            return out;
        }

        if (current == JsonToken.VALUE_STRING || current == JsonToken.VALUE_EMBEDDED_OBJECT) {
            String value = p.getValueAsString();
            if (value != null && !value.isBlank()) {
                // If the client sent comma-separated single string, split on comma
                if (value.contains(",")) {
                    String[] parts = value.split(",");
                    for (String s : parts) {
                        if (!s.isBlank()) out.add(s.trim());
                    }
                } else {
                    out.add(value.trim());
                }
            }
            return out;
        }

        Object coerced = p.readValueAs(Object.class);
        if (coerced instanceof List) {
            for (Object o : (List<?>) coerced) {
                if (o != null) out.add(o.toString());
            }
        } else if (coerced != null) {
            out.add(coerced.toString());
        }
        return out;
    }
}

