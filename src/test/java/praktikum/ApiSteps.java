package praktikum;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.clients.UserApiClient;
import praktikum.models.Credentials;
import praktikum.models.User;

import java.util.Random;

public class ApiSteps {
    private final UserApiClient userApiClient = new UserApiClient();

    @Step("Создание уникального пользователя")
    public User createUniqueUser() {
        Random random = new Random();
        String email = "test" + System.currentTimeMillis() + random.nextInt(999) + "@yandex.ru";
        String password = "password123";
        String name = "TestUser";
        return new User(email, password, name);
    }

    @Step("Регистрация пользователя через API")
    public Response registerUser(User user) {
        return userApiClient.createUser(user);
    }

    @Step("Логин пользователя через API")
    public Response loginUser(Credentials creds) {
        return userApiClient.loginUser(creds);
    }

    @Step("Удаление пользователя через API")
    public void deleteUser(String token) {
        userApiClient.deleteUser(token);
    }

    @Step("Получение токена из ответа")
    public String getToken(Response response) {
        return response.path("accessToken");
    }
}