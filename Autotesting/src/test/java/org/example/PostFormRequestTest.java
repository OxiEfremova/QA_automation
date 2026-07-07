import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostFormRequestTest {

    @Test
    public void postFormRequest_shouldReturnEchoedFormData() {
        RestAssured.baseURI = "https://postman-echo.com";

        String formBody = "foo1=bar1&foo2=bar2";

        given()
                .log().all()
                .header("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8")
                .header("Accept", "*/*")
                .body(formBody)
                .when()
                .post("/post")
                .then()
                .log().all()
                .statusCode(200)
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"));
    }
}