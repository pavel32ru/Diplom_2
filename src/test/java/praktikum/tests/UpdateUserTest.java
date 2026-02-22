package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.models.User;
import praktikum.steps.UserSteps;

import static org.hamcrest.Matchers.*;

public class UpdateUserTest extends BaseTest {

    private UserSteps userSteps = new UserSteps();
    private User user;

    @Before
    public void registerUser() {
        user = apiSteps.createUniqueUser();
        Response response = apiSteps.registerUser(user);
        accessToken = response.path("accessToken");
    }

    @Test
    @DisplayName("Изменение данных пользователя с авторизацией")
    public void testUpdateUserWithAuth() {
        User updatedUser = new User();
        updatedUser.setName("NewName");
        Response response = userSteps.updateUser(accessToken, updatedUser);
        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.name", equalTo("NewName"));

        String newEmail = "new" + System.currentTimeMillis() + "@yandex.ru";
        updatedUser = new User();
        updatedUser.setEmail(newEmail);
        response = userSteps.updateUser(accessToken, updatedUser);
        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(newEmail));
    }

    @Test
    @DisplayName("Изменение данных пользователя без авторизации")
    public void testUpdateUserWithoutAuth() {
        User updatedUser = new User();
        updatedUser.setName("Hacker");
        Response response = userSteps.updateUserWithoutAuth(updatedUser);
        response.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo("You should be authorised"));
    }
}