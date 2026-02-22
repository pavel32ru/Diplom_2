package praktikum.steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.clients.UserApiClient;
import praktikum.models.Credentials;
import praktikum.models.User;

public class UserSteps {

    private final UserApiClient userApiClient = new UserApiClient();

    @Step("Создание пользователя: {user.email}")
    public Response createUser(User user) {
        return userApiClient.createUser(user);
    }

    @Step("Логин пользователя: {creds.email}")
    public Response loginUser(Credentials creds) {
        return userApiClient.loginUser(creds);
    }

    @Step("Удаление пользователя")
    public Response deleteUser(String token) {
        return userApiClient.deleteUser(token);
    }

    @Step("Извлечение токена из ответа")
    public String extractToken(Response response) {
        return response.path("accessToken");
    }
    // В класс UserSteps добавьте:

    @Step("Обновление данных пользователя с токеном")
    public Response updateUser(String token, User user) {
        return userApiClient.updateUser(token, user);
    }

    @Step("Обновление данных пользователя без авторизации")
    public Response updateUserWithoutAuth(User user) {
        return userApiClient.updateUserWithoutAuth(user);
    }
}