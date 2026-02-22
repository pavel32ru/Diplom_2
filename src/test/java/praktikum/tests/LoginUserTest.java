package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.models.Credentials;
import praktikum.models.User;

import static org.hamcrest.Matchers.*;

public class LoginUserTest extends BaseTest {

    private User user;

    @Before
    public void registerUser() {
        user = apiSteps.createUniqueUser();
        Response response = apiSteps.registerUser(user);
        accessToken = response.path("accessToken");
    }

    @Test
    @DisplayName("Логин существующего пользователя")
    public void testLoginExistingUser() {
        Credentials creds = new Credentials(user.getEmail(), user.getPassword());
        Response response = apiSteps.loginUser(creds);
        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(user.getName()))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
    }

    @Test
    @DisplayName("Логин с неверным паролем")
    public void testLoginWithWrongPassword() {
        Credentials wrongCreds = new Credentials(user.getEmail(), "wrongpass");
        Response response = apiSteps.loginUser(wrongCreds);
        response.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Логин с несуществующим пользователем")
    public void testLoginWithNonExistentUser() {
        Credentials nonExistent = new Credentials("nonexistent@yandex.ru", "somepass");
        Response response = apiSteps.loginUser(nonExistent);
        response.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo("email or password are incorrect"));
    }
}