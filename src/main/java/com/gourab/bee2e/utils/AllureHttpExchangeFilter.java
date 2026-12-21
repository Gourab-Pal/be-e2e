
package com.gourab.bee2e.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.qameta.allure.Allure;
import io.qameta.allure.http.HttpExchange;
import io.qameta.allure.http.HttpExchangeBody;
import io.qameta.allure.http.HttpExchangeRequest;
import io.qameta.allure.http.HttpExchangeResponse;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class AllureHttpExchangeFilter implements Filter {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private static final Set<String> SENSITIVE_FIELDS = Set.of(
            "password",
            "passwd",
            "token",
            "authorization",
            "client_secret",
            "api_key",
            "secret"
    );

    @Override
    public Response filter(
            FilterableRequestSpecification requestSpec,
            FilterableResponseSpecification responseSpec,
            FilterContext context
    ) {

        long startTime = System.currentTimeMillis();

        // Capture request before sending it
        HttpExchangeRequest request = buildRequest(requestSpec);

        // Execute actual API request
        Response response = context.next(requestSpec, responseSpec);

        // Capture response after receiving it
        HttpExchangeResponse responseData = buildResponse(response);

        // Create Allure HTTP exchange attachment
        HttpExchange exchange = HttpExchange.builder(request)
                .redactHeader("X-Playground-Identity")
                .redactHeader("X-Api-Key")
                .redactHeader("Api-Key")
                .redactQueryParameter("token")
                .redactQueryParameter("api_key")
                .redactFormParameter("password")
                .redactFormParameter("token")
                .setMaxBodySize(64 * 1024)
                .response(responseData)
                .start(startTime)
                .stop(System.currentTimeMillis())
                .build();

        Allure.addHttpExchange("HTTP Request / Response", exchange);

        return response;
    }

    private HttpExchangeRequest buildRequest(
            FilterableRequestSpecification requestSpec
    ) {

        HttpExchangeRequest.Builder requestBuilder =
                HttpExchangeRequest.builder(
                        requestSpec.getMethod(),
                        requestSpec.getURI()
                );

        // Capture request headers
        for (Header header : requestSpec.getHeaders()) {
            requestBuilder.addHeader(
                    header.getName(),
                    header.getValue()
            );
        }

        // Capture query parameters
        for (Map.Entry<String, String> entry :
                requestSpec.getQueryParams().entrySet()) {

            requestBuilder.addQuery(entry.getKey(), entry.getValue());
        }

        // Capture request body
        Object body = requestSpec.getBody();

        if (body != null) {
            String bodyContent;

            try {
                if (body instanceof String) {
                    bodyContent = (String) body;
                } else if (body instanceof byte[]) {
                    bodyContent = new String(
                            (byte[]) body,
                            StandardCharsets.UTF_8
                    );
                } else {
                    bodyContent = OBJECT_MAPPER.writeValueAsString(body);
                }
            } catch (JsonProcessingException exception) {
                bodyContent = "[Request body omitted: serialization failed]";
            }

            bodyContent = sanitizeJsonBody(
                    bodyContent,
                    requestSpec.getContentType()
            );

            requestBuilder.setBody(
                    new HttpExchangeBody(
                            requestSpec.getContentType(),
                            "utf8",
                            bodyContent,
                            null,
                            null,
                            null,
                            null,
                            null
                    )
            );
        }

        return requestBuilder.build();
    }

    private HttpExchangeResponse buildResponse(Response response) {

        HttpExchangeResponse.Builder responseBuilder =
                HttpExchangeResponse.builder()
                        .setStatus(response.getStatusCode())
                        .setStatusText(response.getStatusLine());

        // Capture response headers
        for (Header header : response.getHeaders()) {
            responseBuilder.addHeader(
                    header.getName(),
                    header.getValue()
            );
        }

        // Capture response body
        String bodyContent = response.getBody().asString();

        bodyContent = sanitizeJsonBody(
                bodyContent,
                response.getContentType()
        );

        if (bodyContent != null && !bodyContent.isBlank()) {
            responseBuilder.setBody(
                    new HttpExchangeBody(
                            response.getContentType(),
                            "utf8",
                            bodyContent,
                            null,
                            null,
                            null,
                            null,
                            null
                    )
            );
        }

        return responseBuilder.build();
    }

    // Redact sensitive JSON fields before attaching them to Allure
    private String sanitizeJsonBody(String body, String contentType) {

        if (body == null || body.isBlank()) {
            return body;
        }

        String trimmedBody = body.stripLeading();

        boolean isJson =
                (contentType != null &&
                        contentType.toLowerCase(Locale.ROOT).contains("json"))
                        || trimmedBody.startsWith("{")
                        || trimmedBody.startsWith("[");

        if (!isJson) {
            return body;
        }

        try {
            JsonNode root = OBJECT_MAPPER.readTree(body);

            redactSensitiveFields(root);

            return OBJECT_MAPPER
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(root);

        } catch (JsonProcessingException exception) {
            return "[JSON body omitted: safe redaction failed]";
        }
    }

    private void redactSensitiveFields(JsonNode node) {

        if (node instanceof ObjectNode) {

            ObjectNode objectNode = (ObjectNode) node;

            Iterator<Map.Entry<String, JsonNode>> fields =
                    objectNode.fields();

            while (fields.hasNext()) {

                Map.Entry<String, JsonNode> field = fields.next();

                String fieldName = field.getKey()
                        .toLowerCase(Locale.ROOT)
                        .replace("-", "_");

                if (SENSITIVE_FIELDS.contains(fieldName)
                        || fieldName.endsWith("_token")) {

                    objectNode.put(field.getKey(), "[REDACTED]");

                } else {
                    redactSensitiveFields(field.getValue());
                }
            }

        } else if (node instanceof ArrayNode) {

            for (JsonNode child : node) {
                redactSensitiveFields(child);
            }
        }
    }
}
