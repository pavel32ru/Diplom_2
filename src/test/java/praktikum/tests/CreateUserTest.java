package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.models.User;

import static org.hamcrest.Matchers.*;

public class CreateUserTest extends BaseTest {

    @Test
    @DisplayName("Создание уникального пользователя")
    public void testCreateUniqueUser() {
        User user = apiSteps.createUniqueUser();
        Response response = apiSteps.registerUser(user);
        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(user.getName()))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());

        accessToken = response.path("accessToken");
    }

    @Test
    @DisplayName("Создание пользователя, который уже зарегистрирован")
    public void testCreateDuplicateUser() {
        User user = apiSteps.createUniqueUser();
        Response createResp = apiSteps.registerUser(user);
        accessToken = createResp.path("accessToken");

        Response duplicateResp = apiSteps.registerUser(user);
        duplicateResp.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo("User already exists"));
    }

    @Test
    @DisplayName("Создание пользователя без обязательного поля")
    public void testCreateUserWithoutRequiredField() {
        User userWithoutEmail = new User(null, "pass", "Name");
        Response resp1 = apiSteps.registerUser(userWithoutEmail);
        resp1.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo("Email, password and name are required fields"));

        User userWithoutPassword = new User(apiSteps.createUniqueUser().getEmail(), null, "Name");
        Response resp2 = apiSteps.registerUser(userWithoutPassword);
        resp2.then().statusCode(403);

        User userWithoutName = new User(apiSteps.createUniqueUser().getEmail(), "pass", null);
        Response resp3 = apiSteps.registerUser(userWithoutName);
        resp3.then().statusCode(403);
    }
}