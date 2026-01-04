package com.fact.base;

import com.fact.config.ConfigLoader;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public abstract class BaseAPI {

    protected final TestContext context;
    protected final ConfigLoader config;

    protected BaseAPI(TestContext context, ConfigLoader config) {
        this.context = context;
        this.config = config;
    }

    /**
     * Lazily creates and returns RequestSpecification.
     * Created only when API steps are executed.
     */
    protected RequestSpecification getRequestSpec() {
        if (context.getRequestSpec() == null) {
            context.setRequestSpec(createRequestSpec());
        }
        return context.getRequestSpec();
    }

    /**
     * Override if scenario needs custom headers/auth.
     */
    protected RequestSpecification createRequestSpec() {
        String baseUri = config.get("api.base.url");
        if (baseUri == null || baseUri.isEmpty()) {
            throw new RuntimeException(
                    "API base URL is not defined in config! " +
                            "Ensure the profile (dev/sit) is passed and the property 'api.base.url' exists."
            );
        }

        return RestAssured.given()
                .baseUri(baseUri)
                .header("Content-Type", "application/json");
    }

    protected void setResponse(Response response) {
        context.setApiResponse(response);
    }

    protected Response getResponse() {
        return context.getApiResponse();
    }

    // ------------------- GET -------------------
    protected Response get(String path) {
        Response response = RestAssured
                .given(getRequestSpec())
                .get(path);
        context.setApiResponse(response);
        return response;
    }

    public Response get(String path, Map<String, ?> queryParams) {
        Response response = RestAssured
                .given(getRequestSpec())
                .queryParams(queryParams)
                .get(path);

        context.setApiResponse(response);
        return response;
    }

    // ------------------- POST -------------------
    public Response post(String path, Object body) {
        Response response = RestAssured
                .given(getRequestSpec())
                .body(body)
                .post(path);

        context.setApiResponse(response);
        return response;
    }

    // ------------------- PUT -------------------
    public Response put(String path, Object body) {
        Response response = RestAssured
                .given(getRequestSpec())
                .body(body)
                .put(path);

        context.setApiResponse(response);
        return response;
    }

    // ------------------- DELETE -------------------
    public Response delete(String path) {
        Response response = RestAssured
                .given(getRequestSpec())
                .delete(path);

        context.setApiResponse(response);
        return response;
    }
}