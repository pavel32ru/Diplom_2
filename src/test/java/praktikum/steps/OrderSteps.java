package praktikum.steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.clients.OrderApiClient;
import praktikum.models.IngredientsIds;

public class OrderSteps {

    private final OrderApiClient orderApiClient = new OrderApiClient();

    @Step("Получение списка доступных ингредиентов")
    public Response getIngredients() {
        return orderApiClient.getIngredients();
    }

    @Step("Создание заказа с авторизацией")
    public Response createOrder(String token, IngredientsIds ingredients) {
        return orderApiClient.createOrder(token, ingredients);
    }

    @Step("Создание заказа без авторизации")
    public Response createOrderWithoutAuth(IngredientsIds ingredients) {
        return orderApiClient.createOrderWithoutAuth(ingredients);
    }

    @Step("Получение заказов пользователя с авторизацией")
    public Response getUserOrders(String token) {
        return orderApiClient.getUserOrders(token);
    }

    @Step("Получение заказов пользователя без авторизации")
    public Response getUserOrdersWithoutAuth() {
        return orderApiClient.getUserOrdersWithoutAuth();
    }
}