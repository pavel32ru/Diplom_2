package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.models.IngredientsIds;
import praktikum.models.User;
import praktikum.steps.OrderSteps;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;

public class CreateOrderTest extends BaseTest {

    private OrderSteps orderSteps = new OrderSteps();
    private List<String> validIngredientIds;
    private String invalidHash = "invalid123";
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
    }

    @After
    public void cleanUp() {
        if (token != null) {
            apiSteps.deleteUser(token);
        }
    }

    @Test
    @DisplayName("Создание заказа с авторизацией и ингредиентами")
    public void testCreateOrderWithAuthAndIngredients() {
        List<String> ids = validIngredientIds.subList(0, 2);
        IngredientsIds ingredients = new IngredientsIds(ids);
        Response response = orderSteps.createOrder(token, ingredients);
        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("order.number", notNullValue())
                .body("name", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без авторизации и с ингредиентами")
    public void testCreateOrderWithoutAuthAndWithIngredients() {
        List<String> ids = validIngredientIds.subList(0, 2);
        IngredientsIds ingredients = new IngredientsIds(ids);
        Response response = orderSteps.createOrderWithoutAuth(ingredients);
        response.then()
                .statusCode(200)
                .body("success", is(true));
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов")
    public void testCreateOrderWithoutIngredients() {
        IngredientsIds emptyIngredients = new IngredientsIds(List.of());
        Response response = orderSteps.createOrder(token, emptyIngredients);
        response.then()
                .statusCode(400)
                .body("success", is(false))
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Создание заказа с неверным хешем ингредиента")
    public void testCreateOrderWithInvalidHash() {
        List<String> ids = Arrays.asList(invalidHash, validIngredientIds.get(0));
        IngredientsIds ingredients = new IngredientsIds(ids);
        Response response = orderSteps.createOrder(token, ingredients);
        response.then()
                .statusCode(500);
    }
}