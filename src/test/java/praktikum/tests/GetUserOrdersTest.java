package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.models.IngredientsIds;
import praktikum.models.User;
import praktikum.steps.OrderSteps;

import java.util.List;

import static org.hamcrest.Matchers.*;

public class GetUserOrdersTest extends BaseTest {

    private OrderSteps orderSteps = new OrderSteps();
    private List<String> validIngredientIds;
    private User user;
    private String token;

    @Before
    public void setUp() {
        super.setUp();
        Response ingredientsResponse = orderSteps.getIngredients();
        validIngredientIds = ingredientsResponse.jsonPath().getList("data._id", String.class);

        user = apiSteps.createUniqueUser();
        Response regResponse = apiSteps.registerUser(user);
        token = regResponse.path("accessToken");

        List<String> ids = validIngredientIds.subList(0, 2);
        IngredientsIds ingredients = new IngredientsIds(ids);
        orderSteps.createOrder(token, ingredients);
    }

    @Test
    @DisplayName("Получение заказов авторизованного пользователя")
    public void testGetOrdersWithAuth() {
        Response response = orderSteps.getUserOrders(token);
        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("orders", notNullValue())
                .body("total", notNullValue())
                .body("totalToday", notNullValue());
    }

    @Test
    @DisplayName("Получение заказов без авторизации")
    public void testGetOrdersWithoutAuth() {
        Response response = orderSteps.getUserOrdersWithoutAuth();
        response.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo("You should be authorised"));
    }
}