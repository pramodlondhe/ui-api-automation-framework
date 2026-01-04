package taf.payments.api.steps;

import com.fact.base.BaseAPI;
import com.fact.base.TestContext;
import com.fact.config.ConfigLoader;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.testng.Assert.assertTrue;
import static org.testng.AssertJUnit.assertEquals;

public class APISteps extends BaseAPI {

    public APISteps(TestContext context, ConfigLoader configLoader) {
        super(context, configLoader);
    }

    // ======================== GET Requests ========================

    @Given("I send a GET request to {string}")
    public void sendGETRequest(String path) {
        get(path);
    }

    @Then("the response should contain a post with ID {int}")
    public void validatePostId(Integer id) {
        assertEquals(id.intValue(), getResponse().jsonPath().getInt("id"));
    }

    @Then("the response should contain a list of posts {string}")
    public void validateAllPosts(String path) {
        get(path);
        assertEquals(getResponse().getStatusCode(), 200);
        assertTrue(getResponse().jsonPath().getList("$").size() > 0);
    }

    @Then("the response should contain a list of comments for post ID {int}")
    public void validateCommentsForPost(int postId) {
        get("/posts/" + postId + "/comments");
        assertEquals(getResponse().getStatusCode(), 200);
        assertTrue(getResponse().jsonPath().getList("$").size() > 0);
    }

    @Then("I set query parameter {string} with value {string} and call {string}")
    public void getWithQueryParam(String paramName, String value, String path) {
        Map<String, Object> queryParams = Map.of(paramName, value);
        get(path, queryParams);
        assertEquals(getResponse().getStatusCode(), 200);
    }

    @Then("each post in response should have {string} equal to {string}")
    public void validatePostsField(String field, String expectedValue) {
        getResponse().jsonPath().getList("$").forEach(post -> {
            Object actualValue = ((Map<?, ?>) post).get(field);
            assertEquals(actualValue.toString(), expectedValue);
        });
    }

    // ======================== Payload Handling ========================

    @Given("I have JSON payload")
    public void setJSONPayload(String payload) {
        context.getScenarioData().put("payload", payload);
    }

    // ======================== POST Requests ========================

    @When("I send a POST request to {string}")
    public void sendPOSTRequest(String path) {
        post(path, context.getScenarioData().get("payload"));
    }

    // ======================== PUT Requests ========================

    @When("I send a PUT request to {string}")
    public void sendPUTRequest(String path) {
        put(path, context.getScenarioData().get("payload"));
    }

    // ======================== PATCH Requests ========================

    @When("I send a PATCH request to {string}")
    public void sendPATCHRequest(String path) {
        throw new PendingException();
    }

    // ======================== Response Validations ========================

    @Then("the response status code should be {int}")
    public void validateStatusCode(int statusCode) {
        assertEquals(getResponse().getStatusCode(), statusCode);
    }

    @And("the response should contain {string} equal to {string}")
    public void validateResponseField(String field, String expectedValue) {
        assertEquals(getResponse().jsonPath().getString(field), expectedValue);
    }
}